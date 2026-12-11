import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/hospital_db";
		String dbUser = "root";
		String dbPassword = "00129"; // replace with your MySQL password

		int age;
		long number;
		String name;
		boolean mainLoop = true;

		try (Connection con = DriverManager.getConnection(url, dbUser, dbPassword)) {
			System.out.println("Connected to database successfully.");

			while (mainLoop) {
				System.out.println("\n1. Doctor \n2. Patient \n3. Exit");
				System.out.println("enter the choices");
				int key = sc.nextInt();
				sc.nextLine();

				switch (key) {
				case 1 -> {
					// --------------------doctor switch--------------------
					System.out.println("number");
					number = sc.nextLong();
					sc.nextLine();

					String checkDoc = "SELECT * FROM doctors WHERE number = ?";
					try (PreparedStatement ps = con.prepareStatement(checkDoc)) {
						ps.setLong(1, number);
						try (ResultSet rs = ps.executeQuery()) {
							if (rs.next()) {
								System.out.println("Doctor already registered. Welcome back, Dr. " + rs.getString("name"));
							} else {
								System.out.println("name");
								name = sc.nextLine();

								System.out.println("age");
								age = sc.nextInt();
								sc.nextLine();

								System.out.println("specialist");
								String specialist = sc.nextLine();

								Doctor doc = new Doctor(name, age, number, specialist);
								String insertDoc = "INSERT INTO doctors (number, name, age, specialist) VALUES (?, ?, ?, ?)";
								try (PreparedStatement insertPs = con.prepareStatement(insertDoc)) {
									insertPs.setLong(1, doc.number);
									insertPs.setString(2, doc.name);
									insertPs.setInt(3, doc.age);
									insertPs.setString(4, doc.specialist);
									insertPs.executeUpdate();
								}
								doc.doctorInfo();
							}
						}
					}

					boolean inDocMenu = true;

					// --------------------doctor menu--------------------
					while (inDocMenu) {
						System.out.println("\n1. Appointment \n2. Emergency \n3. All patient \n4. Exit to main menu");
						int docChoice = sc.nextInt();
						sc.nextLine();

						switch (docChoice) {
						case 1 -> { // appointment patient
							showPatients(con, "SELECT * FROM patients WHERE situation = 'Appointment'", "no appointment patient");
						}
						case 2 -> { // emergency patient
							showPatients(con, "SELECT * FROM patients WHERE situation = 'Emergency'", "no Emergency patient");
						}
						case 3 -> { // view all patient
							showPatients(con, "SELECT * FROM patients", "no patient registery yet");
						}
						case 4 -> { // exit
							inDocMenu = false;
						}
						default -> {
							System.out.println("invalid input");
						}
						}
					}
				}

				// --------------------patient switch--------------------
				case 2 -> {
					System.out.println("number");
					number = sc.nextLong();
					sc.nextLine();

					Patient currentPatient;
					String checkPat = "SELECT * FROM patients WHERE number = ?";
					try (PreparedStatement ps = con.prepareStatement(checkPat)) {
						ps.setLong(1, number);
						try (ResultSet rs = ps.executeQuery()) {
							if (rs.next()) {
								System.out.println("Patient already registered. Loading your existing record...");
								currentPatient = new Patient(
									rs.getString("name"),
									rs.getInt("age"),
									rs.getLong("number"),
									rs.getString("health_issue"),
									rs.getString("situation")
								);
								currentPatient.billing = rs.getInt("billing");
								currentPatient.isBillPaid = rs.getBoolean("is_bill_paid");
								currentPatient.patient();
							} else {
								System.out.println("name");
								name = sc.nextLine();

								System.out.println("age");
								age = sc.nextInt();
								sc.nextLine();

								System.out.println("healthIssue");
								String healthIssue = sc.nextLine();

								currentPatient = new Patient(name, age, number, healthIssue, "not selected");
								String insertPat = "INSERT INTO patients (number, name, age, health_issue, situation, billing, is_bill_paid) VALUES (?, ?, ?, ?, ?, ?, ?)";
								try (PreparedStatement insertPs = con.prepareStatement(insertPat)) {
									insertPs.setLong(1, currentPatient.number);
									insertPs.setString(2, currentPatient.name);
									insertPs.setInt(3, currentPatient.age);
									insertPs.setString(4, currentPatient.healthIssue);
									insertPs.setString(5, currentPatient.situation);
									insertPs.setInt(6, currentPatient.billing);
									insertPs.setBoolean(7, currentPatient.isBillPaid);
									insertPs.executeUpdate();
								}
							}
						}
					}

					boolean inSubmenue = true;

					// --------------------patient sub-menu--------------------
					while (inSubmenue) {
						System.out.println("\n1. book appoinment \n2. emergency \n3. bill payment \n4. back to main menu");
						System.out.println("enter your requirement");
						int subMenu = sc.nextInt();
						sc.nextLine();

						switch (subMenu) {
						case 1 -> { // appointment
							currentPatient.bookAppointment();
							updatePatient(con, currentPatient);
						}
						case 2 -> { // emergency
							currentPatient.emergency();
							updatePatient(con, currentPatient);
						}
						case 3 -> { // bill payment
							if (currentPatient.billing == 0) {
								currentPatient.billPayment(0);
							} else {
								System.out.println("Pending bill: $" + currentPatient.billing);
								System.out.println("Enter amount to pay:");
								int amount = sc.nextInt();
								sc.nextLine();
								currentPatient.billPayment(amount);
							}
							updatePatient(con, currentPatient);
						}
						case 4 -> { // exit
							inSubmenue = false;
						}
						default -> {
							System.out.println("invalid input");
						}
						}
					}
				}

				case 3 -> {
					System.out.println("thank you");
					mainLoop = false;
				}
				default -> {
					System.out.println("invalid input");
				}
				}
			}
		} 
        catch (SQLException e) {
			System.out.println("Database error: " + e.getMessage());
		}

		sc.close();
	}

	static void updatePatient(Connection con, Patient p) throws SQLException {
		String sql = "UPDATE patients SET situation = ?, billing = ?, is_bill_paid = ? WHERE number = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, p.situation);
			ps.setInt(2, p.billing);
			ps.setBoolean(3, p.isBillPaid);
			ps.setLong(4, p.number);
			ps.executeUpdate();
		}
	}

	static void showPatients(Connection con, String query, String emptyMsg) throws SQLException {
		boolean found = false;
		try (PreparedStatement ps = con.prepareStatement(query);
			 ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Patient p = new Patient(
					rs.getString("name"),
					rs.getInt("age"),
					rs.getLong("number"),
					rs.getString("health_issue"),
					rs.getString("situation")
				);
				p.billing = rs.getInt("billing");
				p.isBillPaid = rs.getBoolean("is_bill_paid");
				System.out.println("--------------------");
				p.patient();
				found = true;
			}
		}
		if (!found) {
			System.out.println(emptyMsg);
		}
	}
}
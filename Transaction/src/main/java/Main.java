public class Main {

    public static void main(String[] args) {

        try {

            StudentDao dao = new StudentDaoImpl(
                    DatabaseConfig.getDataSource()
            );

            Student s = new Student(
                    "Den ",
                    "DN@gmail.com"
            );

            dao.save(s);

            System.out.println("Student saved!");

            System.out.println(dao.findById(s.getId()));

            for (Student student : dao.findAll()) {
                System.out.println(student);
            }

        } finally {

            // Close the connection pool when application shuts down
            DatabaseConfig.shutdown();
        }
    }
}
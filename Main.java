import java.util.Objects;

/**
 * Практическая работа №2: классы Author и Ball с тестированием.
 * Все классы размещены в одном файле согласно требованию.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Author / TestAuthor ===");
        Author author = new Author("Tan Ah Teck", "ahteck@example.com", 'M');
        System.out.println(author);
        author.setEmail("tan@example.com");
        System.out.println("Имя: " + author.getName());
        System.out.println("Email после изменения: " + author.getEmail());
        System.out.println("Пол: " + author.getGender());

        System.out.println("\n=== Ball / TestBall ===");
        Ball ball = new Ball(100, 100);
        System.out.println(ball);
        ball.setXYSpeed(2, 3);
        ball.move();
        System.out.println("После движения: " + ball);
        ball.move(30, 15);
        System.out.println("После перемещения на (30, 15): " + ball);
    }

    static class Author {
        private final String name;
        private String email;
        private final char gender;

        public Author(String name, String email, char gender) {
            this.name = Objects.requireNonNull(name, "name");
            this.email = Objects.requireNonNull(email, "email");
            char normalized = Character.toUpperCase(gender);
            if (normalized != 'M' && normalized != 'F' && normalized != 'U') {
                throw new IllegalArgumentException("Пол должен быть M, F или U");
            }
            this.gender = normalized;
        }

        public String getName() { return name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = Objects.requireNonNull(email, "email"); }
        public char getGender() { return gender; }

        @Override
        public String toString() {
            String title = gender == 'M' ? "Mr." : gender == 'F' ? "Ms." : "Mx.";
            return title + " " + name + " (" + email + ")";
        }
    }

    static class Ball {
        private double x;
        private double y;
        private double xSpeed;
        private double ySpeed;

        public Ball() { this(0.0, 0.0); }
        public Ball(double x, double y) { setXY(x, y); }

        public double getX() { return x; }
        public double getY() { return y; }
        public void setX(double x) { this.x = x; }
        public void setY(double y) { this.y = y; }
        public void setXY(double x, double y) { this.x = x; this.y = y; }
        public double getXSpeed() { return xSpeed; }
        public double getYSpeed() { return ySpeed; }
        public void setXSpeed(double xSpeed) { this.xSpeed = xSpeed; }
        public void setYSpeed(double ySpeed) { this.ySpeed = ySpeed; }
        public void setXYSpeed(double xSpeed, double ySpeed) {
            this.xSpeed = xSpeed;
            this.ySpeed = ySpeed;
        }
        public void move() { x += xSpeed; y += ySpeed; }
        public void move(double xDisp, double yDisp) { x += xDisp; y += yDisp; }

        @Override
        public String toString() {
            return String.format("Ball @ (%.2f, %.2f), speed=(%.2f, %.2f)", x, y, xSpeed, ySpeed);
        }
    }
}
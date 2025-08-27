import java.awt.*; // Импортируем, чтобы использовать классы Graphics (для рисования) и Color

// Этот класс — "чертеж" для любого объекта-игрока в нашей игре.
// Он инкапсулирует (собирает в одном месте) все данные и поведение игрока.
public class Player {

    // --- ПОЛЯ КЛАССА (данные, описывающие состояние игрока) ---
    private int x;          // Текущая координата X
    private int y;          // Текущая координата Y
    private int speed;      // Скорость движения
    private int size;       // Размер (ширина и высота)

    // Флаги для отслеживания зажатых клавиш
    private boolean movingLeft = false;
    private boolean movingRight = false;
    private boolean movingUp = false;
    private boolean movingDown = false;

    // --- КОНСТРУКТОР (выполняется при создании `new Player(...)`) ---
    // Он принимает начальные параметры и инициализирует состояние объекта.
    public Player(int startX, int startY, int speed, int size) {
        this.x = startX;     // `this.x` - это поле этого объекта. `startX` - это параметр, который пришел.
        this.y = startY;
        this.speed = speed;
        this.size = size;
    }

    // --- МЕТОДЫ КЛАССА (поведение игрока) ---

    // Метод, обновляющий состояние игрока. Вызывается в каждом кадре.
    public void update() {
        if (movingLeft) {
            x -= speed;
        }
        if (movingRight) {
            x += speed;
        }
        if (movingUp) {
            y -= speed;
        }
        if (movingDown) {
            y += speed;
        }
    }

    // Метод, отвечающий за отрисовку игрока на экране.
    // Он принимает "кисть" (Graphics g), которой будет рисовать.
    public void draw(Graphics g) {
        g.setColor(Color.WHITE);          // Устанавливаем белый цвет
        g.fillRect(x, y, size, size); // Рисуем прямоугольник по своим координатам и размеру
    }

    // --- МЕТОДЫ-СЕТТЕРЫ ---
    // Эти публичные методы нужны, чтобы внешний мир (в нашем случае GamePanel)
    // мог изменять внутреннее состояние игрока (наши флаги движения).
    public void setMovingLeft(boolean movingLeft) {
        this.movingLeft = movingLeft;
    }
    public void setMovingRight(boolean movingRight) {
        this.movingRight = movingRight;
    }
    public void setMovingUp(boolean movingUp) {
        this.movingUp = movingUp;
    }
    public void setMovingDown(boolean movingDown) {
        this.movingDown = movingDown;
    }
}
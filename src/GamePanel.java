import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// GamePanel теперь выступает в роли "сцены" или "игрового мира".
public class GamePanel extends JPanel {

    // Панель больше не хранит разрозненные координаты и флаги игрока.
    // Вместо этого она хранит один-единственный объект типа Player.
    private final Player player;

    public GamePanel() {
        setBackground(Color.BLACK);
        setFocusable(true);

        // В конструкторе мы создаем наш объект-игрок, передавая ему все нужные параметры.
        this.player = new Player(350, 450, 5, 50);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyEvent(e.getKeyCode(), true);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                handleKeyEvent(e.getKeyCode(), false);
            }
        });

        Timer gameLoop = new Timer(16, _ -> {
            // Теперь игровой цикл очень простой и понятный:
            player.update(); // 1. Говорим игроку обновить свое состояние.
            repaint();       // 2. Просим перерисовать панель.
        });
        gameLoop.start();
    }

    // Метод обработки клавиатуры теперь не меняет внутренние флаги панели,
    // а вызывает публичные методы объекта "player".
    private void handleKeyEvent(int keyCode, boolean isPressed) {
        switch (keyCode) {
            case KeyEvent.VK_LEFT:
                player.setMovingLeft(isPressed);
                break;
            case KeyEvent.VK_RIGHT:
                player.setMovingRight(isPressed);
                break;
            case KeyEvent.VK_UP:
                player.setMovingUp(isPressed);
                break;
            case KeyEvent.VK_DOWN:
                player.setMovingDown(isPressed);
                break;
        }
    }


    // Метод отрисовки теперь тоже предельно прост.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Очищаем экран

        // Говорим нашему игроку: "Нарисуй себя на этом холсте (g)".
        player.draw(g);

        // Если бы у нас были враги, мы бы написали:
        // for (Enemy enemy : enemies) {
        //     enemy.draw(g);
        // }
        // Код остается чистым!
    }
}
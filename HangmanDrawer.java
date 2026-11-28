package view;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;

/**
 * Dibuja el muñeco del ahorcado según el número de errores (0 a 6).
 *
 *
 * Etapas:
 *   0 -> solo la horca
 *   1 -> cabeza
 *   2 -> cuerpo
 *   3 -> brazo izquierdo
 *   4 -> brazo derecho
 *   5 -> pierna izquierda
 *   6 -> pierna derecha (partida perdida)
 */

public class HangmanDrawer extends Canvas {
    public static final double WIDTH = 100;
    public static final double HEIGHT = 125;

    private static final Color GALLOWS_COLOR = Color.web("#474747");
    private static final Color BODY_COLOR = Color.web("#b00020");

    public HangmanDrawer() {
        super(WIDTH, HEIGHT);
        draw(0);
    }

    /** Limpia el canvas y dibuja el estado correspondiente a la cantidad de errores. */
    public void draw(int mistakes) {
        int stage = Math.max(0, Math.min(mistakes, 6));
        GraphicsContext gc = getGraphicsContext2D();

        gc.clearRect(0, 0, WIDTH, HEIGHT);
        gc.setLineCap(StrokeLineCap.ROUND);

        drawGallows(gc);
        drawBody(gc, stage);
    }

    /** Vuelve al estado inicial (solo la horca). */
    public void reset() {
        draw(0);
    }

    private void drawGallows(GraphicsContext gc) {
        gc.setStroke(GALLOWS_COLOR);
        gc.setLineWidth(4);

        gc.strokeLine(10, 118, 70, 118);  // base
        gc.strokeLine(25, 118, 25, 10);   // poste
        gc.strokeLine(25, 10, 70, 10);    // viga

        gc.setLineWidth(2);
        gc.strokeLine(70, 10, 70, 25);    // cuerda
    }

    private void drawBody(GraphicsContext gc, int stage) {
        gc.setStroke(BODY_COLOR);
        gc.setLineWidth(3);

        if (stage >= 1) {
            gc.strokeOval(61, 25, 18, 18);        // cabeza
        }
        if (stage >= 2) {
            gc.strokeLine(70, 43, 70, 80);        // cuerpo
        }
        if (stage >= 3) {
            gc.strokeLine(70, 52, 55, 68);        // brazo izquierdo
        }
        if (stage >= 4) {
            gc.strokeLine(70, 52, 85, 68);        // brazo derecho
        }
        if (stage >= 5) {
            gc.strokeLine(70, 80, 56, 102);       // pierna izquierda
        }
        if (stage >= 6) {
            gc.strokeLine(70, 80, 84, 102);       // pierna derecha
        }
    }
}

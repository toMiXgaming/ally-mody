package pl.allypad;

/**
 * Ruch z gałki zamieniony na jeden z 8 kierunków klawiatury (W, A, S, D i skosy).
 *
 * <p>Serwer i antycheaty (Grim) dostają od klienta tylko wciśnięte „klawisze” ruchu i liczą prędkość tak,
 * jakby gracz szedł klawiaturą. Ruch z częściowym wychyleniem gałki był wolniejszy albo krzywy, więc
 * Grim widział różnicę przy każdym kroku i cofał gracza. Dlatego gałka daje dokładnie to, co klawiatura.</p>
 */
public final class PadMovement {

    private PadMovement() {
    }

    /** Kierunek {x (w lewo +), y (do przodu +)} jak z klawiszy: składowe -1, 0 albo 1. */
    public static int[] direction(float x, float y) {
        if (Math.hypot(x, y) < 0.01) return new int[]{0, 0};
        double sector = Math.rint(Math.atan2(y, x) / (Math.PI / 4));
        double angle = sector * (Math.PI / 4);
        return new int[]{(int) Math.round(Math.cos(angle)), (int) Math.round(Math.sin(angle))};
    }

    /** Wektor ruchu jak w KeyboardInput (Vec2.normalized w Minecrafcie). */
    public static float[] vector(int x, int y) {
        float fx = x, fy = y;
        float length = (float) Math.sqrt(fx * fx + fy * fy);
        if (length < 1.0E-4F) return new float[]{0, 0};
        return new float[]{fx / length, fy / length};
    }
}

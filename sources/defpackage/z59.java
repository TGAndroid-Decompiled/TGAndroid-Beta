package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class z59 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final y59 c;
    public static final y59 d;
    public static final y59 e;
    public static final y59 f;
    public static final y59 g;
    public static final y59 h;
    public static final y59 i;
    public static final y59 j;
    public static final y59 k;
    public static final y59 l;
    public static final y59 m;
    public static final y59 n;
    public static final y59 o;
    public static final y59 p;
    public static final y59 q;
    public static final y59 r;
    public static final y59 s;
    public static final y59 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = a69.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = a69.j(linearInterpolator, 0, 240, 240, false);
        e = a69.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = a69.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = a69.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = a69.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = a69.j(new DecelerateInterpolator(), 210, 425, 560, false);
        q53 q53Var = q53.h;
        j = a69.j(q53Var, 0, 320, 560, false);
        k = a69.j(q53Var, 40, 320, 560, false);
        l = a69.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = a69.j(q53Var, 0, 460, 560, false);
        n = a69.j(q53Var, 0, 325, 560, false);
        o = a69.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = a69.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = a69.j(q53Var, 60, 320, 560, false);
        r = a69.j(q53Var, 90, 380, 560, false);
        s = a69.j(q53Var, 110, 440, 560, false);
        t = a69.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}

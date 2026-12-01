package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class x59 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final w59 c;
    public static final w59 d;
    public static final w59 e;
    public static final w59 f;
    public static final w59 g;
    public static final w59 h;
    public static final w59 i;
    public static final w59 j;
    public static final w59 k;
    public static final w59 l;
    public static final w59 m;
    public static final w59 n;
    public static final w59 o;
    public static final w59 p;
    public static final w59 q;
    public static final w59 r;
    public static final w59 s;
    public static final w59 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = y59.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = y59.j(linearInterpolator, 0, 240, 240, false);
        e = y59.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = y59.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = y59.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = y59.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = y59.j(new DecelerateInterpolator(), 210, 425, 560, false);
        q53 q53Var = q53.h;
        j = y59.j(q53Var, 0, 320, 560, false);
        k = y59.j(q53Var, 40, 320, 560, false);
        l = y59.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = y59.j(q53Var, 0, 460, 560, false);
        n = y59.j(q53Var, 0, 325, 560, false);
        o = y59.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = y59.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = y59.j(q53Var, 60, 320, 560, false);
        r = y59.j(q53Var, 90, 380, 560, false);
        s = y59.j(q53Var, 110, 440, 560, false);
        t = y59.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}

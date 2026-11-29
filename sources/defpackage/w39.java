package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class w39 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final v39 c;
    public static final v39 d;
    public static final v39 e;
    public static final v39 f;
    public static final v39 g;
    public static final v39 h;
    public static final v39 i;
    public static final v39 j;
    public static final v39 k;
    public static final v39 l;
    public static final v39 m;
    public static final v39 n;
    public static final v39 o;
    public static final v39 p;
    public static final v39 q;
    public static final v39 r;
    public static final v39 s;
    public static final v39 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = x39.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = x39.j(linearInterpolator, 0, 240, 240, false);
        e = x39.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = x39.j(new r53(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = x39.j(new r53(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = x39.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = x39.j(new DecelerateInterpolator(), 210, 425, 560, false);
        r53 r53Var = r53.h;
        j = x39.j(r53Var, 0, 320, 560, false);
        k = x39.j(r53Var, 40, 320, 560, false);
        l = x39.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = x39.j(r53Var, 0, 460, 560, false);
        n = x39.j(r53Var, 0, 325, 560, false);
        o = x39.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = x39.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = x39.j(r53Var, 60, 320, 560, false);
        r = x39.j(r53Var, 90, 380, 560, false);
        s = x39.j(r53Var, 110, 440, 560, false);
        t = x39.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}

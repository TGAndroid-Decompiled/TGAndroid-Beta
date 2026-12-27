package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
public abstract class wi9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final vi9 c;
    public static final vi9 d;
    public static final vi9 e;
    public static final vi9 f;
    public static final vi9 g;
    public static final vi9 h;
    public static final vi9 i;
    public static final vi9 j;
    public static final vi9 k;
    public static final vi9 l;
    public static final vi9 m;
    public static final vi9 n;
    public static final vi9 o;
    public static final vi9 p;
    public static final vi9 q;
    public static final vi9 r;
    public static final vi9 s;
    public static final vi9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = xi9.j(new DecelerateInterpolator(), 0, 240, 240, false);
        d = xi9.j(linearInterpolator, 0, 240, 240, false);
        e = xi9.j(new DecelerateInterpolator(), 220, 240, 240, false);
        f = xi9.j(new d93(0.7f, -0.6f, 0.4f, 1.0f), 0, 200, 560, false);
        g = xi9.j(new d93(0.7f, -0.6f, 0.4f, 1.0f), 200, 400, 560, true);
        h = xi9.j(new DecelerateInterpolator(), 0, 150, 560, false);
        i = xi9.j(new DecelerateInterpolator(), 210, 425, 560, false);
        d93 d93Var = d93.h;
        j = xi9.j(d93Var, 0, 320, 560, false);
        k = xi9.j(d93Var, 40, 320, 560, false);
        l = xi9.j(new DecelerateInterpolator(), 0, 250, 560, false);
        m = xi9.j(d93Var, 0, 460, 560, false);
        n = xi9.j(d93Var, 0, 325, 560, false);
        o = xi9.j(new DecelerateInterpolator(), 150, 250, 560, false);
        p = xi9.j(new DecelerateInterpolator(), 200, 480, 560, false);
        q = xi9.j(d93Var, 60, 320, 560, false);
        r = xi9.j(d93Var, 90, 380, 560, false);
        s = xi9.j(d93Var, 110, 440, 560, false);
        t = xi9.j(new DecelerateInterpolator(), 200, 460, 560, false);
    }
}

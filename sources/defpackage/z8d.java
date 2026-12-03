package defpackage;

import android.view.WindowInsets;
public final class z8d extends y8d {
    public static final d9d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = d9d.h(null, windowInsets);
    }

    public z8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
    }

    @Override
    public eu5 f(int i) {
        return eu5.c(this.c.getInsets(c9d.a(i)));
    }

    @Override
    public eu5 g(int i) {
        return eu5.c(this.c.getInsetsIgnoringVisibility(c9d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(c9d.a(i));
    }
}

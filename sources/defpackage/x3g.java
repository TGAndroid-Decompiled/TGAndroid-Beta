package defpackage;

import android.view.WindowInsets;
public final class x3g extends w3g {
    public static final b4g s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = b4g.h(null, windowInsets);
    }

    public x3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
    }

    @Override
    public ex5 f(int i) {
        return ex5.c(this.c.getInsets(a4g.a(i)));
    }

    @Override
    public ex5 g(int i) {
        return ex5.c(this.c.getInsetsIgnoringVisibility(a4g.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(a4g.a(i));
    }
}

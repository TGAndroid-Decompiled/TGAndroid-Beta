package defpackage;

import android.view.WindowInsets;
public final class x7d extends w7d {
    public static final b8d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = b8d.h(null, windowInsets);
    }

    public x7d(b8d b8dVar, WindowInsets windowInsets) {
        super(b8dVar, windowInsets);
    }

    @Override
    public kt5 f(int i) {
        return kt5.c(this.c.getInsets(a8d.a(i)));
    }

    @Override
    public kt5 g(int i) {
        return kt5.c(this.c.getInsetsIgnoringVisibility(a8d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(a8d.a(i));
    }
}

package defpackage;

import android.view.WindowInsets;
public final class ynd extends xnd {
    public static final cod s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = cod.h(null, windowInsets);
    }

    public ynd(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
    }

    @Override
    public u16 f(int i) {
        return u16.c(this.c.getInsets(bod.a(i)));
    }

    @Override
    public u16 g(int i) {
        return u16.c(this.c.getInsetsIgnoringVisibility(bod.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(bod.a(i));
    }
}

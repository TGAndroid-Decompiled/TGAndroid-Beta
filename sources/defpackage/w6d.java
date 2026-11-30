package defpackage;

import android.view.WindowInsets;
public final class w6d extends v6d {
    public static final a7d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = a7d.h(null, windowInsets);
    }

    public w6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
    }

    @Override
    public os5 f(int i) {
        return os5.c(this.c.getInsets(z6d.a(i)));
    }

    @Override
    public os5 g(int i) {
        return os5.c(this.c.getInsetsIgnoringVisibility(z6d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(z6d.a(i));
    }
}

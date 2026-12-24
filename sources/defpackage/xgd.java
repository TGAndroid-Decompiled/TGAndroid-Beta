package defpackage;

import android.view.WindowInsets;
public final class xgd extends wgd {
    public static final bhd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = bhd.h(null, windowInsets);
    }

    public xgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
    }

    @Override
    public hx5 f(int i) {
        return hx5.c(this.c.getInsets(ahd.a(i)));
    }

    @Override
    public hx5 g(int i) {
        return hx5.c(this.c.getInsetsIgnoringVisibility(ahd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(ahd.a(i));
    }
}

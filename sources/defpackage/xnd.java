package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class xnd extends wnd {
    public static final cod r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = cod.h(null, windowInsets);
    }

    public xnd(cod codVar, WindowInsets windowInsets) {
        super(codVar, windowInsets);
    }

    @Override
    public u16 f(int i) {
        return u16.c(this.c.getInsets(aod.a(i)));
    }

    @Override
    public u16 g(int i) {
        return u16.c(this.c.getInsetsIgnoringVisibility(aod.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(aod.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

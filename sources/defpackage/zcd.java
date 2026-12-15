package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class zcd extends ycd {
    public static final edd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = edd.h(null, windowInsets);
    }

    public zcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar, windowInsets);
    }

    @Override
    public sw5 f(int i) {
        return sw5.c(this.c.getInsets(cdd.a(i)));
    }

    @Override
    public sw5 g(int i) {
        return sw5.c(this.c.getInsetsIgnoringVisibility(cdd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(cdd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

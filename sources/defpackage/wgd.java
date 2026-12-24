package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class wgd extends vgd {
    public static final bhd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = bhd.h(null, windowInsets);
    }

    public wgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
    }

    @Override
    public hx5 f(int i) {
        return hx5.c(this.c.getInsets(zgd.a(i)));
    }

    @Override
    public hx5 g(int i) {
        return hx5.c(this.c.getInsetsIgnoringVisibility(zgd.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(zgd.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class y8d extends x8d {
    public static final d9d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = d9d.h(null, windowInsets);
    }

    public y8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar, windowInsets);
    }

    @Override
    public eu5 f(int i) {
        return eu5.c(this.c.getInsets(b9d.a(i)));
    }

    @Override
    public eu5 g(int i) {
        return eu5.c(this.c.getInsetsIgnoringVisibility(b9d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(b9d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

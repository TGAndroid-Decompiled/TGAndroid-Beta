package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class z8d extends y8d {
    public static final e9d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = e9d.h(null, windowInsets);
    }

    public z8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar, windowInsets);
    }

    @Override
    public fu5 f(int i) {
        return fu5.c(this.c.getInsets(c9d.a(i)));
    }

    @Override
    public fu5 g(int i) {
        return fu5.c(this.c.getInsetsIgnoringVisibility(c9d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(c9d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

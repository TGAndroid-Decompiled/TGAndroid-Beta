package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class z7d extends y7d {
    public static final e8d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = e8d.h(null, windowInsets);
    }

    public z7d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
    }

    @Override
    public lt5 f(int i) {
        return lt5.c(this.c.getInsets(c8d.a(i)));
    }

    @Override
    public lt5 g(int i) {
        return lt5.c(this.c.getInsetsIgnoringVisibility(c8d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(c8d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

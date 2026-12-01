package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class w7d extends v7d {
    public static final b8d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = b8d.h(null, windowInsets);
    }

    public w7d(b8d b8dVar, WindowInsets windowInsets) {
        super(b8dVar, windowInsets);
    }

    @Override
    public kt5 f(int i) {
        return kt5.c(this.c.getInsets(z7d.a(i)));
    }

    @Override
    public kt5 g(int i) {
        return kt5.c(this.c.getInsetsIgnoringVisibility(z7d.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(z7d.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

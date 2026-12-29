package defpackage;

import android.view.View;
import android.view.WindowInsets;
public class w3g extends v3g {
    public static final b4g r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = b4g.h(null, windowInsets);
    }

    public w3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
    }

    @Override
    public ex5 f(int i) {
        return ex5.c(this.c.getInsets(z3g.a(i)));
    }

    @Override
    public ex5 g(int i) {
        return ex5.c(this.c.getInsetsIgnoringVisibility(z3g.a(i)));
    }

    @Override
    public boolean p(int i) {
        return this.c.isVisible(z3g.a(i));
    }

    @Override
    public final void d(View view) {
    }
}

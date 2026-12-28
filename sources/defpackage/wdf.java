package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class wdf implements View.OnApplyWindowInsetsListener {
    public g0g a = null;
    public final View b;
    public final c08 c;

    public wdf(View view, c08 c08Var) {
        this.b = view;
        this.c = c08Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        g0g h = g0g.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        c08 c08Var = this.c;
        if (i < 30) {
            xdf.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return c08Var.q1(view, h).g();
            }
        }
        this.a = h;
        g0g q1 = c08Var.q1(view, h);
        if (i >= 30) {
            return q1.g();
        }
        WeakHashMap weakHashMap = fef.a;
        vdf.c(view);
        return q1.g();
    }
}

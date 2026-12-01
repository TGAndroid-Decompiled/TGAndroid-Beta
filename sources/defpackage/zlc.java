package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class zlc implements View.OnApplyWindowInsetsListener {
    public b8d a = null;
    public final View b;
    public final rv7 c;

    public zlc(View view, rv7 rv7Var) {
        this.b = view;
        this.c = rv7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        b8d h = b8d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        rv7 rv7Var = this.c;
        if (i < 30) {
            amc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return rv7Var.q0(view, h).g();
            }
        }
        this.a = h;
        b8d q0 = rv7Var.q0(view, h);
        if (i >= 30) {
            return q0.g();
        }
        WeakHashMap weakHashMap = imc.a;
        ylc.c(view);
        return q0.g();
    }
}

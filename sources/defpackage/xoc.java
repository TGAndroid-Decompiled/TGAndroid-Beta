package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class xoc implements View.OnApplyWindowInsetsListener {
    public zad a = null;
    public final View b;
    public final by7 c;

    public xoc(View view, by7 by7Var) {
        this.b = view;
        this.c = by7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        zad h = zad.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        by7 by7Var = this.c;
        if (i < 30) {
            yoc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return by7Var.w0(view, h).g();
            }
        }
        this.a = h;
        zad w0 = by7Var.w0(view, h);
        if (i >= 30) {
            return w0.g();
        }
        WeakHashMap weakHashMap = gpc.a;
        woc.c(view);
        return w0.g();
    }
}

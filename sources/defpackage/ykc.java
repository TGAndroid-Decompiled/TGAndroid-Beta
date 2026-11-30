package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
public final class ykc implements View.OnApplyWindowInsetsListener {
    public a7d a = null;
    public final View b;
    public final qu7 c;

    public ykc(View view, qu7 qu7Var) {
        this.b = view;
        this.c = qu7Var;
    }

    @Override
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        a7d h = a7d.h(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        qu7 qu7Var = this.c;
        if (i < 30) {
            zkc.a(windowInsets, this.b);
            if (h.equals(this.a)) {
                return qu7Var.O(view, h).g();
            }
        }
        this.a = h;
        a7d O = qu7Var.O(view, h);
        if (i >= 30) {
            return O.g();
        }
        WeakHashMap weakHashMap = hlc.a;
        xkc.c(view);
        return O.g();
    }
}

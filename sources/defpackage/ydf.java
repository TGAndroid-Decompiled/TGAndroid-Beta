package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class ydf {
    public static g0g a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        g0g h = g0g.h(null, rootWindowInsets);
        d0g d0gVar = h.a;
        d0gVar.r(h);
        d0gVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}

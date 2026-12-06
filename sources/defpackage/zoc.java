package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class zoc {
    public static zad a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        zad h = zad.h(null, rootWindowInsets);
        wad wadVar = h.a;
        wadVar.r(h);
        wadVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class vuc {
    public static bhd a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        bhd h = bhd.h(null, rootWindowInsets);
        ygd ygdVar = h.a;
        ygdVar.r(h);
        ygdVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class ypf {
    public static qbg a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        qbg h = qbg.h(null, rootWindowInsets);
        nbg nbgVar = h.a;
        nbgVar.r(h);
        nbgVar.d(view.getRootView());
        return h;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}

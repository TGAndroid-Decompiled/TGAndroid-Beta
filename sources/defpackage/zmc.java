package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class zmc {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = lnc.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}

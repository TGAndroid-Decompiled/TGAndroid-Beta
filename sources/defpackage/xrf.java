package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
public abstract class xrf {
    public static void a(Window window) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            g3b.u(window);
        } else if (i >= 30) {
            g3b.t(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }
}

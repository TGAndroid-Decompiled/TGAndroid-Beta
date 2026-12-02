package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
public abstract class w9f {
    public static void a(Window window) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            dqa.t(window);
        } else if (i >= 30) {
            dqa.s(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }
}

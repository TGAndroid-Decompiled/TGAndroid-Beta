package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
public abstract class wq {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, cr crVar) {
        Objects.requireNonNull(crVar);
        vq vqVar = new vq(crVar, (byte) 0);
        wh.a(obj).registerOnBackInvokedCallback(1000000, vqVar);
        return vqVar;
    }

    public static void c(Object obj, Object obj2) {
        wh.a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}

package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class wlf {
    public static WeakReference b;
    public final mb4 a;

    public wlf(Context context) {
        this.a = new e15(context, q0e.a, vn.g, new rlf((byte) 19));
    }

    public static synchronized wlf a(LaunchActivity launchActivity) {
        wlf wlfVar;
        synchronized (wlf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                wlfVar = null;
            } else {
                wlfVar = (wlf) weakReference.get();
            }
            if (wlfVar == null) {
                wlfVar = new wlf(launchActivity.getApplicationContext());
                b = new WeakReference(wlfVar);
            }
        }
        return wlfVar;
    }
}

package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class ztf {
    public static WeakReference b;
    public final pe4 a;

    public ztf(Context context) {
        this.a = new c65(context, u8e.a, xo.g, new utf((byte) 19));
    }

    public static synchronized ztf a(LaunchActivity launchActivity) {
        ztf ztfVar;
        synchronized (ztf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                ztfVar = null;
            } else {
                ztfVar = (ztf) weakReference.get();
            }
            if (ztfVar == null) {
                ztfVar = new ztf(launchActivity.getApplicationContext());
                b = new WeakReference(ztfVar);
            }
        }
        return ztfVar;
    }
}

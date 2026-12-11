package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class wrf {
    public static WeakReference b;
    public final zd4 a;

    public wrf(Context context) {
        this.a = new k55(context, s6e.a, wo.g, new rrf((byte) 19));
    }

    public static synchronized wrf a(LaunchActivity launchActivity) {
        wrf wrfVar;
        synchronized (wrf.class) {
            WeakReference weakReference = b;
            if (weakReference == null) {
                wrfVar = null;
            } else {
                wrfVar = (wrf) weakReference.get();
            }
            if (wrfVar == null) {
                wrfVar = new wrf(launchActivity.getApplicationContext());
                b = new WeakReference(wrfVar);
            }
        }
        return wrfVar;
    }
}

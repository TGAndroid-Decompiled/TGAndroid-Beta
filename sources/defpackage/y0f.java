package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class y0f {
    public static boolean a(x76 x76Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(x76Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && x76Var == x76.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(x76 x76Var) {
        x76[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (x76 x76Var2 : x76.values()) {
            ComponentName a = x76Var2.a(context);
            if (x76Var2 == x76Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}

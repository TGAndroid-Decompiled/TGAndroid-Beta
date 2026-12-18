package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import org.telegram.messenger.a;
public abstract class ydf {
    public static boolean a(ce6 ce6Var) {
        Context context = a.b;
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(ce6Var.a(context));
        if (componentEnabledSetting == 1 || (componentEnabledSetting == 0 && ce6Var == ce6.DEFAULT)) {
            return true;
        }
        return false;
    }

    public static void b(ce6 ce6Var) {
        ce6[] values;
        int i;
        Context context = a.b;
        PackageManager packageManager = context.getPackageManager();
        for (ce6 ce6Var2 : ce6.values()) {
            ComponentName a = ce6Var2.a(context);
            if (ce6Var2 == ce6Var) {
                i = 1;
            } else {
                i = 2;
            }
            packageManager.setComponentEnabledSetting(a, i, 1);
        }
    }
}

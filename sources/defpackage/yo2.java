package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public abstract class yo2 {
    public static final x23 a = new x23("CommonUtils", "", (byte) 1);

    public static String a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            String concat = "Exception thrown when trying to get app version ".concat(e.toString());
            x23 x23Var = a;
            if (Log.isLoggable(x23Var.b, 6)) {
                String str = x23Var.c;
                if (str != null) {
                    concat = str.concat(concat);
                }
                Log.e("CommonUtils", concat);
                return "";
            }
            return "";
        }
    }
}

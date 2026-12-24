package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class zka {
    public static final zka a = new Object();
    public static final pr4 b;

    static {
        v36 v36Var = new v36();
        v36Var.a(yka.class, d90.a);
        v36Var.a(ela.class, e90.a);
        v36Var.a(j93.class, b90.a);
        v36Var.a(rs.class, a90.a);
        v36Var.a(sk.class, z80.a);
        v36Var.a(zy8.class, c90.a);
        v36Var.d = true;
        b = new pr4(v36Var, (byte) 10);
    }

    public static rs a(dm4 dm4Var) {
        String valueOf;
        dm4Var.a();
        Context context = dm4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        dm4Var.a();
        String str2 = dm4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        dm4Var.a();
        zy8 f = t4.f(context);
        dm4Var.a();
        return new rs(str2, new sk(packageName, str3, str, f, t4.c(context)));
    }
}

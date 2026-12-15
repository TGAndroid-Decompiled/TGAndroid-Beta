package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
public final class xia {
    public static final xia a = new Object();
    public static final ul4 b;

    static {
        f36 f36Var = new f36();
        f36Var.a(wia.class, d90.a);
        f36Var.a(cja.class, e90.a);
        f36Var.a(o93.class, b90.a);
        f36Var.a(rs.class, a90.a);
        f36Var.a(sk.class, z80.a);
        f36Var.a(dx8.class, c90.a);
        f36Var.d = true;
        b = new ul4(f36Var, (byte) 12);
    }

    public static rs a(gm4 gm4Var) {
        String valueOf;
        gm4Var.a();
        Context context = gm4Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            valueOf = String.valueOf(packageInfo.getLongVersionCode());
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        gm4Var.a();
        String str2 = gm4Var.c.b;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        gm4Var.a();
        dx8 g = t4.g(context);
        gm4Var.a();
        return new rs(str2, new sk(packageName, str3, str, g, t4.d(context)));
    }
}

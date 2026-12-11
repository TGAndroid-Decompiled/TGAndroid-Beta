package defpackage;

import android.os.Build;
public final class y80 implements fy7 {
    public static final y80 a = new Object();
    public static final be4 b = be4.c("packageName");
    public static final be4 c = be4.c("versionName");
    public static final be4 d = be4.c("appBuildVersion");
    public static final be4 e = be4.c("deviceManufacturer");
    public static final be4 f = be4.c("currentProcessDetails");
    public static final be4 g = be4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        rk rkVar = (rk) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, rkVar.a);
        gy7Var.a(c, rkVar.b);
        gy7Var.a(d, rkVar.c);
        gy7Var.a(e, Build.MANUFACTURER);
        gy7Var.a(f, rkVar.d);
        gy7Var.a(g, rkVar.e);
    }
}

package defpackage;

import android.os.Build;
public final class z80 implements fz7 {
    public static final z80 a = new Object();
    public static final re4 b = re4.c("packageName");
    public static final re4 c = re4.c("versionName");
    public static final re4 d = re4.c("appBuildVersion");
    public static final re4 e = re4.c("deviceManufacturer");
    public static final re4 f = re4.c("currentProcessDetails");
    public static final re4 g = re4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        sk skVar = (sk) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, skVar.a);
        gz7Var.a(c, skVar.b);
        gz7Var.a(d, skVar.c);
        gz7Var.a(e, Build.MANUFACTURER);
        gz7Var.a(f, skVar.d);
        gz7Var.a(g, skVar.e);
    }
}

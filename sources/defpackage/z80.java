package defpackage;

import android.os.Build;
public final class z80 implements cz7 {
    public static final z80 a = new Object();
    public static final pe4 b = pe4.c("packageName");
    public static final pe4 c = pe4.c("versionName");
    public static final pe4 d = pe4.c("appBuildVersion");
    public static final pe4 e = pe4.c("deviceManufacturer");
    public static final pe4 f = pe4.c("currentProcessDetails");
    public static final pe4 g = pe4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        sk skVar = (sk) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, skVar.a);
        dz7Var.a(c, skVar.b);
        dz7Var.a(d, skVar.c);
        dz7Var.a(e, Build.MANUFACTURER);
        dz7Var.a(f, skVar.d);
        dz7Var.a(g, skVar.e);
    }
}

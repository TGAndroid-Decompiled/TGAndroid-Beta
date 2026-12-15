package defpackage;

import android.os.Build;
public final class z80 implements iz7 {
    public static final z80 a = new Object();
    public static final se4 b = se4.c("packageName");
    public static final se4 c = se4.c("versionName");
    public static final se4 d = se4.c("appBuildVersion");
    public static final se4 e = se4.c("deviceManufacturer");
    public static final se4 f = se4.c("currentProcessDetails");
    public static final se4 g = se4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        sk skVar = (sk) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, skVar.a);
        jz7Var.a(c, skVar.b);
        jz7Var.a(d, skVar.c);
        jz7Var.a(e, Build.MANUFACTURER);
        jz7Var.a(f, skVar.d);
        jz7Var.a(g, skVar.e);
    }
}

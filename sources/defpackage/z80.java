package defpackage;

import android.os.Build;
public final class z80 implements m08 {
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
        n08 n08Var = (n08) obj2;
        n08Var.a(b, skVar.a);
        n08Var.a(c, skVar.b);
        n08Var.a(d, skVar.c);
        n08Var.a(e, Build.MANUFACTURER);
        n08Var.a(f, skVar.d);
        n08Var.a(g, skVar.e);
    }
}

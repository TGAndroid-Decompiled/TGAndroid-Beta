package defpackage;

import android.os.Build;
public final class y80 implements sy7 {
    public static final y80 a = new Object();
    public static final ce4 b = ce4.c("packageName");
    public static final ce4 c = ce4.c("versionName");
    public static final ce4 d = ce4.c("appBuildVersion");
    public static final ce4 e = ce4.c("deviceManufacturer");
    public static final ce4 f = ce4.c("currentProcessDetails");
    public static final ce4 g = ce4.c("appProcessDetails");

    @Override
    public final void a(Object obj, Object obj2) {
        sk skVar = (sk) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, skVar.a);
        ty7Var.a(c, skVar.b);
        ty7Var.a(d, skVar.c);
        ty7Var.a(e, Build.MANUFACTURER);
        ty7Var.a(f, skVar.d);
        ty7Var.a(g, skVar.e);
    }
}

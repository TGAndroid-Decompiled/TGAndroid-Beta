package defpackage;

import android.os.Build;
public final class z80 implements sy7 {
    public static final z80 a = new Object();
    public static final ce4 b = ce4.c("appId");
    public static final ce4 c = ce4.c("deviceModel");
    public static final ce4 d = ce4.c("sessionSdkVersion");
    public static final ce4 e = ce4.c("osVersion");
    public static final ce4 f = ce4.c("logEnvironment");
    public static final ce4 g = ce4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        qs qsVar = (qs) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, qsVar.a);
        ty7Var.a(c, Build.MODEL);
        ty7Var.a(d, "3.0.8");
        ty7Var.a(e, Build.VERSION.RELEASE);
        ty7Var.a(f, wj6.LOG_ENVIRONMENT_PROD);
        ty7Var.a(g, qsVar.b);
    }
}

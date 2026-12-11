package defpackage;

import android.os.Build;
public final class z80 implements fy7 {
    public static final z80 a = new Object();
    public static final be4 b = be4.c("appId");
    public static final be4 c = be4.c("deviceModel");
    public static final be4 d = be4.c("sessionSdkVersion");
    public static final be4 e = be4.c("osVersion");
    public static final be4 f = be4.c("logEnvironment");
    public static final be4 g = be4.c("androidAppInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        qs qsVar = (qs) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, qsVar.a);
        gy7Var.a(c, Build.MODEL);
        gy7Var.a(d, "3.0.8");
        gy7Var.a(e, Build.VERSION.RELEASE);
        gy7Var.a(f, vj6.LOG_ENVIRONMENT_PROD);
        gy7Var.a(g, qsVar.b);
    }
}

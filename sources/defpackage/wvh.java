package defpackage;
public abstract class wvh {
    public static dq8 a(dq8 dq8Var, dq8 dq8Var2) {
        if (dq8Var != null) {
            dp4 dp4Var = dq8Var.a;
            if (dq8Var2 != null) {
                cq8 cq8Var = new cq8();
                for (int i = 0; i < dp4Var.a.size(); i++) {
                    if (dq8Var2.a(dp4Var.a(i))) {
                        cq8Var.a.c(dp4Var.a(i));
                    }
                }
                return cq8Var.b();
            }
        }
        return dq8.b;
    }

    public static void b(hq8 hq8Var, k47 k47Var) {
        int i = k47Var.b;
        long j = k47Var.c;
        fv5 fv5Var = k47Var.a;
        if (i == -1) {
            if (hq8Var.m0(20)) {
                hq8Var.N0(fv5Var);
            } else if (!fv5Var.isEmpty()) {
                hq8Var.D0((u07) fv5Var.get(0));
            }
        } else if (hq8Var.m0(20)) {
            hq8Var.T(fv5Var, k47Var.b, j);
        } else if (!fv5Var.isEmpty()) {
            hq8Var.r((u07) fv5Var.get(0), j);
        }
    }
}

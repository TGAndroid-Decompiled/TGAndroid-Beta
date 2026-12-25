package defpackage;
public abstract class wgf {
    public static aw8 a(aw8 aw8Var, aw8 aw8Var2) {
        if (aw8Var != null) {
            ft4 ft4Var = aw8Var.a;
            if (aw8Var2 != null) {
                zv8 zv8Var = new zv8();
                for (int i = 0; i < ft4Var.a.size(); i++) {
                    if (aw8Var2.a(ft4Var.a(i))) {
                        zv8Var.a.b(ft4Var.a(i));
                    }
                }
                return zv8Var.b();
            }
        }
        return aw8.b;
    }

    public static void b(ew8 ew8Var, t97 t97Var) {
        int i = t97Var.b;
        long j = t97Var.c;
        x06 x06Var = t97Var.a;
        if (i == -1) {
            if (ew8Var.m0(20)) {
                ew8Var.N0(x06Var);
            } else if (!x06Var.isEmpty()) {
                ew8Var.D0((d67) x06Var.get(0));
            }
        } else if (ew8Var.m0(20)) {
            ew8Var.T(x06Var, t97Var.b, j);
        } else if (!x06Var.isEmpty()) {
            ew8Var.r((d67) x06Var.get(0), j);
        }
    }
}

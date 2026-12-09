package defpackage;
public abstract class z2f {
    public static ao8 a(ao8 ao8Var, ao8 ao8Var2) {
        if (ao8Var != null) {
            tn4 tn4Var = ao8Var.a;
            if (ao8Var2 != null) {
                zn8 zn8Var = new zn8();
                for (int i = 0; i < tn4Var.a.size(); i++) {
                    if (ao8Var2.a(tn4Var.a(i))) {
                        zn8Var.a.b(tn4Var.a(i));
                    }
                }
                return zn8Var.b();
            }
        }
        return ao8.b;
    }

    public static void b(eo8 eo8Var, q27 q27Var) {
        int i = q27Var.b;
        long j = q27Var.c;
        cu5 cu5Var = q27Var.a;
        if (i == -1) {
            if (eo8Var.m0(20)) {
                eo8Var.N0(cu5Var);
            } else if (!cu5Var.isEmpty()) {
                eo8Var.D0((yy6) cu5Var.get(0));
            }
        } else if (eo8Var.m0(20)) {
            eo8Var.T(cu5Var, q27Var.b, j);
        } else if (!cu5Var.isEmpty()) {
            eo8Var.r((yy6) cu5Var.get(0), j);
        }
    }
}

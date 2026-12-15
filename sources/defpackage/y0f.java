package defpackage;
public abstract class y0f {
    public static void a(uub uubVar, uub uubVar2, int i) {
        if (uubVar != null && uubVar2 != null && uubVar != uubVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(uubVar.g);
            rp6 rp6Var = (rp6) uubVar2.f;
            for (rp6 rp6Var2 = (rp6) uubVar.f; rp6Var2 != rp6Var; rp6Var2 = (rp6) rp6Var2.f) {
                sb.append(((uub) rp6Var2).g);
                rp6Var2.g();
            }
            uubVar.g = sb.toString();
        }
    }

    public static void b(rp6 rp6Var, rp6 rp6Var2) {
        uub uubVar = null;
        uub uubVar2 = null;
        int i = 0;
        while (rp6Var != null) {
            if (rp6Var instanceof uub) {
                uubVar2 = (uub) rp6Var;
                if (uubVar == null) {
                    uubVar = uubVar2;
                }
                i = uubVar2.g.length() + i;
            } else {
                a(uubVar, uubVar2, i);
                uubVar = null;
                uubVar2 = null;
                i = 0;
            }
            if (rp6Var == rp6Var2) {
                break;
            }
            rp6Var = (rp6) rp6Var.f;
        }
        a(uubVar, uubVar2, i);
    }
}

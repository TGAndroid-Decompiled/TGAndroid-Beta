package defpackage;
public abstract class xrh {
    public static void a(nie nieVar, nie nieVar2, int i) {
        if (nieVar != null && nieVar2 != null && nieVar != nieVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(nieVar.g);
            rq6 rq6Var = (rq6) nieVar2.f;
            for (rq6 rq6Var2 = (rq6) nieVar.f; rq6Var2 != rq6Var; rq6Var2 = (rq6) rq6Var2.f) {
                sb.append(((nie) rq6Var2).g);
                rq6Var2.g();
            }
            nieVar.g = sb.toString();
        }
    }

    public static void b(rq6 rq6Var, rq6 rq6Var2) {
        nie nieVar = null;
        nie nieVar2 = null;
        int i = 0;
        while (rq6Var != null) {
            if (rq6Var instanceof nie) {
                nieVar2 = (nie) rq6Var;
                if (nieVar == null) {
                    nieVar = nieVar2;
                }
                i = nieVar2.g.length() + i;
            } else {
                a(nieVar, nieVar2, i);
                nieVar = null;
                nieVar2 = null;
                i = 0;
            }
            if (rq6Var == rq6Var2) {
                break;
            }
            rq6Var = (rq6) rq6Var.f;
        }
        a(nieVar, nieVar2, i);
    }
}

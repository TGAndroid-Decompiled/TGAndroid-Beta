package defpackage;
public abstract class x0i {
    public static void a(pre preVar, pre preVar2, int i) {
        if (preVar != null && preVar2 != null && preVar != preVar2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(preVar.g);
            an6 an6Var = (an6) preVar2.f;
            for (an6 an6Var2 = (an6) preVar.f; an6Var2 != an6Var; an6Var2 = (an6) an6Var2.f) {
                sb.append(((pre) an6Var2).g);
                an6Var2.g();
            }
            preVar.g = sb.toString();
        }
    }

    public static void b(an6 an6Var, an6 an6Var2) {
        pre preVar = null;
        pre preVar2 = null;
        int i = 0;
        while (an6Var != null) {
            if (an6Var instanceof pre) {
                preVar2 = (pre) an6Var;
                if (preVar == null) {
                    preVar = preVar2;
                }
                i = preVar2.g.length() + i;
            } else {
                a(preVar, preVar2, i);
                preVar = null;
                preVar2 = null;
                i = 0;
            }
            if (an6Var == an6Var2) {
                break;
            }
            an6Var = (an6) an6Var.f;
        }
        a(preVar, preVar2, i);
    }
}

package defpackage;
public abstract class w1f {
    public static final i23 a(i23 i23Var, i23 i23Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) i23Var.fold(bool, new or2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) i23Var2.fold(bool, new or2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return i23Var.plus(i23Var2);
        }
        or2 or2Var = new or2((byte) 3);
        t94 t94Var = t94.a;
        i23 i23Var3 = (i23) i23Var.fold(t94Var, or2Var);
        i23 i23Var4 = i23Var2;
        if (booleanValue2) {
            i23Var4 = i23Var2.fold(t94Var, new or2((byte) 4));
        }
        return i23Var3.plus(i23Var4);
    }

    public static final i23 b(q23 q23Var, i23 i23Var) {
        i23 a = a(q23Var.c(), i23Var, true);
        ki3 ki3Var = vv3.a;
        if (a != ki3Var && a.get(xr5.a) == null) {
            return a.plus(ki3Var);
        }
        return a;
    }

    public static final vsc c(v13 v13Var, i23 i23Var, Object obj) {
        vsc vscVar = null;
        if ((v13Var instanceof s23) && i23Var.get(wsc.a) != null) {
            s23 s23Var = (s23) v13Var;
            while (true) {
                if (!(s23Var instanceof tv3) && (s23Var = s23Var.getCallerFrame()) != null) {
                    if (s23Var instanceof vsc) {
                        vscVar = (vsc) s23Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (vscVar != null) {
                vscVar.T(i23Var, obj);
            }
        }
        return vscVar;
    }
}

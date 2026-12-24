package defpackage;
public abstract class z2f {
    public static final k23 a(k23 k23Var, k23 k23Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) k23Var.fold(bool, new qr2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) k23Var2.fold(bool, new qr2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return k23Var.plus(k23Var2);
        }
        qr2 qr2Var = new qr2((byte) 3);
        v94 v94Var = v94.a;
        k23 k23Var3 = (k23) k23Var.fold(v94Var, qr2Var);
        k23 k23Var4 = k23Var2;
        if (booleanValue2) {
            k23Var4 = k23Var2.fold(v94Var, new qr2((byte) 4));
        }
        return k23Var3.plus(k23Var4);
    }

    public static final k23 b(s23 s23Var, k23 k23Var) {
        k23 a = a(s23Var.c(), k23Var, true);
        mi3 mi3Var = xv3.a;
        if (a != mi3Var && a.get(bs5.a) == null) {
            return a.plus(mi3Var);
        }
        return a;
    }

    public static final euc c(x13 x13Var, k23 k23Var, Object obj) {
        euc eucVar = null;
        if ((x13Var instanceof u23) && k23Var.get(fuc.a) != null) {
            u23 u23Var = (u23) x13Var;
            while (true) {
                if (!(u23Var instanceof vv3) && (u23Var = u23Var.getCallerFrame()) != null) {
                    if (u23Var instanceof euc) {
                        eucVar = (euc) u23Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (eucVar != null) {
                eucVar.T(k23Var, obj);
            }
        }
        return eucVar;
    }
}

package defpackage;
public abstract class xdh {
    public static final hz2 a(hz2 hz2Var, hz2 hz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) hz2Var.fold(bool, new to2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) hz2Var2.fold(bool, new to2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return hz2Var.plus(hz2Var2);
        }
        to2 to2Var = new to2((byte) 3);
        z54 z54Var = z54.a;
        hz2 hz2Var3 = (hz2) hz2Var.fold(z54Var, to2Var);
        hz2 hz2Var4 = hz2Var2;
        if (booleanValue2) {
            hz2Var4 = hz2Var2.fold(z54Var, new to2((byte) 4));
        }
        return hz2Var3.plus(hz2Var4);
    }

    public static final hz2 b(pz2 pz2Var, hz2 hz2Var) {
        hz2 a = a(pz2Var.c(), hz2Var, true);
        jf3 jf3Var = qs3.a;
        if (a != jf3Var && a.get(dm5.b) == null) {
            return a.plus(jf3Var);
        }
        return a;
    }

    public static final a4f c(uy2 uy2Var, hz2 hz2Var, Object obj) {
        a4f a4fVar = null;
        if ((uy2Var instanceof rz2) && hz2Var.get(b4f.a) != null) {
            rz2 rz2Var = (rz2) uy2Var;
            while (true) {
                if (!(rz2Var instanceof os3) && (rz2Var = rz2Var.getCallerFrame()) != null) {
                    if (rz2Var instanceof a4f) {
                        a4fVar = (a4f) rz2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (a4fVar != null) {
                a4fVar.T(hz2Var, obj);
            }
        }
        return a4fVar;
    }
}

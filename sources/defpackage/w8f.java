package defpackage;
public abstract class w8f {
    public static final Object a(tz9 tz9Var, tz9 tz9Var2, av4 av4Var) {
        Object or2Var;
        Object C;
        try {
            rdc.a(2, av4Var);
            or2Var = av4Var.invoke(tz9Var2, tz9Var);
        } catch (Throwable th) {
            or2Var = new or2(th, false);
        }
        sz2 sz2Var = sz2.a;
        if (or2Var != sz2Var && (C = tz9Var.C(or2Var)) != wld.b) {
            if (!(C instanceof or2)) {
                return wld.a(C);
            }
            throw ((or2) C).a;
        }
        return sz2Var;
    }
}

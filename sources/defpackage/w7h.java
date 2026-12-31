package defpackage;
public abstract class w7h {
    public static final Object a(ux2 ux2Var, Object obj, Object obj2, vu4 vu4Var, hx2 hx2Var) {
        Object c = hrg.c(ux2Var, obj2);
        try {
            mta mtaVar = new mta(hx2Var, ux2Var);
            pef.a(2, vu4Var);
            Object invoke = vu4Var.invoke(obj, mtaVar);
            hrg.a(ux2Var, c);
            if (invoke == dy2.a) {
                hx2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            hrg.a(ux2Var, c);
            throw th;
        }
    }
}

package defpackage;
public abstract class y6e {
    public static final Object a(d03 d03Var, Object obj, Object obj2, jw4 jw4Var, qz2 qz2Var) {
        Object c = itd.c(d03Var, obj2);
        try {
            b0b b0bVar = new b0b(qz2Var, d03Var);
            zhc.a(2, jw4Var);
            Object invoke = jw4Var.invoke(obj, b0bVar);
            itd.a(d03Var, c);
            if (invoke == m03.a) {
                qz2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            itd.a(d03Var, c);
            throw th;
        }
    }
}

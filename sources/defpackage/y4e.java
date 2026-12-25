package defpackage;
public abstract class y4e {
    public static final a36 a = new a36("NO_THREAD_ELEMENTS", (byte) 2);
    public static final or2 b = new or2((byte) 6);
    public static final or2 c = new or2((byte) 7);
    public static final or2 d = new or2((byte) 8);

    public static final void a(i23 i23Var, Object obj) {
        if (obj != a) {
            if (obj instanceof oac) {
                e23[] e23VarArr = ((oac) obj).b;
                int length = e23VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                e23 e23Var = e23VarArr[length];
                throw null;
            }
            i23Var.fold(null, c).getClass();
            qac.n();
        }
    }

    public static final Object b(i23 i23Var) {
        Object fold = i23Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(i23 i23Var, Object obj) {
        if (obj == null) {
            obj = b(i23Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return i23Var.fold(new oac(((Number) obj).intValue(), i23Var), d);
        }
        qac.n();
        return null;
    }
}

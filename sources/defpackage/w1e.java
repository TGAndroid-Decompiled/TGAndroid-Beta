package defpackage;
public abstract class w1e {
    public static final a36 a = new a36("COMPLETING_ALREADY", (byte) 2);
    public static final a36 b = new a36("COMPLETING_WAITING_CHILDREN", (byte) 2);
    public static final a36 c = new a36("COMPLETING_RETRY", (byte) 2);
    public static final a36 d = new a36("TOO_LATE_TO_CANCEL", (byte) 2);
    public static final a36 e = new a36("SEALED", (byte) 2);
    public static final p94 f = new p94(false);
    public static final p94 g = new p94(true);

    public static final Object a(Object obj) {
        s16 s16Var;
        if (obj instanceof s16) {
            s16Var = (s16) obj;
        } else {
            s16Var = null;
        }
        if (s16Var != null) {
            return s16Var.a;
        }
        return obj;
    }
}

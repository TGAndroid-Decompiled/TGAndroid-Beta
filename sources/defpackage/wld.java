package defpackage;
public abstract class wld {
    public static final iu5 a = new iu5("COMPLETING_ALREADY");
    public static final iu5 b = new iu5("COMPLETING_WAITING_CHILDREN");
    public static final iu5 c = new iu5("COMPLETING_RETRY");
    public static final iu5 d = new iu5("TOO_LATE_TO_CANCEL");
    public static final iu5 e = new iu5("SEALED");
    public static final t44 f = new t44(false);
    public static final t44 g = new t44(true);

    public static final Object a(Object obj) {
        ct5 ct5Var;
        if (obj instanceof ct5) {
            ct5Var = (ct5) obj;
        } else {
            ct5Var = null;
        }
        if (ct5Var != null) {
            return ct5Var.a;
        }
        return obj;
    }
}

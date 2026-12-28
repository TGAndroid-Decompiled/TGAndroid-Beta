package defpackage;
public abstract class ycg {
    public static final lv2 a = new lv2("COMPLETING_ALREADY", (byte) 3);
    public static final lv2 b = new lv2("COMPLETING_WAITING_CHILDREN", (byte) 3);
    public static final lv2 c = new lv2("COMPLETING_RETRY", (byte) 3);
    public static final lv2 d = new lv2("TOO_LATE_TO_CANCEL", (byte) 3);
    public static final lv2 e = new lv2("SEALED", (byte) 3);
    public static final v54 f = new v54(false);
    public static final v54 g = new v54(true);

    public static final Object a(Object obj) {
        yv5 yv5Var;
        if (obj instanceof yv5) {
            yv5Var = (yv5) obj;
        } else {
            yv5Var = null;
        }
        if (yv5Var != null) {
            return yv5Var.a;
        }
        return obj;
    }
}

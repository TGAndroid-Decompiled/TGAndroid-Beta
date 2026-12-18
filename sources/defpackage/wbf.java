package defpackage;
public abstract class wbf {
    public static v03 a(v03 v03Var) {
        w03 w03Var;
        v03 intercepted;
        v03Var.getClass();
        if (v03Var instanceof w03) {
            w03Var = (w03) v03Var;
        } else {
            w03Var = null;
        }
        if (w03Var != null && (intercepted = w03Var.intercepted()) != null) {
            return intercepted;
        }
        return v03Var;
    }
}

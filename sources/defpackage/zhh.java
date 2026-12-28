package defpackage;
public abstract class zhh {
    public static Exception a(h1 h1Var, String str, Exception exc) {
        if (exc instanceof n33) {
            return new n33(h1Var, str);
        }
        if (exc instanceof w05) {
            return new w05(h1Var, str);
        }
        throw new Exception();
    }
}

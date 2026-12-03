package defpackage;
public abstract class xpe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof q33) {
            return new q33(i1Var, str);
        }
        if (exc instanceof oy4) {
            return new oy4(i1Var, str);
        }
        throw new Exception();
    }
}

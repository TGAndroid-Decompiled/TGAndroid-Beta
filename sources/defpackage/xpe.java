package defpackage;
public abstract class xpe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof p33) {
            return new p33(i1Var, str);
        }
        if (exc instanceof my4) {
            return new my4(i1Var, str);
        }
        throw new Exception();
    }
}

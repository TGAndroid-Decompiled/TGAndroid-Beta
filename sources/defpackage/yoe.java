package defpackage;
public abstract class yoe {
    public static Exception a(i1 i1Var, String str, Exception exc) {
        if (exc instanceof w23) {
            return new w23(i1Var, str);
        }
        if (exc instanceof tx4) {
            return new tx4(i1Var, str);
        }
        throw new Exception();
    }
}

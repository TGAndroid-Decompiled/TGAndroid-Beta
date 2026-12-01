package defpackage;
public abstract class w7f {
    public static final Object a(dz9 dz9Var, dz9 dz9Var2, gu4 gu4Var) {
        Object br2Var;
        Object C;
        try {
            wcc.a(2, gu4Var);
            br2Var = gu4Var.invoke(dz9Var2, dz9Var);
        } catch (Throwable th) {
            br2Var = new br2(th, false);
        }
        zy2 zy2Var = zy2.a;
        if (br2Var != zy2Var && (C = dz9Var.C(br2Var)) != wkd.b) {
            if (!(C instanceof br2)) {
                return wkd.a(C);
            }
            throw ((br2) C).a;
        }
        return zy2Var;
    }
}

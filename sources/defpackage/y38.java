package defpackage;
public final class y38 implements dy2 {
    public final do1 a;

    public y38(do1 do1Var) {
        this.a = do1Var;
    }

    @Override
    public final qy2 getContext() {
        return c44.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof bj9;
        do1 do1Var = this.a;
        if (z) {
            do1Var.a(null, ((bj9) obj).a);
        } else {
            do1Var.a(obj, null);
        }
    }
}

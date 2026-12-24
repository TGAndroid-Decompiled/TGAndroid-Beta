package defpackage;
public final class w98 implements nz2 {
    public final vo1 a;

    public w98(vo1 vo1Var) {
        this.a = vo1Var;
    }

    @Override
    public final a03 getContext() {
        return t54.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ap9;
        vo1 vo1Var = this.a;
        if (z) {
            vo1Var.a(null, ((ap9) obj).a);
        } else {
            vo1Var.a(obj, null);
        }
    }
}

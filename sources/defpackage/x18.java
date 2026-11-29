package defpackage;
public final class x18 implements fy2 {
    public final po1 a;

    public x18(po1 po1Var) {
        this.a = po1Var;
    }

    @Override
    public final sy2 getContext() {
        return z34.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ah9;
        po1 po1Var = this.a;
        if (z) {
            po1Var.a(null, ((ah9) obj).a);
        } else {
            po1Var.a(obj, null);
        }
    }
}

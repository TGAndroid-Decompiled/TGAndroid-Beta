package defpackage;
public final class z68 implements dz2 {
    public final ap1 a;

    public z68(ap1 ap1Var) {
        this.a = ap1Var;
    }

    @Override
    public final qz2 getContext() {
        return e54.a;
    }

    @Override
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ul9;
        ap1 ap1Var = this.a;
        if (z) {
            ap1Var.a(null, ((ul9) obj).a);
        } else {
            ap1Var.a(obj, null);
        }
    }
}

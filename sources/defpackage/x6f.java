package defpackage;
public final class x6f {
    public fyb a;
    public ox9 b;
    public final b7f c;

    public x6f(b7f b7fVar) {
        this.c = b7fVar;
    }

    public final long a() {
        ox9 ox9Var = this.b;
        if (ox9Var != null) {
            return ox9Var.a;
        }
        fyb fybVar = this.a;
        if (fybVar == null) {
            return 0L;
        }
        int i = b7f.u0;
        if (this.c.c) {
            return nth.n(fybVar.from_id);
        }
        return fybVar.id;
    }
}

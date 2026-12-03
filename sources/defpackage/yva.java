package defpackage;
public final class yva implements wy2, tz2 {
    public final wy2 a;
    public final jz2 b;

    public yva(wy2 wy2Var, jz2 jz2Var) {
        this.a = wy2Var;
        this.b = jz2Var;
    }

    @Override
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.a;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override
    public final jz2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

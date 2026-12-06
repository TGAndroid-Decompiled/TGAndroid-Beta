package defpackage;
public final class vxa implements bz2, yz2 {
    public final bz2 a;
    public final oz2 b;

    public vxa(bz2 bz2Var, oz2 oz2Var) {
        this.a = bz2Var;
        this.b = oz2Var;
    }

    @Override
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.a;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    @Override
    public final oz2 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

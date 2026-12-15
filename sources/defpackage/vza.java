package defpackage;
public final class vza implements qz2, n03 {
    public final qz2 a;
    public final d03 b;

    public vza(qz2 qz2Var, d03 d03Var) {
        this.a = qz2Var;
        this.b = d03Var;
    }

    @Override
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.a;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    @Override
    public final d03 getContext() {
        return this.b;
    }

    @Override
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

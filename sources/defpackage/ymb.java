package defpackage;

import java.util.List;
public abstract class ymb extends bc3 implements rmb {
    public rmb a;
    public long b;

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final int g(long j) {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.g(j - this.b);
    }

    @Override
    public final long i(int i) {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.i(i) + this.b;
    }

    @Override
    public final List n(long j) {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.n(j - this.b);
    }

    @Override
    public final int s() {
        rmb rmbVar = this.a;
        rmbVar.getClass();
        return rmbVar.s();
    }
}

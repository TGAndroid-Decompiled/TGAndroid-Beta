package defpackage;

import java.util.List;
public abstract class vwb extends zd3 implements owb {
    public owb a;
    public long b;

    @Override
    public final int a(long j) {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.a(j - this.b);
    }

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final long d(int i) {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.d(i) + this.b;
    }

    @Override
    public final List h(long j) {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.h(j - this.b);
    }

    @Override
    public final int l() {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.l();
    }
}

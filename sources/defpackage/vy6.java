package defpackage;

import j$.util.Objects;
public final class vy6 extends tx4 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public vy6(lbc lbcVar, Object obj, Object obj2) {
        super(lbcVar);
        this.f = obj;
        this.g = obj2;
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override
    public final ibc f(int i, ibc ibcVar, boolean z) {
        this.e.f(i, ibcVar, z);
        if (Objects.equals(ibcVar.b, this.g) && z) {
            ibcVar.b = h;
        }
        return ibcVar;
    }

    @Override
    public final Object l(int i) {
        Object l = this.e.l(i);
        if (Objects.equals(l, this.g)) {
            return h;
        }
        return l;
    }

    @Override
    public final kbc m(int i, kbc kbcVar, long j) {
        this.e.m(i, kbcVar, j);
        if (Objects.equals(kbcVar.a, this.f)) {
            kbcVar.a = kbc.p;
        }
        return kbcVar;
    }
}

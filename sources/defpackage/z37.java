package defpackage;
public final class z37 extends nzb {
    public final nzb e;
    public final hs5 f;
    public final hs5 g;

    public z37(nzb nzbVar, hs5 hs5Var, hs5 hs5Var2) {
        this.e = nzbVar;
        this.f = hs5Var;
        this.g = hs5Var2;
    }

    @Override
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        nzb nzbVar = this.e;
        if (z && (obj2 = ((xf9) this.g).n.get(obj)) != null) {
            return nzbVar.b(obj2);
        }
        return nzbVar.b(obj);
    }

    @Override
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override
    public final kzb f(int i, kzb kzbVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, kzbVar, z);
        if (z) {
            Object obj = kzbVar.a;
            hs5 hs5Var = this.g;
            if (obj != null && (str2 = (String) hs5Var.get(obj)) != null) {
                kzbVar.a = str2;
            }
            Object obj2 = kzbVar.b;
            if (obj2 != null && (str = (String) hs5Var.get(obj2)) != null) {
                kzbVar.b = str;
            }
        }
        return kzbVar;
    }

    @Override
    public final int h() {
        return this.e.h();
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        if (str == null) {
            return l;
        }
        return str;
    }

    @Override
    public final mzb m(int i, mzb mzbVar, long j) {
        String str;
        this.e.m(i, mzbVar, j);
        Object obj = mzbVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            mzbVar.a = str;
        }
        return mzbVar;
    }

    @Override
    public final int o() {
        return this.e.o();
    }
}

package defpackage;
public final class xf9 extends hs5 {
    public static final xf9 r = new xf9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient xf9 n;

    public xf9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = dt5.o(i);
        } else {
            i2 = 0;
        }
        Object h = dg9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = dg9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new xf9(h2, objArr, i, this);
                return;
            }
            throw ((us5) ((Object[]) h2)[2]).a();
        }
        throw ((us5) ((Object[]) h)[2]).a();
    }

    @Override
    public final ag9 c() {
        boolean z = this.f;
        return new ag9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final bg9 d() {
        boolean z = this.f;
        return new bg9(this, new cg9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = dg9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public xf9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public xf9(Object obj, Object[] objArr, int i, xf9 xf9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = xf9Var;
    }
}

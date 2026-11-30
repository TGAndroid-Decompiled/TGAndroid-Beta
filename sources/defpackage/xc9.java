package defpackage;
public final class xc9 extends iq5 {
    public static final xc9 r = new xc9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient xc9 n;

    public xc9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = er5.o(i);
        } else {
            i2 = 0;
        }
        Object h = dd9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = dd9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new xc9(h2, objArr, i, this);
                return;
            }
            throw ((vq5) ((Object[]) h2)[2]).a();
        }
        throw ((vq5) ((Object[]) h)[2]).a();
    }

    @Override
    public final ad9 c() {
        boolean z = this.f;
        return new ad9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final bd9 d() {
        boolean z = this.f;
        return new bd9(this, new cd9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = dd9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public xc9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public xc9(Object obj, Object[] objArr, int i, xc9 xc9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = xc9Var;
    }
}

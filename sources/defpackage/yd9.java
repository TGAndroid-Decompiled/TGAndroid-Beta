package defpackage;
public final class yd9 extends er5 {
    public static final yd9 r = new yd9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient yd9 n;

    public yd9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = as5.o(i);
        } else {
            i2 = 0;
        }
        Object h = ee9.h(objArr, i, i2, 0);
        if (!(h instanceof Object[])) {
            this.d = h;
            Object h2 = ee9.h(objArr, i, i2, 1);
            if (!(h2 instanceof Object[])) {
                this.n = new yd9(h2, objArr, i, this);
                return;
            }
            throw ((rr5) ((Object[]) h2)[2]).a();
        }
        throw ((rr5) ((Object[]) h)[2]).a();
    }

    @Override
    public final be9 c() {
        boolean z = this.f;
        return new be9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final ce9 d() {
        boolean z = this.f;
        return new ce9(this, new de9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object i = ee9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public yd9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public yd9(Object obj, Object[] objArr, int i, yd9 yd9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = yd9Var;
    }
}

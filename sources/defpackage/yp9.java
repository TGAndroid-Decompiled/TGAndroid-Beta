package defpackage;
public final class yp9 extends o06 {
    public static final yp9 r = new yp9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient yp9 n;

    public yp9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = j16.o(i);
        } else {
            i2 = 0;
        }
        Object k = eq9.k(objArr, i, i2, 0);
        if (!(k instanceof Object[])) {
            this.d = k;
            Object k2 = eq9.k(objArr, i, i2, 1);
            if (!(k2 instanceof Object[])) {
                this.n = new yp9(k2, objArr, i, this);
                return;
            }
            throw ((a16) ((Object[]) k2)[2]).a();
        }
        throw ((a16) ((Object[]) k)[2]).a();
    }

    @Override
    public final j16 c() {
        boolean z = this.f;
        return new bq9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final j16 d() {
        boolean z = this.f;
        return new cq9(this, new dq9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object l = eq9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public yp9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public yp9(Object obj, Object[] objArr, int i, yp9 yp9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = yp9Var;
    }
}

package defpackage;
public final class yq9 extends s06 {
    public static final yq9 r = new yq9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient yq9 n;

    public yq9(int i, Object[] objArr) {
        int i2;
        this.e = objArr;
        this.h = i;
        this.f = false;
        if (i >= 2) {
            i2 = n16.o(i);
        } else {
            i2 = 0;
        }
        Object k = er9.k(objArr, i, i2, 0);
        if (!(k instanceof Object[])) {
            this.d = k;
            Object k2 = er9.k(objArr, i, i2, 1);
            if (!(k2 instanceof Object[])) {
                this.n = new yq9(k2, objArr, i, this);
                return;
            }
            throw ((e16) ((Object[]) k2)[2]).a();
        }
        throw ((e16) ((Object[]) k)[2]).a();
    }

    @Override
    public final n16 c() {
        boolean z = this.f;
        return new br9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override
    public final n16 d() {
        boolean z = this.f;
        return new cr9(this, new dr9(z ? 1 : 0, this.h, this.e));
    }

    @Override
    public final Object get(Object obj) {
        Object l = er9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override
    public final int size() {
        return this.h;
    }

    public yq9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public yq9(Object obj, Object[] objArr, int i, yq9 yq9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = yq9Var;
    }
}

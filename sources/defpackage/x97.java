package defpackage;
public final class x97 implements gy9 {
    public final mx4 a;
    public final sgf b;
    public final n94 c;

    public x97(sgf sgfVar, n94 n94Var, mx4 mx4Var) {
        this.b = sgfVar;
        n94Var.getClass();
        this.c = n94Var;
        this.a = mx4Var;
    }

    @Override
    public final mx4 a() {
        mx4 mx4Var = this.a;
        if (qp8.B(mx4Var)) {
            return mx4Var.i();
        }
        return ((kx4) mx4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        jy9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        rgf rgfVar = ((mx4) obj).unknownFields;
        if (rgfVar.e) {
            rgfVar.e = false;
        }
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override
    public final void d(Object obj, tm6 tm6Var) {
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(Object obj) {
        this.c.getClass();
        os2.u(obj);
        throw null;
    }

    @Override
    public final boolean f(mx4 mx4Var, mx4 mx4Var2) {
        this.b.getClass();
        if (!mx4Var.unknownFields.equals(mx4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(mx4 mx4Var) {
        this.b.getClass();
        return mx4Var.unknownFields.hashCode();
    }

    @Override
    public final int h(mx4 mx4Var) {
        this.b.getClass();
        rgf rgfVar = mx4Var.unknownFields;
        int i = rgfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rgfVar.a; i3++) {
            int h = fl2.h(rgfVar.b[i3] >>> 3) + fl2.g(2);
            int g = fl2.g(3);
            int size = ((v61) rgfVar.c[i3]).size();
            i2 += fl2.h(size) + size + g + h + (fl2.g(1) << 1);
        }
        rgfVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, vg0 vg0Var, m94 m94Var) {
        this.b.getClass();
        sgf.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}

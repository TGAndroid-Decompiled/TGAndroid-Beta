package defpackage;
public final class wc7 implements j2a {
    public final b05 a;
    public final w4f b;
    public final nb4 c;

    public wc7(w4f w4fVar, nb4 nb4Var, b05 b05Var) {
        this.b = w4fVar;
        nb4Var.getClass();
        this.c = nb4Var;
        this.a = b05Var;
    }

    @Override
    public final b05 a() {
        b05 b05Var = this.a;
        if (vs8.B(b05Var)) {
            return b05Var.i();
        }
        return ((zz4) b05Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        m2a.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        v4f v4fVar = ((b05) obj).unknownFields;
        if (v4fVar.e) {
            v4fVar.e = false;
        }
        this.c.getClass();
        du2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        du2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(b05 b05Var, b05 b05Var2) {
        this.b.getClass();
        if (!b05Var.unknownFields.equals(b05Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(b05 b05Var) {
        this.b.getClass();
        return b05Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, u6g u6gVar) {
        this.c.getClass();
        du2.u(obj);
        throw null;
    }

    @Override
    public final int h(b05 b05Var) {
        this.b.getClass();
        v4f v4fVar = b05Var.unknownFields;
        int i = v4fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < v4fVar.a; i3++) {
            int h = rm2.h(v4fVar.b[i3] >>> 3) + rm2.g(2);
            int g = rm2.g(3);
            int size = ((g71) v4fVar.c[i3]).size();
            i2 += rm2.h(size) + size + g + h + (rm2.g(1) << 1);
        }
        v4fVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, bh0 bh0Var, mb4 mb4Var) {
        this.b.getClass();
        w4f.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}

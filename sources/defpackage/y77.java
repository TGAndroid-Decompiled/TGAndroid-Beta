package defpackage;
public final class y77 implements ow9 {
    public final gv4 a;
    public final kcc b;
    public final f84 c;

    public y77(kcc kccVar, f84 f84Var, gv4 gv4Var) {
        this.b = kccVar;
        f84Var.getClass();
        this.c = f84Var;
        this.a = gv4Var;
    }

    @Override
    public final gv4 a() {
        gv4 gv4Var = this.a;
        if (km8.A(gv4Var)) {
            return gv4Var.i();
        }
        return ((ev4) gv4Var.c(5)).b();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        rw9.k(this.b, obj, obj2);
    }

    @Override
    public final void c(Object obj) {
        this.b.getClass();
        jcc jccVar = ((gv4) obj).unknownFields;
        if (jccVar.e) {
            jccVar.e = false;
        }
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }

    @Override
    public final boolean d(Object obj) {
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }

    @Override
    public final boolean e(gv4 gv4Var, gv4 gv4Var2) {
        this.b.getClass();
        if (!gv4Var.unknownFields.equals(gv4Var2.unknownFields)) {
            return false;
        }
        return true;
    }

    @Override
    public final int f(gv4 gv4Var) {
        this.b.getClass();
        return gv4Var.unknownFields.hashCode();
    }

    @Override
    public final void g(Object obj, wbd wbdVar) {
        this.c.getClass();
        ks2.u(obj);
        throw null;
    }

    @Override
    public final int h(gv4 gv4Var) {
        this.b.getClass();
        jcc jccVar = gv4Var.unknownFields;
        int i = jccVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < jccVar.a; i3++) {
            int h = gl2.h(jccVar.b[i3] >>> 3) + gl2.g(2);
            int g = gl2.g(3);
            int size = ((o51) jccVar.c[i3]).size();
            i2 += gl2.h(size) + size + g + h + (gl2.g(1) << 1);
        }
        jccVar.d = i2;
        return i2;
    }

    @Override
    public final void i(Object obj, cf0 cf0Var, e84 e84Var) {
        this.b.getClass();
        kcc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}

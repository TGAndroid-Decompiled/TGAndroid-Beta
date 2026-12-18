package defpackage;
public final class vub implements zj3 {
    @Override
    public final void a(z2c z2cVar, z2c z2cVar2, int i) {
        bv6 bv6Var = new bv6();
        for (bv6 bv6Var2 = (bv6) z2cVar.f; bv6Var2 != null && bv6Var2 != z2cVar2; bv6Var2 = (bv6) bv6Var2.f) {
            bv6Var.b(bv6Var2);
        }
        bv6Var.g();
        bv6 bv6Var3 = (bv6) z2cVar.f;
        bv6Var.f = bv6Var3;
        if (bv6Var3 != null) {
            bv6Var3.e = bv6Var;
        }
        bv6Var.e = z2cVar;
        z2cVar.f = bv6Var;
        bv6 bv6Var4 = (bv6) z2cVar.b;
        bv6Var.b = bv6Var4;
        if (((bv6) bv6Var.f) == null) {
            bv6Var4.d = bv6Var;
        }
    }

    @Override
    public final char b() {
        return '~';
    }

    @Override
    public final int c() {
        return 2;
    }

    @Override
    public final int d(yj3 yj3Var, yj3 yj3Var2) {
        if (yj3Var.g >= 2 && yj3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}

package defpackage;
public final class ymb implements kh3 {
    @Override
    public final void a(uub uubVar, uub uubVar2, int i) {
        rp6 rp6Var = new rp6();
        for (rp6 rp6Var2 = (rp6) uubVar.f; rp6Var2 != null && rp6Var2 != uubVar2; rp6Var2 = (rp6) rp6Var2.f) {
            rp6Var.b(rp6Var2);
        }
        rp6Var.g();
        rp6 rp6Var3 = (rp6) uubVar.f;
        rp6Var.f = rp6Var3;
        if (rp6Var3 != null) {
            rp6Var3.e = rp6Var;
        }
        rp6Var.e = uubVar;
        uubVar.f = rp6Var;
        rp6 rp6Var4 = (rp6) uubVar.b;
        rp6Var.b = rp6Var4;
        if (((rp6) rp6Var.f) == null) {
            rp6Var4.d = rp6Var;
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
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        if (jh3Var.g >= 2 && jh3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}

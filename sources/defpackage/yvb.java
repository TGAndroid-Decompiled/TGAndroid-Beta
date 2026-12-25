package defpackage;
public final class yvb implements cl3 {
    @Override
    public final void a(u3c u3cVar, u3c u3cVar2, int i) {
        iw6 iw6Var = new iw6();
        for (iw6 iw6Var2 = (iw6) u3cVar.f; iw6Var2 != null && iw6Var2 != u3cVar2; iw6Var2 = (iw6) iw6Var2.f) {
            iw6Var.b(iw6Var2);
        }
        iw6Var.g();
        iw6 iw6Var3 = (iw6) u3cVar.f;
        iw6Var.f = iw6Var3;
        if (iw6Var3 != null) {
            iw6Var3.e = iw6Var;
        }
        iw6Var.e = u3cVar;
        u3cVar.f = iw6Var;
        iw6 iw6Var4 = (iw6) u3cVar.b;
        iw6Var.b = iw6Var4;
        if (((iw6) iw6Var.f) == null) {
            iw6Var4.d = iw6Var;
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
    public final int d(bl3 bl3Var, bl3 bl3Var2) {
        if (bl3Var.g >= 2 && bl3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}

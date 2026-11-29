package defpackage;
public final class xfb implements yf3 {
    @Override
    public final void a(rnb rnbVar, rnb rnbVar2, int i) {
        yk6 yk6Var = new yk6();
        for (yk6 yk6Var2 = (yk6) rnbVar.f; yk6Var2 != null && yk6Var2 != rnbVar2; yk6Var2 = (yk6) yk6Var2.f) {
            yk6Var.b(yk6Var2);
        }
        yk6Var.g();
        yk6 yk6Var3 = (yk6) rnbVar.f;
        yk6Var.f = yk6Var3;
        if (yk6Var3 != null) {
            yk6Var3.e = yk6Var;
        }
        yk6Var.e = rnbVar;
        rnbVar.f = yk6Var;
        yk6 yk6Var4 = (yk6) rnbVar.b;
        yk6Var.b = yk6Var4;
        if (((yk6) yk6Var.f) == null) {
            yk6Var4.d = yk6Var;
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
    public final int d(xf3 xf3Var, xf3 xf3Var2) {
        if (xf3Var.g >= 2 && xf3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}

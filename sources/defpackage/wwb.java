package defpackage;
public final class wwb implements el3 {
    @Override
    public final void a(a5c a5cVar, a5c a5cVar2, int i) {
        lw6 lw6Var = new lw6();
        for (lw6 lw6Var2 = (lw6) a5cVar.f; lw6Var2 != null && lw6Var2 != a5cVar2; lw6Var2 = (lw6) lw6Var2.f) {
            lw6Var.b(lw6Var2);
        }
        lw6Var.g();
        lw6 lw6Var3 = (lw6) a5cVar.f;
        lw6Var.f = lw6Var3;
        if (lw6Var3 != null) {
            lw6Var3.e = lw6Var;
        }
        lw6Var.e = a5cVar;
        a5cVar.f = lw6Var;
        lw6 lw6Var4 = (lw6) a5cVar.b;
        lw6Var.b = lw6Var4;
        if (((lw6) lw6Var.f) == null) {
            lw6Var4.d = lw6Var;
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
    public final int d(dl3 dl3Var, dl3 dl3Var2) {
        if (dl3Var.g >= 2 && dl3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}

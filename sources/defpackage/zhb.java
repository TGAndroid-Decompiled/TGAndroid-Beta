package defpackage;
public final class zhb implements vf3 {
    @Override
    public final void a(tpb tpbVar, tpb tpbVar2, int i) {
        fm6 fm6Var = new fm6();
        for (fm6 fm6Var2 = (fm6) tpbVar.f; fm6Var2 != null && fm6Var2 != tpbVar2; fm6Var2 = (fm6) fm6Var2.f) {
            fm6Var.b(fm6Var2);
        }
        fm6Var.g();
        fm6 fm6Var3 = (fm6) tpbVar.f;
        fm6Var.f = fm6Var3;
        if (fm6Var3 != null) {
            fm6Var3.e = fm6Var;
        }
        fm6Var.e = tpbVar;
        tpbVar.f = fm6Var;
        fm6 fm6Var4 = (fm6) tpbVar.b;
        fm6Var.b = fm6Var4;
        if (((fm6) fm6Var.f) == null) {
            fm6Var4.d = fm6Var;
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
    public final int d(uf3 uf3Var, uf3 uf3Var2) {
        if (uf3Var.g >= 2 && uf3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}

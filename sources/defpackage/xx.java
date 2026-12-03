package defpackage;
public final class xx implements og3 {
    public final char a;

    public xx(byte b) {
        this('*');
        switch (b) {
            case 1:
                this('_');
                return;
            default:
                return;
        }
    }

    @Override
    public final void a(nqb nqbVar, nqb nqbVar2, int i) {
        s44 s44Var;
        String.valueOf(this.a);
        if (i == 1) {
            s44Var = new s44((byte) 0);
        } else {
            s44Var = new s44((byte) 3);
        }
        for (xm6 xm6Var = (xm6) nqbVar.f; xm6Var != null && xm6Var != nqbVar2; xm6Var = (xm6) xm6Var.f) {
            s44Var.b(xm6Var);
        }
        s44Var.g();
        xm6 xm6Var2 = (xm6) nqbVar.f;
        s44Var.f = xm6Var2;
        if (xm6Var2 != null) {
            xm6Var2.e = s44Var;
        }
        s44Var.e = nqbVar;
        nqbVar.f = s44Var;
        xm6 xm6Var3 = (xm6) nqbVar.b;
        s44Var.b = xm6Var3;
        if (((xm6) s44Var.f) == null) {
            xm6Var3.d = s44Var;
        }
    }

    @Override
    public final char b() {
        return this.a;
    }

    @Override
    public final int c() {
        return 1;
    }

    @Override
    public final int d(ng3 ng3Var, ng3 ng3Var2) {
        if (ng3Var.d || ng3Var2.c) {
            int i = ng3Var2.h;
            if (i % 3 != 0 && (ng3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (ng3Var.g >= 2 && ng3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public xx(char c) {
        this.a = c;
    }
}

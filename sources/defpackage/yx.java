package defpackage;
public final class yx implements pg3 {
    public final char a;

    public yx(byte b) {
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
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        t44 t44Var;
        String.valueOf(this.a);
        if (i == 1) {
            t44Var = new t44((byte) 0);
        } else {
            t44Var = new t44((byte) 3);
        }
        for (zm6 zm6Var = (zm6) oqbVar.f; zm6Var != null && zm6Var != oqbVar2; zm6Var = (zm6) zm6Var.f) {
            t44Var.b(zm6Var);
        }
        t44Var.g();
        zm6 zm6Var2 = (zm6) oqbVar.f;
        t44Var.f = zm6Var2;
        if (zm6Var2 != null) {
            zm6Var2.e = t44Var;
        }
        t44Var.e = oqbVar;
        oqbVar.f = t44Var;
        zm6 zm6Var3 = (zm6) oqbVar.b;
        t44Var.b = zm6Var3;
        if (((zm6) t44Var.f) == null) {
            zm6Var3.d = t44Var;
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
    public final int d(og3 og3Var, og3 og3Var2) {
        if (og3Var.d || og3Var2.c) {
            int i = og3Var2.h;
            if (i % 3 != 0 && (og3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (og3Var.g >= 2 && og3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public yx(char c) {
        this.a = c;
    }
}

package defpackage;
public final class yx implements og3 {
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
    public final void a(bsb bsbVar, bsb bsbVar2, int i) {
        t44 t44Var;
        String.valueOf(this.a);
        if (i == 1) {
            t44Var = new t44((byte) 0);
        } else {
            t44Var = new t44((byte) 3);
        }
        for (jn6 jn6Var = (jn6) bsbVar.f; jn6Var != null && jn6Var != bsbVar2; jn6Var = (jn6) jn6Var.f) {
            t44Var.b(jn6Var);
        }
        t44Var.g();
        jn6 jn6Var2 = (jn6) bsbVar.f;
        t44Var.f = jn6Var2;
        if (jn6Var2 != null) {
            jn6Var2.e = t44Var;
        }
        t44Var.e = bsbVar;
        bsbVar.f = t44Var;
        jn6 jn6Var3 = (jn6) bsbVar.b;
        t44Var.b = jn6Var3;
        if (((jn6) t44Var.f) == null) {
            jn6Var3.d = t44Var;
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

    public yx(char c) {
        this.a = c;
    }
}

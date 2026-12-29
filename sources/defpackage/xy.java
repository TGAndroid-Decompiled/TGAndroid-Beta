package defpackage;
public final class xy implements bi3 {
    public final char a;

    public xy(byte b) {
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
    public final void a(nie nieVar, nie nieVar2, int i) {
        v54 v54Var;
        String.valueOf(this.a);
        if (i == 1) {
            v54Var = new v54((byte) 0);
        } else {
            v54Var = new v54((byte) 3);
        }
        for (rq6 rq6Var = (rq6) nieVar.f; rq6Var != null && rq6Var != nieVar2; rq6Var = (rq6) rq6Var.f) {
            v54Var.b(rq6Var);
        }
        v54Var.g();
        rq6 rq6Var2 = (rq6) nieVar.f;
        v54Var.f = rq6Var2;
        if (rq6Var2 != null) {
            rq6Var2.e = v54Var;
        }
        v54Var.e = nieVar;
        nieVar.f = v54Var;
        rq6 rq6Var3 = (rq6) nieVar.b;
        v54Var.b = rq6Var3;
        if (((rq6) v54Var.f) == null) {
            rq6Var3.d = v54Var;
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
    public final int d(ai3 ai3Var, ai3 ai3Var2) {
        if (ai3Var.d || ai3Var2.c) {
            int i = ai3Var2.h;
            if (i % 3 != 0 && (ai3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (ai3Var.g >= 2 && ai3Var2.g >= 2) {
            return 2;
        }
        return 1;
    }

    @Override
    public final char e() {
        return this.a;
    }

    public xy(char c) {
        this.a = c;
    }
}

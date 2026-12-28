package defpackage;
public final class xy implements ai3 {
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
    public final void a(rfe rfeVar, rfe rfeVar2, int i) {
        u54 u54Var;
        String.valueOf(this.a);
        if (i == 1) {
            u54Var = new u54((byte) 0);
        } else {
            u54Var = new u54((byte) 3);
        }
        for (wp6 wp6Var = (wp6) rfeVar.f; wp6Var != null && wp6Var != rfeVar2; wp6Var = (wp6) wp6Var.f) {
            u54Var.b(wp6Var);
        }
        u54Var.g();
        wp6 wp6Var2 = (wp6) rfeVar.f;
        u54Var.f = wp6Var2;
        if (wp6Var2 != null) {
            wp6Var2.e = u54Var;
        }
        u54Var.e = rfeVar;
        rfeVar.f = u54Var;
        wp6 wp6Var3 = (wp6) rfeVar.b;
        u54Var.b = wp6Var3;
        if (((wp6) u54Var.f) == null) {
            wp6Var3.d = u54Var;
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
    public final int d(zh3 zh3Var, zh3 zh3Var2) {
        if (zh3Var.d || zh3Var2.c) {
            int i = zh3Var2.h;
            if (i % 3 != 0 && (zh3Var.h + i) % 3 == 0) {
                return 0;
            }
        }
        if (zh3Var.g >= 2 && zh3Var2.g >= 2) {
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

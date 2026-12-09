package defpackage;

import android.util.Pair;
import java.io.IOException;
public final class x57 implements r57, yt3 {
    public final z57 a;
    public final a67 b;

    public x57(a67 a67Var, z57 z57Var) {
        this.b = a67Var;
        this.a = z57Var;
    }

    @Override
    public final void I(int i, n57 n57Var) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new w57(this, b, (byte) 0));
        }
    }

    @Override
    public final void N(int i, n57 n57Var, pl2 pl2Var) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new fn6(this, b, pl2Var, (byte) 12));
        }
    }

    @Override
    public final void O(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var, int i2) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new md7(this, b, eg6Var, cz6Var, i2, (byte) 22));
        }
    }

    @Override
    public final void a(int i, n57 n57Var, Exception exc) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new fn6(this, b, exc, (byte) 13));
        }
    }

    public final Pair b(int i, n57 n57Var) {
        n57 n57Var2;
        z57 z57Var = this.a;
        n57 n57Var3 = null;
        if (n57Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 < z57Var.c.size()) {
                    if (((n57) z57Var.c.get(i2)).d == n57Var.d) {
                        Object obj = n57Var.a;
                        Object obj2 = z57Var.b;
                        int i3 = so8.n;
                        n57Var2 = n57Var.a(Pair.create(obj2, obj));
                        break;
                    }
                    i2++;
                } else {
                    n57Var2 = null;
                    break;
                }
            }
            if (n57Var2 == null) {
                return null;
            }
            n57Var3 = n57Var2;
        }
        return Pair.create(Integer.valueOf(i + z57Var.d), n57Var3);
    }

    @Override
    public final void j(int i, n57 n57Var, cz6 cz6Var) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new u57(this, b, cz6Var, (byte) 1));
        }
    }

    @Override
    public final void k(int i, n57 n57Var, cz6 cz6Var) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new u57(this, b, cz6Var, (byte) 0));
        }
    }

    @Override
    public final void n(int i, n57 n57Var, int i2) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new cf4(this, b, i2, (byte) 9));
        }
    }

    @Override
    public final void s(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new v57(this, b, eg6Var, cz6Var, (byte) 0));
        }
    }

    @Override
    public final void u(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new v57(this, b, eg6Var, cz6Var, (byte) 1));
        }
    }

    @Override
    public final void w(int i, n57 n57Var, eg6 eg6Var, cz6 cz6Var, IOException iOException, boolean z) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new xea(this, b, eg6Var, cz6Var, iOException, z, (byte) 10));
        }
    }

    @Override
    public final void y(int i, n57 n57Var) {
        Pair b = b(i, n57Var);
        if (b != null) {
            this.b.j.e(new w57(this, b, (byte) 1));
        }
    }
}

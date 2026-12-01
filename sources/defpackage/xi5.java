package defpackage;

import android.util.Pair;
import java.util.List;
public final class xi5 implements l94 {
    public final byte a;
    public final kra b;
    public n94 c;
    public l94 d;
    public Pair e;
    public final l94 f;

    public xi5(int i, byte b) {
        rz5 rz5Var;
        wi5 wi5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new kra(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    rz5Var = new rz5();
                } else {
                    rz5Var = null;
                }
                this.f = rz5Var;
                return;
            default:
                this.b = new kra(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    wi5Var = null;
                } else {
                    wi5Var = new wi5();
                }
                this.f = wi5Var;
                return;
        }
    }

    @Override
    public final l94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(m94 m94Var, h21 h21Var) {
        byte b = this.a;
        l94 l94Var = this.b;
        boolean z = true;
        l94 l94Var2 = this.f;
        switch (b) {
            case 0:
                l94 l94Var3 = this.d;
                if (l94Var3 == null) {
                    l94 l94Var4 = (wi5) l94Var2;
                    if (l94Var3 != null) {
                        z = false;
                    }
                    x1f.p(z);
                    l94Var4.getClass();
                    if (l94Var4.c(m94Var)) {
                        l94Var = l94Var4;
                    }
                    this.d = l94Var;
                    ((ic3) m94Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        l94Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    l94 l94Var5 = this.d;
                    n94 n94Var = this.c;
                    n94Var.getClass();
                    l94Var5.f(n94Var);
                }
                return this.d.b(m94Var, h21Var);
            default:
                l94 l94Var6 = this.d;
                if (l94Var6 == null) {
                    l94 l94Var7 = (rz5) l94Var2;
                    if (l94Var6 != null) {
                        z = false;
                    }
                    x1f.p(z);
                    l94Var7.getClass();
                    if (l94Var7.c(m94Var)) {
                        l94Var = l94Var7;
                    }
                    this.d = l94Var;
                    ((ic3) m94Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        l94Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    l94 l94Var8 = this.d;
                    n94 n94Var2 = this.c;
                    n94Var2.getClass();
                    l94Var8.f(n94Var2);
                }
                return this.d.b(m94Var, h21Var);
        }
    }

    @Override
    public final boolean c(m94 m94Var) {
        byte b = this.a;
        l94 l94Var = this.f;
        switch (b) {
            case 0:
                if (((wi5) l94Var) != null && bue.a((ic3) m94Var, true)) {
                    return true;
                }
                ic3 ic3Var = (ic3) m94Var;
                ic3Var.f = 0;
                return bue.a(ic3Var, false);
            default:
                rz5 rz5Var = (rz5) l94Var;
                if (rz5Var != null && rz5Var.c(m94Var)) {
                    return true;
                }
                ((ic3) m94Var).f = 0;
                return this.b.c(m94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                l94 l94Var = this.d;
                if (l94Var != null) {
                    l94Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                l94 l94Var2 = this.d;
                if (l94Var2 != null) {
                    l94Var2.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        byte b = this.a;
        kra kraVar = this.b;
        l94 l94Var = this.f;
        switch (b) {
            case 0:
                this.c = n94Var;
                if (((wi5) l94Var) == null) {
                    this.d = kraVar;
                    kraVar.f(n94Var);
                    return;
                }
                return;
            default:
                this.c = n94Var;
                if (((rz5) l94Var) == null) {
                    this.d = kraVar;
                    kraVar.f(n94Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        l94 l94Var = this.f;
        switch (b) {
            case 0:
                wi5 wi5Var = (wi5) l94Var;
                if (wi5Var != null) {
                    wi5Var.release();
                    return;
                }
                return;
            default:
                rz5 rz5Var = (rz5) l94Var;
                if (rz5Var != null) {
                    rz5Var.release();
                    return;
                }
                return;
        }
    }
}

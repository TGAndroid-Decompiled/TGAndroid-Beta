package defpackage;

import android.util.Pair;
import java.util.List;
public final class wi5 implements k94 {
    public final byte a;
    public final lra b;
    public m94 c;
    public k94 d;
    public Pair e;
    public final k94 f;

    public wi5(int i, byte b) {
        qz5 qz5Var;
        vi5 vi5Var;
        this.a = b;
        switch (b) {
            case 1:
                this.b = new lra(65496, 2, "image/jpeg");
                if ((i & 1) == 0) {
                    qz5Var = new qz5();
                } else {
                    qz5Var = null;
                }
                this.f = qz5Var;
                return;
            default:
                this.b = new lra(-1, -1, "image/heif");
                if ((i & 1) != 0) {
                    vi5Var = null;
                } else {
                    vi5Var = new vi5();
                }
                this.f = vi5Var;
                return;
        }
    }

    @Override
    public final k94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        byte b = this.a;
        k94 k94Var = this.b;
        boolean z = true;
        k94 k94Var2 = this.f;
        switch (b) {
            case 0:
                k94 k94Var3 = this.d;
                if (k94Var3 == null) {
                    k94 k94Var4 = (vi5) k94Var2;
                    if (k94Var3 != null) {
                        z = false;
                    }
                    y1f.p(z);
                    k94Var4.getClass();
                    if (k94Var4.c(l94Var)) {
                        k94Var = k94Var4;
                    }
                    this.d = k94Var;
                    ((ic3) l94Var).f = 0;
                    Pair pair = this.e;
                    if (pair != null) {
                        k94Var.d(((Long) pair.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    k94 k94Var5 = this.d;
                    m94 m94Var = this.c;
                    m94Var.getClass();
                    k94Var5.f(m94Var);
                }
                return this.d.b(l94Var, h21Var);
            default:
                k94 k94Var6 = this.d;
                if (k94Var6 == null) {
                    k94 k94Var7 = (qz5) k94Var2;
                    if (k94Var6 != null) {
                        z = false;
                    }
                    y1f.p(z);
                    k94Var7.getClass();
                    if (k94Var7.c(l94Var)) {
                        k94Var = k94Var7;
                    }
                    this.d = k94Var;
                    ((ic3) l94Var).f = 0;
                    Pair pair2 = this.e;
                    if (pair2 != null) {
                        k94Var.d(((Long) pair2.first).longValue(), ((Long) this.e.second).longValue());
                        this.e = null;
                    }
                    k94 k94Var8 = this.d;
                    m94 m94Var2 = this.c;
                    m94Var2.getClass();
                    k94Var8.f(m94Var2);
                }
                return this.d.b(l94Var, h21Var);
        }
    }

    @Override
    public final boolean c(l94 l94Var) {
        byte b = this.a;
        k94 k94Var = this.f;
        switch (b) {
            case 0:
                if (((vi5) k94Var) != null && cue.a((ic3) l94Var, true)) {
                    return true;
                }
                ic3 ic3Var = (ic3) l94Var;
                ic3Var.f = 0;
                return cue.a(ic3Var, false);
            default:
                qz5 qz5Var = (qz5) k94Var;
                if (qz5Var != null && qz5Var.c(l94Var)) {
                    return true;
                }
                ((ic3) l94Var).f = 0;
                return this.b.c(l94Var);
        }
    }

    @Override
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                k94 k94Var = this.d;
                if (k94Var != null) {
                    k94Var.d(j, j2);
                    return;
                } else {
                    this.e = Pair.create(Long.valueOf(j), Long.valueOf(j2));
                    return;
                }
            default:
                k94 k94Var2 = this.d;
                if (k94Var2 != null) {
                    k94Var2.d(j, j2);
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
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        byte b = this.a;
        lra lraVar = this.b;
        k94 k94Var = this.f;
        switch (b) {
            case 0:
                this.c = m94Var;
                if (((vi5) k94Var) == null) {
                    this.d = lraVar;
                    lraVar.f(m94Var);
                    return;
                }
                return;
            default:
                this.c = m94Var;
                if (((qz5) k94Var) == null) {
                    this.d = lraVar;
                    lraVar.f(m94Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
        k94 k94Var = this.f;
        switch (b) {
            case 0:
                vi5 vi5Var = (vi5) k94Var;
                if (vi5Var != null) {
                    vi5Var.release();
                    return;
                }
                return;
            default:
                qz5 qz5Var = (qz5) k94Var;
                if (qz5Var != null) {
                    qz5Var.release();
                    return;
                }
                return;
        }
    }
}

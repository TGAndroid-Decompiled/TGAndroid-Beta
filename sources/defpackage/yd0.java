package defpackage;

import java.util.List;
public final class yd0 implements ia4 {
    public final byte a;
    public final r48 b;
    public final aua c;

    public yd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new r48(4);
                this.c = new aua(-1, -1, "image/webp");
                return;
            default:
                this.b = new r48(4);
                this.c = new aua(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final ia4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b = this.a;
        aua auaVar = this.c;
        switch (b) {
            case 0:
                return auaVar.b(ja4Var, z21Var);
            default:
                return auaVar.b(ja4Var, z21Var);
        }
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        byte b = this.a;
        r48 r48Var = this.b;
        switch (b) {
            case 0:
                hd3 hd3Var = (hd3) ja4Var;
                hd3Var.a(4, false);
                r48Var.K(4);
                hd3Var.d(r48Var.a, 0, 4, false);
                if (r48Var.C() == 1718909296) {
                    r48Var.K(4);
                    hd3Var.d(r48Var.a, 0, 4, false);
                    if (r48Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                r48Var.K(4);
                hd3 hd3Var2 = (hd3) ja4Var;
                hd3Var2.d(r48Var.a, 0, 4, false);
                if (r48Var.C() == 1380533830) {
                    hd3Var2.a(4, false);
                    r48Var.K(4);
                    hd3Var2.d(r48Var.a, 0, 4, false);
                    if (r48Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        aua auaVar = this.c;
        switch (b) {
            case 0:
                auaVar.d(j, j2);
                return;
            default:
                auaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        byte b = this.a;
        aua auaVar = this.c;
        switch (b) {
            case 0:
                auaVar.f(ka4Var);
                return;
            default:
                auaVar.f(ka4Var);
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}

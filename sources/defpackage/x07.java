package defpackage;

import java.util.List;
public final class x07 implements j17, k17 {
    public final byte a;
    public final p17 b;
    public final int c;

    public x07(p17 p17Var, int i, byte b) {
        this.a = b;
        this.b = p17Var;
        this.c = i;
    }

    @Override
    public final void b(zi8 zi8Var, uy6 uy6Var, List list) {
        byte b = this.a;
        int i = this.c;
        p17 p17Var = this.b;
        switch (b) {
            case 1:
                zi8Var.Z(p17Var.f(uy6Var, zi8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    zi8Var.A0(p17Var.f(uy6Var, zi8Var, i), (dv6) list.get(0));
                    return;
                } else {
                    zi8Var.r0(list, p17Var.f(uy6Var, zi8Var, i), p17Var.f(uy6Var, zi8Var, i + 1));
                    return;
                }
            default:
                zi8Var.Z(p17Var.f(uy6Var, zi8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(zi8 zi8Var, uy6 uy6Var) {
        byte b = this.a;
        int i = this.c;
        p17 p17Var = this.b;
        switch (b) {
            case 0:
                zi8Var.W(p17Var.f(uy6Var, zi8Var, i));
                return;
            default:
                zi8Var.O(p17Var.f(uy6Var, zi8Var, i));
                return;
        }
    }
}

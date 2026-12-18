package defpackage;

import java.util.List;
public final class xa7 implements jb7, kb7 {
    public final byte a;
    public final pb7 b;
    public final int c;

    public xa7(pb7 pb7Var, int i, byte b) {
        this.a = b;
        this.b = pb7Var;
        this.c = i;
    }

    @Override
    public final void a(cw8 cw8Var, v87 v87Var, List list) {
        byte b = this.a;
        int i = this.c;
        pb7 pb7Var = this.b;
        switch (b) {
            case 1:
                cw8Var.Z(pb7Var.f(v87Var, cw8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    cw8Var.A0(pb7Var.f(v87Var, cw8Var, i), (g57) list.get(0));
                    return;
                } else {
                    cw8Var.r0(list, pb7Var.f(v87Var, cw8Var, i), pb7Var.f(v87Var, cw8Var, i + 1));
                    return;
                }
            default:
                cw8Var.Z(pb7Var.f(v87Var, cw8Var, i), list);
                return;
        }
    }

    @Override
    public final void g(cw8 cw8Var, v87 v87Var) {
        byte b = this.a;
        int i = this.c;
        pb7 pb7Var = this.b;
        switch (b) {
            case 0:
                cw8Var.W(pb7Var.f(v87Var, cw8Var, i));
                return;
            default:
                cw8Var.O(pb7Var.f(v87Var, cw8Var, i));
                return;
        }
    }
}

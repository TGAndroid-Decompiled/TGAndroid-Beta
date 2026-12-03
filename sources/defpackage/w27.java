package defpackage;

import java.util.List;
public final class w27 implements i37, j37 {
    public final byte a;
    public final o37 b;
    public final int c;

    public w27(o37 o37Var, int i, byte b) {
        this.a = b;
        this.b = o37Var;
        this.c = i;
    }

    @Override
    public final void c(tl8 tl8Var, t07 t07Var, List list) {
        byte b = this.a;
        int i = this.c;
        o37 o37Var = this.b;
        switch (b) {
            case 1:
                tl8Var.Z(o37Var.f(t07Var, tl8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    tl8Var.A0(o37Var.f(t07Var, tl8Var, i), (bx6) list.get(0));
                    return;
                } else {
                    tl8Var.r0(list, o37Var.f(t07Var, tl8Var, i), o37Var.f(t07Var, tl8Var, i + 1));
                    return;
                }
            default:
                tl8Var.Z(o37Var.f(t07Var, tl8Var, i), list);
                return;
        }
    }

    @Override
    public final void e(tl8 tl8Var, t07 t07Var) {
        byte b = this.a;
        int i = this.c;
        o37 o37Var = this.b;
        switch (b) {
            case 0:
                tl8Var.W(o37Var.f(t07Var, tl8Var, i));
                return;
            default:
                tl8Var.O(o37Var.f(t07Var, tl8Var, i));
                return;
        }
    }
}

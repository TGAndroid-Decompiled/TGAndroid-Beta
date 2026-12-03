package defpackage;

import java.util.List;
public final class y27 implements k37, l37 {
    public final byte a;
    public final q37 b;
    public final int c;

    public y27(q37 q37Var, int i, byte b) {
        this.a = b;
        this.b = q37Var;
        this.c = i;
    }

    @Override
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        byte b = this.a;
        int i = this.c;
        q37 q37Var = this.b;
        switch (b) {
            case 1:
                ul8Var.Z(q37Var.f(u07Var, ul8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    ul8Var.A0(q37Var.f(u07Var, ul8Var, i), (dx6) list.get(0));
                    return;
                } else {
                    ul8Var.r0(list, q37Var.f(u07Var, ul8Var, i), q37Var.f(u07Var, ul8Var, i + 1));
                    return;
                }
            default:
                ul8Var.Z(q37Var.f(u07Var, ul8Var, i), list);
                return;
        }
    }

    @Override
    public final void e(ul8 ul8Var, u07 u07Var) {
        byte b = this.a;
        int i = this.c;
        q37 q37Var = this.b;
        switch (b) {
            case 0:
                ul8Var.W(q37Var.f(u07Var, ul8Var, i));
                return;
            default:
                ul8Var.O(q37Var.f(u07Var, ul8Var, i));
                return;
        }
    }
}

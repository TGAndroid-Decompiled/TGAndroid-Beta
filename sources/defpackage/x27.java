package defpackage;

import java.util.List;
public final class x27 implements j37, k37 {
    public final byte a;
    public final p37 b;
    public final int c;

    public x27(p37 p37Var, int i, byte b) {
        this.a = b;
        this.b = p37Var;
        this.c = i;
    }

    @Override
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        byte b = this.a;
        int i = this.c;
        p37 p37Var = this.b;
        switch (b) {
            case 1:
                ul8Var.Z(p37Var.f(u07Var, ul8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    ul8Var.A0(p37Var.f(u07Var, ul8Var, i), (cx6) list.get(0));
                    return;
                } else {
                    ul8Var.r0(list, p37Var.f(u07Var, ul8Var, i), p37Var.f(u07Var, ul8Var, i + 1));
                    return;
                }
            default:
                ul8Var.Z(p37Var.f(u07Var, ul8Var, i), list);
                return;
        }
    }

    @Override
    public final void e(ul8 ul8Var, u07 u07Var) {
        byte b = this.a;
        int i = this.c;
        p37 p37Var = this.b;
        switch (b) {
            case 0:
                ul8Var.W(p37Var.f(u07Var, ul8Var, i));
                return;
            default:
                ul8Var.O(p37Var.f(u07Var, ul8Var, i));
                return;
        }
    }
}

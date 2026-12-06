package defpackage;
public final class y27 implements Runnable {
    public final byte a;
    public final e37 b;
    public final in8 c;

    public y27(e37 e37Var, in8 in8Var, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = in8Var;
    }

    @Override
    public final void run() {
        uzb uzbVar;
        byte b = this.a;
        in8 in8Var = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                e37Var.p.S(e37Var.f0(in8Var));
                d80 d80Var = e37Var.l;
                if (in8Var.q().a(17)) {
                    uzbVar = in8Var.y0();
                } else {
                    uzbVar = uzb.a;
                }
                d80Var.w(uzbVar);
                return;
            default:
                e37Var.p.S(e37Var.f0(in8Var));
                return;
        }
    }
}

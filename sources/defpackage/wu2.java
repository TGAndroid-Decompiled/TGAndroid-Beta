package defpackage;
public final class wu2 implements Runnable {
    public final byte a;
    public final q37 b;
    public final p27 c;

    public wu2(q37 q37Var, p27 p27Var, byte b) {
        this.a = b;
        this.b = q37Var;
        this.c = p27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p27 p27Var = this.c;
        q37 q37Var = this.b;
        switch (b) {
            case 0:
                if (!q37Var.i()) {
                    if (q37Var.x) {
                        if (!q37.j(p27Var)) {
                            if (q37Var.h(p27Var)) {
                                q37Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    q37Var.e.getClass();
                    return;
                }
                return;
            case 1:
                q37Var.g.S(p27Var, Integer.MIN_VALUE, 1, k57.X(new w47((byte) 7)));
                return;
            case 2:
                q37Var.g.S(p27Var, Integer.MIN_VALUE, 9, k57.X(new w47((byte) 12)));
                return;
            case 3:
                q37Var.g.S(p27Var, Integer.MIN_VALUE, 7, k57.X(new w47((byte) 9)));
                return;
            case 4:
                q37Var.g.S(p27Var, Integer.MIN_VALUE, 12, k57.X(new w47((byte) 11)));
                return;
            case 5:
                q37Var.g.S(p27Var, Integer.MIN_VALUE, 11, k57.X(new w47((byte) 8)));
                return;
            case 6:
                q37Var.g.S(p27Var, Integer.MIN_VALUE, 3, k57.X(new w47((byte) 13)));
                return;
            case 7:
                q37Var.g.S(p27Var, Integer.MIN_VALUE, 1, k57.X(new w47((byte) 7)));
                return;
            case 8:
                q37Var.g.Q(p27Var, Integer.MIN_VALUE);
                return;
            default:
                q37Var.g.Q(p27Var, Integer.MIN_VALUE);
                return;
        }
    }
}

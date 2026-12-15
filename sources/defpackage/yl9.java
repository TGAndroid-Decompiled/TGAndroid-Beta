package defpackage;
public final class yl9 implements Runnable {
    public final byte a;
    public final cm9 b;

    public yl9(cm9 cm9Var, byte b) {
        this.a = b;
        this.b = cm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cm9 cm9Var = this.b;
        switch (b) {
            case 0:
                ul9 ul9Var = cm9Var.c;
                if (!ul9Var.k.isEmpty()) {
                    ul9Var.k.clear();
                    ul9Var.r();
                    return;
                }
                return;
            case 1:
                ul9 ul9Var2 = cm9Var.c;
                if (!ul9Var2.l.isEmpty()) {
                    ul9Var2.l.clear();
                    ul9Var2.r();
                    return;
                }
                return;
            case 2:
                ul9 ul9Var3 = cm9Var.c;
                if (!ul9Var3.m.isEmpty()) {
                    ul9Var3.m.clear();
                    ul9Var3.r();
                    return;
                }
                return;
            case 3:
                cm9Var.c.w(tl9.b);
                return;
            case 4:
                cm9Var.c.w(tl9.d);
                return;
            default:
                cm9Var.c.w(tl9.e);
                return;
        }
    }
}

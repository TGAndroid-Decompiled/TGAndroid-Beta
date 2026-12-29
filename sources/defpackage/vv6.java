package defpackage;
public final class vv6 implements Runnable {
    public final byte a;
    public final xv6 b;
    public final int c;

    public vv6(xv6 xv6Var, int i, byte b) {
        this.a = b;
        this.b = xv6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xv6 xv6Var = this.b;
        switch (b) {
            case 0:
                try {
                    xv6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                try {
                    xv6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    xv6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    xv6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
            default:
                try {
                    xv6Var.b.o(i);
                    return;
                } catch (Exception e5) {
                    ug4.g(e5, true);
                    return;
                }
        }
    }
}

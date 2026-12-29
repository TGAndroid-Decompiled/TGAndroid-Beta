package defpackage;
public final class wt7 implements Runnable {
    public final byte a;
    public final xu7 b;
    public final int c;

    public wt7(xu7 xu7Var, int i, byte b) {
        this.a = b;
        this.b = xu7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        su7 su7Var;
        byte b = this.a;
        int i = this.c;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.e2(i);
                return;
            case 1:
                if (!xu7Var.h && (su7Var = xu7Var.b[i].h) != null) {
                    su7Var.post(new wt7(xu7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                xu7Var.H1(i);
                return;
            case 3:
                xu7Var.J1(i);
                xu7Var.H1(i);
                xu7Var.e2(i);
                return;
            default:
                xu7Var.J1(i);
                xu7Var.H1(i);
                xu7Var.m2();
                xu7Var.j2(i, false);
                return;
        }
    }
}

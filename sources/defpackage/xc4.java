package defpackage;
public final class xc4 implements Runnable {
    public final byte a;
    public final fd4 b;
    public final int c;

    public xc4(fd4 fd4Var, int i, byte b) {
        this.a = b;
        this.b = fd4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                td4 td4Var = fd4Var.g0;
                if (td4Var != null) {
                    td4Var.b(fd4Var, i);
                }
                fd4Var.g();
                return;
            case 1:
                fd4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                fd4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                fd4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}

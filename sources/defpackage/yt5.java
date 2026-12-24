package defpackage;
public final class yt5 implements Runnable {
    public final byte a;
    public final au5 b;
    public final Boolean c;

    public yt5(au5 au5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = au5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        au5 au5Var = this.b;
        switch (b) {
            case 0:
                au5Var.h.u.remove(au5Var.a.e);
                bm.g3(new yt5(au5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                tt5 tt5Var = au5Var.a;
                if (booleanValue) {
                    xw7.f(tt5Var.o).k(145, tt5Var.e, tt5Var.p);
                    return;
                } else {
                    xw7.f(tt5Var.o).k(146, tt5Var.e, 2);
                    return;
                }
        }
    }
}

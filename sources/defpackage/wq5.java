package defpackage;
public final class wq5 implements Runnable {
    public final byte a;
    public final yq5 b;
    public final Boolean c;

    public wq5(yq5 yq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = yq5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        yq5 yq5Var = this.b;
        switch (b) {
            case 0:
                yq5Var.h.u.remove(yq5Var.a.e);
                pl.e3(new wq5(yq5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                rq5 rq5Var = yq5Var.a;
                if (booleanValue) {
                    es7.f(rq5Var.o).k(143, rq5Var.e, rq5Var.p);
                    return;
                } else {
                    es7.f(rq5Var.o).k(144, rq5Var.e, 2);
                    return;
                }
        }
    }
}

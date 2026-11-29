package defpackage;
public final class wo5 implements Runnable {
    public final byte a;
    public final yo5 b;
    public final Boolean c;

    public wo5(yo5 yo5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = yo5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        yo5 yo5Var = this.b;
        switch (b) {
            case 0:
                yo5Var.h.u.remove(yo5Var.a.e);
                hm.c3(new wo5(yo5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                ro5 ro5Var = yo5Var.a;
                if (booleanValue) {
                    op7.f(ro5Var.o).k(143, ro5Var.e, ro5Var.p);
                    return;
                } else {
                    op7.f(ro5Var.o).k(144, ro5Var.e, 2);
                    return;
                }
        }
    }
}

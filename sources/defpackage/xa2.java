package defpackage;
public final class xa2 implements Runnable {
    public final byte a;
    public final q04 b;

    public xa2(q04 q04Var, byte b) {
        this.a = b;
        this.b = q04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q04 q04Var = this.b;
        switch (b) {
            case 0:
                p04 p04Var = q04Var.d;
                p04Var.requestFocus();
                an.J3(p04Var);
                return;
            default:
                an.x1(q04Var.d);
                return;
        }
    }
}

package defpackage;
public final class vw7 implements Runnable {
    public final byte a;
    public final yw7 b;

    public vw7(yw7 yw7Var, byte b) {
        this.a = b;
        this.b = yw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yw7 yw7Var = this.b;
        switch (b) {
            case 0:
                yw7Var.j0();
                return;
            default:
                yw7Var.i0();
                return;
        }
    }
}

package defpackage;
public final class vz8 implements Runnable {
    public final byte a;
    public final yz8 b;
    public final int c;

    public vz8(yz8 yz8Var, int i, byte b) {
        this.a = b;
        this.b = yz8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yz8 yz8Var = this.b;
        switch (b) {
            case 0:
                yz8Var.b.e(i, yz8Var.d.i(i));
                return;
            default:
                yz8Var.b.e(i, yz8Var.d.i(i));
                return;
        }
    }
}

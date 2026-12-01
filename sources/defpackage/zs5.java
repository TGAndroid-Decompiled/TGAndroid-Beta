package defpackage;
public final class zs5 implements Runnable {
    public final byte a;
    public final bt5 b;
    public final r58 c;

    public zs5(bt5 bt5Var, r58 r58Var, byte b) {
        this.a = b;
        this.b = bt5Var;
        this.c = r58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r58 r58Var = this.c;
        bt5 bt5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new zs5(bt5Var, r58Var, (byte) 1));
                return;
            default:
                bt5Var.i = r58Var.a;
                return;
        }
    }
}

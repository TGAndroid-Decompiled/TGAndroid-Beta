package defpackage;
public final class w48 implements Runnable {
    public final byte a;
    public final bjb b;

    public w48(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                o58 o58Var = bjbVar.U1;
                if (o58Var != null) {
                    o58Var.E0();
                    return;
                }
                return;
            default:
                bjbVar.k2.t1.setVisibility(8);
                return;
        }
    }
}

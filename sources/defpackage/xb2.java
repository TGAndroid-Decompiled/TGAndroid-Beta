package defpackage;
public final class xb2 implements Runnable {
    public final byte a;
    public final kc2 b;

    public xb2(kc2 kc2Var, byte b) {
        this.a = b;
        this.b = kc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kc2 kc2Var = this.b;
        switch (b) {
            case 0:
                ce ceVar = kc2Var.r;
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new lt0(kc2Var, (byte) 7));
                    kc2Var.showDialog(kc2Var.r);
                    return;
                }
                return;
            case 1:
                kc2Var.getMessagesController().e3(0, kc2Var.F, true);
                return;
            default:
                kc2Var.getMessagesController().e3(0, kc2Var.F, true);
                return;
        }
    }
}

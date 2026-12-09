package defpackage;
public final class zb2 implements Runnable {
    public final byte a;
    public final mc2 b;

    public zb2(mc2 mc2Var, byte b) {
        this.a = b;
        this.b = mc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mc2 mc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = mc2Var.r;
                if (deVar != null) {
                    deVar.setOnCancelListener(new lt0(mc2Var, (byte) 7));
                    mc2Var.showDialog(mc2Var.r);
                    return;
                }
                return;
            case 1:
                mc2Var.getMessagesController().e3(0, mc2Var.F, true);
                return;
            default:
                mc2Var.getMessagesController().e3(0, mc2Var.F, true);
                return;
        }
    }
}

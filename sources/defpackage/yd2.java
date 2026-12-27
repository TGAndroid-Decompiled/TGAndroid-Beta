package defpackage;
public final class yd2 implements Runnable {
    public final byte a;
    public final le2 b;

    public yd2(le2 le2Var, byte b) {
        this.a = b;
        this.b = le2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        le2 le2Var = this.b;
        switch (b) {
            case 0:
                df dfVar = le2Var.r;
                if (dfVar != null) {
                    dfVar.setOnCancelListener(new tu0(le2Var, (byte) 7));
                    le2Var.showDialog(le2Var.r);
                    return;
                }
                return;
            case 1:
                le2Var.getMessagesController().j3(0, le2Var.I, true);
                return;
            default:
                le2Var.getMessagesController().j3(0, le2Var.I, true);
                return;
        }
    }
}

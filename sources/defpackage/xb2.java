package defpackage;
public final class xb2 implements Runnable {
    public final byte a;
    public final dc2 b;

    public xb2(dc2 dc2Var, byte b) {
        this.a = b;
        this.b = dc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dc2 dc2Var = this.b;
        switch (b) {
            case 0:
                dc2Var.getMessagesController().j3(0, dc2Var.I, true);
                return;
            case 1:
                dc2Var.getMessagesController().j3(0, dc2Var.I, true);
                return;
            default:
                ze zeVar = dc2Var.r;
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new vt0(dc2Var, (byte) 7));
                    dc2Var.showDialog(dc2Var.r);
                    return;
                }
                return;
        }
    }
}

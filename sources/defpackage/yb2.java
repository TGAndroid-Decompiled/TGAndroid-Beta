package defpackage;
public final class yb2 implements Runnable {
    public final byte a;
    public final ec2 b;

    public yb2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                ec2Var.getMessagesController().h3(0, ec2Var.I, true);
                return;
            case 1:
                ec2Var.getMessagesController().h3(0, ec2Var.I, true);
                return;
            default:
                ze zeVar = ec2Var.r;
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new vt0(ec2Var, (byte) 7));
                    ec2Var.showDialog(ec2Var.r);
                    return;
                }
                return;
        }
    }
}

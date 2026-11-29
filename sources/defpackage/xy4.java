package defpackage;
public final class xy4 implements Runnable {
    public final byte a;
    public final rz4 b;
    public final rfc c;

    public xy4(rz4 rz4Var, rfc rfcVar, byte b) {
        this.a = b;
        this.b = rz4Var;
        this.c = rfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.c;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                rz4Var.dismiss();
                return;
            case 1:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                rz4Var.dismiss();
                return;
            default:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.FALSE);
                }
                rz4Var.dismiss();
                return;
        }
    }
}

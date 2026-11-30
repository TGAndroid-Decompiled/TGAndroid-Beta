package defpackage;
public final class wy4 implements Runnable {
    public final byte a;
    public final qz4 b;
    public final ngc c;

    public wy4(qz4 qz4Var, ngc ngcVar, byte b) {
        this.a = b;
        this.b = qz4Var;
        this.c = ngcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.c;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                qz4Var.dismiss();
                return;
            case 1:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                qz4Var.dismiss();
                return;
            default:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.FALSE);
                }
                qz4Var.dismiss();
                return;
        }
    }
}

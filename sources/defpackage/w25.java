package defpackage;
public final class w25 implements Runnable {
    public final byte a;
    public final q35 b;
    public final zmc c;

    public w25(q35 q35Var, zmc zmcVar, byte b) {
        this.a = b;
        this.b = q35Var;
        this.c = zmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.c;
        q35 q35Var = this.b;
        switch (b) {
            case 0:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                q35Var.dismiss();
                return;
            case 1:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                q35Var.dismiss();
                return;
            default:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.FALSE);
                }
                q35Var.dismiss();
                return;
        }
    }
}

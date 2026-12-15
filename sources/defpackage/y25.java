package defpackage;
public final class y25 implements Runnable {
    public final byte a;
    public final s35 b;
    public final cnc c;

    public y25(s35 s35Var, cnc cncVar, byte b) {
        this.a = b;
        this.b = s35Var;
        this.c = cncVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.c;
        s35 s35Var = this.b;
        switch (b) {
            case 0:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                s35Var.dismiss();
                return;
            case 1:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                s35Var.dismiss();
                return;
            default:
                if (cncVar != null) {
                    cncVar.a(Boolean.FALSE);
                }
                s35Var.dismiss();
                return;
        }
    }
}

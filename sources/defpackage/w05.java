package defpackage;
public final class w05 implements Runnable {
    public final byte a;
    public final q15 b;
    public final fkc c;

    public w05(q15 q15Var, fkc fkcVar, byte b) {
        this.a = b;
        this.b = q15Var;
        this.c = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        q15 q15Var = this.b;
        switch (b) {
            case 0:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                q15Var.dismiss();
                return;
            case 1:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                q15Var.dismiss();
                return;
            default:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                }
                q15Var.dismiss();
                return;
        }
    }
}

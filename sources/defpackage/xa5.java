package defpackage;
public final class xa5 implements Runnable {
    public final byte a;
    public final ya5 b;

    public xa5(ya5 ya5Var, byte b) {
        this.a = b;
        this.b = ya5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ya5 ya5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = ya5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                hl.e3(new xa5(ya5Var, (byte) 2), 16L);
                return;
            case 1:
                tb tbVar2 = ya5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                ya5Var.b();
                return;
        }
    }
}

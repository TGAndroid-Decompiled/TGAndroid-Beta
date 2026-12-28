package defpackage;
public final class yf5 implements Runnable {
    public final byte a;
    public final zf5 b;

    public yf5(zf5 zf5Var, byte b) {
        this.a = b;
        this.b = zf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zf5 zf5Var = this.b;
        switch (b) {
            case 0:
                ub ubVar = zf5Var.b;
                if (ubVar != null) {
                    ubVar.setVisibility(0);
                }
                nm.i3(new yf5(zf5Var, (byte) 2), 16L);
                return;
            case 1:
                ub ubVar2 = zf5Var.b;
                if (ubVar2 != null) {
                    ubVar2.setVisibility(4);
                    return;
                }
                return;
            default:
                zf5Var.b();
                return;
        }
    }
}

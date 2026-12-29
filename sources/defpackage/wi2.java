package defpackage;
public final class wi2 implements Runnable {
    public final byte a;
    public final xi2 b;

    public wi2(xi2 xi2Var, byte b) {
        this.a = b;
        this.b = xi2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi2 xi2Var = this.b;
        switch (b) {
            case 0:
                xa xaVar = xi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
            default:
                xa xaVar2 = xi2Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    return;
                }
                return;
        }
    }
}

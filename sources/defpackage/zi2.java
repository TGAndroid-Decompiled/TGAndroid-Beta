package defpackage;
public final class zi2 implements Runnable {
    public final byte a;
    public final aj2 b;

    public zi2(aj2 aj2Var, byte b) {
        this.a = b;
        this.b = aj2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = aj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    return;
                }
                return;
            default:
                za zaVar2 = aj2Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    return;
                }
                return;
        }
    }
}

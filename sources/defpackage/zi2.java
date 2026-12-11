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
                ya yaVar = aj2Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    return;
                }
                return;
            default:
                ya yaVar2 = aj2Var.a;
                if (yaVar2 != null) {
                    yaVar2.h3.O(true);
                    return;
                }
                return;
        }
    }
}

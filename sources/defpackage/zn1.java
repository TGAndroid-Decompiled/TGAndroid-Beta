package defpackage;
public final class zn1 implements Runnable {
    public final byte a;
    public final do1 b;

    public zn1(do1 do1Var, byte b) {
        this.a = b;
        this.b = do1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        do1 do1Var = this.b;
        switch (b) {
            case 0:
                ao1 ao1Var = do1Var.o0;
                if (ao1Var != null) {
                    ao1Var.A0(do1Var);
                    return;
                }
                return;
            default:
                do1Var.requestLayout();
                return;
        }
    }
}

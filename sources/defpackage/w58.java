package defpackage;
public final class w58 implements Runnable {
    public final byte a;
    public final y58 b;
    public final oy c;

    public w58(y58 y58Var, oy oyVar, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = oyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.p(oyVar, true);
                return;
            default:
                y58Var.f.f(new w58(y58Var, oyVar, (byte) 0));
                return;
        }
    }
}

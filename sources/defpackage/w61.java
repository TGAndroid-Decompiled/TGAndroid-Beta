package defpackage;
public final class w61 implements Runnable {
    public final byte a;
    public final y61 b;
    public final x61 c;

    public w61(y61 y61Var, x61 x61Var, byte b) {
        this.a = b;
        this.b = y61Var;
        this.c = x61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x61 x61Var = this.c;
        y61 y61Var = this.b;
        switch (b) {
            case 0:
                y61Var.a.post(new w61(y61Var, x61Var, (byte) 1));
                return;
            default:
                y61Var.f0 = false;
                hb2 hb2Var = y61Var.a;
                hb2Var.getMessageObject().N0 = true;
                x61Var.f.clear();
                hb2Var.invalidate();
                return;
        }
    }
}

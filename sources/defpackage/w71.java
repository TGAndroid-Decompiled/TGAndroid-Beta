package defpackage;
public final class w71 implements Runnable {
    public final byte a;
    public final y71 b;
    public final x71 c;

    public w71(y71 y71Var, x71 x71Var, byte b) {
        this.a = b;
        this.b = y71Var;
        this.c = x71Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x71 x71Var = this.c;
        y71 y71Var = this.b;
        switch (b) {
            case 0:
                y71Var.a.post(new w71(y71Var, x71Var, (byte) 1));
                return;
            default:
                y71Var.f0 = false;
                ic2 ic2Var = y71Var.a;
                ic2Var.getMessageObject().N0 = true;
                x71Var.f.clear();
                ic2Var.invalidate();
                return;
        }
    }
}

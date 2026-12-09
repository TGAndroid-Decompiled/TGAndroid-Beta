package defpackage;
public final class w19 implements Runnable {
    public final byte a;
    public final k29 b;
    public final int c;

    public w19(k29 k29Var, int i, byte b) {
        this.a = b;
        this.b = k29Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                k29Var.f.scrollBy(0, i);
                return;
            default:
                za zaVar = k29Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}

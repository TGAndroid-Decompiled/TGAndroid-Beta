package defpackage;
public final class wy8 implements Runnable {
    public final byte a;
    public final lz8 b;
    public final int c;

    public wy8(lz8 lz8Var, int i, byte b) {
        this.a = b;
        this.b = lz8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lz8 lz8Var = this.b;
        switch (b) {
            case 0:
                lz8Var.f.scrollBy(0, i);
                return;
            default:
                wa waVar = lz8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}

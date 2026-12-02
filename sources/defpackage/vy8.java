package defpackage;
public final class vy8 implements Runnable {
    public final byte a;
    public final kz8 b;
    public final int c;

    public vy8(kz8 kz8Var, int i, byte b) {
        this.a = b;
        this.b = kz8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.f.scrollBy(0, i);
                return;
            default:
                wa waVar = kz8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    return;
                }
                return;
        }
    }
}

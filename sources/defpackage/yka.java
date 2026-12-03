package defpackage;
public final class yka implements Runnable {
    public final byte a;
    public final pna b;
    public final int c;

    public yka(pna pnaVar, int i, byte b) {
        this.a = b;
        this.b = pnaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pna pnaVar = this.b;
        switch (b) {
            case 0:
                pnaVar.h.scrollBy(0, i);
                return;
            case 1:
                pnaVar.h.scrollBy(0, i);
                return;
            default:
                pnaVar.h.scrollBy(0, i);
                return;
        }
    }
}

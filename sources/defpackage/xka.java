package defpackage;
public final class xka implements Runnable {
    public final byte a;
    public final nna b;
    public final int c;

    public xka(nna nnaVar, int i, byte b) {
        this.a = b;
        this.b = nnaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nna nnaVar = this.b;
        switch (b) {
            case 0:
                nnaVar.h.scrollBy(0, i);
                return;
            case 1:
                nnaVar.h.scrollBy(0, i);
                return;
            default:
                nnaVar.h.scrollBy(0, i);
                return;
        }
    }
}

package defpackage;
public final class yka implements Runnable {
    public final byte a;
    public final ona b;
    public final int c;

    public yka(ona onaVar, int i, byte b) {
        this.a = b;
        this.b = onaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ona onaVar = this.b;
        switch (b) {
            case 0:
                onaVar.h.scrollBy(0, i);
                return;
            case 1:
                onaVar.h.scrollBy(0, i);
                return;
            default:
                onaVar.h.scrollBy(0, i);
                return;
        }
    }
}

package defpackage;
public final class zia implements Runnable {
    public final byte a;
    public final wka b;
    public final int c;

    public zia(wka wkaVar, int i, byte b) {
        this.a = b;
        this.b = wkaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wka wkaVar = this.b;
        switch (b) {
            case 0:
                wkaVar.h.scrollBy(0, i);
                return;
            case 1:
                wkaVar.h.scrollBy(0, i);
                return;
            default:
                wkaVar.h.scrollBy(0, i);
                return;
        }
    }
}

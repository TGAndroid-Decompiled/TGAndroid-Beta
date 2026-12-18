package defpackage;
public final class ybd implements Runnable {
    public final byte a;
    public final bcd b;

    public ybd(bcd bcdVar, byte b) {
        this.a = b;
        this.b = bcdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bcd bcdVar = this.b;
        switch (b) {
            case 0:
                bcdVar.performClick();
                return;
            default:
                bcdVar.h.invalidate();
                bcdVar.n.invalidate();
                bcdVar.e.invalidate();
                return;
        }
    }
}

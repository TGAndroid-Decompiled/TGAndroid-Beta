package defpackage;
public final class zrf implements Runnable {
    public final byte a;
    public final csf b;

    public zrf(csf csfVar, byte b) {
        this.a = b;
        this.b = csfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        csf csfVar = this.b;
        switch (b) {
            case 0:
                csfVar.performClick();
                return;
            default:
                csfVar.h.invalidate();
                csfVar.n.invalidate();
                csfVar.e.invalidate();
                return;
        }
    }
}

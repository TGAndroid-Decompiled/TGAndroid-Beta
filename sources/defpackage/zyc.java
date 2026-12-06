package defpackage;
public final class zyc implements Runnable {
    public final byte a;
    public final dzc b;

    public zyc(dzc dzcVar, byte b) {
        this.a = b;
        this.b = dzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dzc dzcVar = this.b;
        switch (b) {
            case 0:
                dzcVar.performClick();
                return;
            default:
                dzcVar.h.invalidate();
                dzcVar.n.invalidate();
                dzcVar.e.invalidate();
                return;
        }
    }
}

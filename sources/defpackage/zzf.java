package defpackage;
public final class zzf implements Runnable {
    public final byte a;
    public final c0g b;

    public zzf(c0g c0gVar, byte b) {
        this.a = b;
        this.b = c0gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c0g c0gVar = this.b;
        switch (b) {
            case 0:
                c0gVar.performClick();
                return;
            default:
                c0gVar.h.invalidate();
                c0gVar.n.invalidate();
                c0gVar.e.invalidate();
                return;
        }
    }
}

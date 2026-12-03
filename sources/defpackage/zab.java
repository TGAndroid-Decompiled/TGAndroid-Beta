package defpackage;
public final class zab implements Runnable {
    public final byte a;
    public final wbb b;

    public zab(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wbb wbbVar = this.b;
        switch (b) {
            case 0:
                wbbVar.s = true;
                wbbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                wbbVar.R = false;
                wbbVar.S = null;
                return;
        }
    }
}

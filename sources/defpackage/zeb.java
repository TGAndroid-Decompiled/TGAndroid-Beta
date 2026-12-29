package defpackage;
public final class zeb implements Runnable {
    public final byte a;
    public final xfb b;

    public zeb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.s = true;
                xfbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                xfbVar.R = false;
                xfbVar.S = null;
                return;
        }
    }
}

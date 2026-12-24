package defpackage;
public final class wob implements Runnable {
    public final byte a;
    public final upb b;

    public wob(upb upbVar, byte b) {
        this.a = b;
        this.b = upbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        upb upbVar = this.b;
        switch (b) {
            case 0:
                upbVar.s = true;
                upbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                upbVar.R = false;
                upbVar.S = null;
                return;
        }
    }
}

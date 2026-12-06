package defpackage;
public final class ycb implements Runnable {
    public final byte a;
    public final vdb b;

    public ycb(vdb vdbVar, byte b) {
        this.a = b;
        this.b = vdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vdb vdbVar = this.b;
        switch (b) {
            case 0:
                vdbVar.s = true;
                vdbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                vdbVar.R = false;
                vdbVar.S = null;
                return;
        }
    }
}

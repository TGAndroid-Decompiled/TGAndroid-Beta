package defpackage;
public final class xnb implements Runnable {
    public final byte a;
    public final uob b;

    public xnb(uob uobVar, byte b) {
        this.a = b;
        this.b = uobVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uob uobVar = this.b;
        switch (b) {
            case 0:
                uobVar.s = true;
                uobVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                uobVar.R = false;
                uobVar.S = null;
                return;
        }
    }
}

package defpackage;
public final class zmb implements Runnable {
    public final byte a;
    public final vnb b;

    public zmb(vnb vnbVar, byte b) {
        this.a = b;
        this.b = vnbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vnb vnbVar = this.b;
        switch (b) {
            case 0:
                vnbVar.s = true;
                vnbVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                vnbVar.R = false;
                vnbVar.S = null;
                return;
        }
    }
}

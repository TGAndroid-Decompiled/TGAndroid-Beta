package defpackage;
public final class x7b implements Runnable {
    public final byte a;
    public final t8b b;

    public x7b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                t8bVar.s = true;
                t8bVar.l.edit().putBoolean("read_loaded", true).apply();
                return;
            case 1:
            default:
                t8bVar.R = false;
                t8bVar.S = null;
                return;
        }
    }
}

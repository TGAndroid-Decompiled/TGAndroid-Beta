package defpackage;
public final class xab implements Runnable {
    public final byte a;
    public final zab b;

    public xab(zab zabVar, byte b) {
        this.a = b;
        this.b = zabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zab zabVar = this.b;
        switch (b) {
            case 0:
                zabVar.e();
                return;
            default:
                zabVar.b();
                return;
        }
    }
}

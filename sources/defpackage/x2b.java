package defpackage;
public final class x2b implements Runnable {
    public final byte a;
    public final t3b b;

    public x2b(t3b t3bVar, byte b) {
        this.a = b;
        this.b = t3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t3b t3bVar = this.b;
        switch (b) {
            case 0:
                t3bVar.setVisibility(8);
                return;
            default:
                t3bVar.setVisibility(8);
                return;
        }
    }
}

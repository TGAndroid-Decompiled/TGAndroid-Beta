package defpackage;
public final class y4b implements Runnable {
    public final byte a;
    public final z4b b;

    public y4b(z4b z4bVar, byte b) {
        this.a = b;
        this.b = z4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z4b z4bVar = this.b;
        switch (b) {
            case 0:
                z4bVar.b();
                return;
            default:
                z4bVar.b();
                return;
        }
    }
}

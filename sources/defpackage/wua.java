package defpackage;
public final class wua implements Runnable {
    public final byte a;
    public final sva b;

    public wua(sva svaVar, byte b) {
        this.a = b;
        this.b = svaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sva svaVar = this.b;
        switch (b) {
            case 0:
                svaVar.setVisibility(8);
                return;
            default:
                svaVar.setVisibility(8);
                return;
        }
    }
}

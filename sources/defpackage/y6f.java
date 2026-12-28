package defpackage;
public final class y6f implements Runnable {
    public final byte a;
    public final e7f b;

    public y6f(e7f e7fVar, byte b) {
        this.a = b;
        this.b = e7fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e7f e7fVar = this.b;
        switch (b) {
            case 0:
                e7fVar.S1.O(true);
                return;
            default:
                e7fVar.S1.O(false);
                return;
        }
    }
}

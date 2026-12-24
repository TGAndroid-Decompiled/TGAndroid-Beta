package defpackage;
public final class yoc implements Runnable {
    public final byte a;
    public final dpc b;

    public yoc(dpc dpcVar, byte b) {
        this.a = b;
        this.b = dpcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dpc dpcVar = this.b;
        switch (b) {
            case 0:
                dpcVar.P1.O(true);
                return;
            default:
                dpcVar.P1.O(false);
                return;
        }
    }
}

package defpackage;
public final class wp4 implements Runnable {
    public final byte a;
    public final zie b;

    public wp4(zie zieVar, byte b) {
        this.a = b;
        this.b = zieVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zie zieVar = this.b;
        switch (b) {
            case 0:
                yv7.e().k(280, zieVar, Boolean.TRUE, null, -1);
                return;
            default:
                zieVar.r();
                return;
        }
    }
}

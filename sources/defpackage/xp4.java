package defpackage;
public final class xp4 implements Runnable {
    public final byte a;
    public final xle b;

    public xp4(xle xleVar, byte b) {
        this.a = b;
        this.b = xleVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xle xleVar = this.b;
        switch (b) {
            case 0:
                ex7.e().k(280, xleVar, Boolean.TRUE, null, -1);
                return;
            default:
                xleVar.r();
                return;
        }
    }
}

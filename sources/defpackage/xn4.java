package defpackage;
public final class xn4 implements Runnable {
    public final byte a;
    public final wtb b;

    public xn4(wtb wtbVar, byte b) {
        this.a = b;
        this.b = wtbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wtb wtbVar = this.b;
        switch (b) {
            case 0:
                es7.e().k(274, wtbVar, Boolean.TRUE, null, -1);
                return;
            default:
                wtbVar.r();
                return;
        }
    }
}

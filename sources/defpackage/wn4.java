package defpackage;
public final class wn4 implements Runnable {
    public final byte a;
    public final vtb b;

    public wn4(vtb vtbVar, byte b) {
        this.a = b;
        this.b = vtbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vtb vtbVar = this.b;
        switch (b) {
            case 0:
                ds7.e().k(274, vtbVar, Boolean.TRUE, null, -1);
                return;
            default:
                vtbVar.r();
                return;
        }
    }
}

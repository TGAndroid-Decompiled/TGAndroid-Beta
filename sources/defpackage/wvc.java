package defpackage;
public final class wvc implements Runnable {
    public final byte a;
    public final xvc b;

    public wvc(xvc xvcVar, byte b) {
        this.a = b;
        this.b = xvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xvc xvcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new wvc(xvcVar, (byte) 1));
                return;
            default:
                xvcVar.a();
                return;
        }
    }
}

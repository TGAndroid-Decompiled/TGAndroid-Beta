package defpackage;
public final class xvc implements Runnable {
    public final byte a;
    public final yvc b;

    public xvc(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new xvc(yvcVar, (byte) 1));
                return;
            default:
                yvcVar.a();
                return;
        }
    }
}

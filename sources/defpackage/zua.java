package defpackage;
public final class zua implements Runnable {
    public final byte a;
    public final vva b;

    public zua(vva vvaVar, byte b) {
        this.a = b;
        this.b = vvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vva vvaVar = this.b;
        switch (b) {
            case 0:
                vvaVar.setVisibility(8);
                return;
            default:
                vvaVar.setVisibility(8);
                return;
        }
    }
}

package defpackage;
public final class yba implements Runnable {
    public final byte a;
    public final zba b;

    public yba(zba zbaVar, byte b) {
        this.a = b;
        this.b = zbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zba zbaVar = this.b;
        switch (b) {
            case 0:
                zbaVar.dismiss();
                return;
            default:
                zbaVar.b();
                return;
        }
    }
}

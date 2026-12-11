package defpackage;
public final class wxa implements Runnable {
    public final byte a;
    public final xxa b;
    public final int c;

    public wxa(xxa xxaVar, int i, byte b) {
        this.a = b;
        this.b = xxaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xxa xxaVar = this.b;
        switch (b) {
            case 0:
                xxaVar.post(new wxa(xxaVar, i, (byte) 1));
                return;
            default:
                if (i == xxaVar.h) {
                    xxaVar.f = false;
                    xxaVar.d = true;
                    xxaVar.b();
                    return;
                }
                return;
        }
    }
}

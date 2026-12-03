package defpackage;
public final class za8 implements Runnable {
    public final byte a;
    public final rfb b;

    public za8(rfb rfbVar, byte b) {
        this.a = b;
        this.b = rfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rfbVar.dismiss();
                return;
            case 1:
                rfbVar.dismiss();
                return;
            default:
                rfbVar.onBackPressed();
                return;
        }
    }
}

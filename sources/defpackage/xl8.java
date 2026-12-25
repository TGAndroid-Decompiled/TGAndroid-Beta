package defpackage;
public final class xl8 implements Runnable {
    public final byte a;
    public final ysb b;

    public xl8(ysb ysbVar, byte b) {
        this.a = b;
        this.b = ysbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ysb ysbVar = this.b;
        switch (b) {
            case 0:
                ysbVar.dismiss();
                return;
            case 1:
                ysbVar.dismiss();
                return;
            default:
                ysbVar.onBackPressed();
                return;
        }
    }
}

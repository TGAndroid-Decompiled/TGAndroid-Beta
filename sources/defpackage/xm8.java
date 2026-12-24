package defpackage;
public final class xm8 implements Runnable {
    public final byte a;
    public final wtb b;

    public xm8(wtb wtbVar, byte b) {
        this.a = b;
        this.b = wtbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wtb wtbVar = this.b;
        switch (b) {
            case 0:
                wtbVar.dismiss();
                return;
            case 1:
                wtbVar.dismiss();
                return;
            default:
                wtbVar.onBackPressed();
                return;
        }
    }
}

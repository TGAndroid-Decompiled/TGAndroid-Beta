package defpackage;
public final class z78 implements Runnable {
    public final byte a;
    public final ocb b;

    public z78(ocb ocbVar, byte b) {
        this.a = b;
        this.b = ocbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ocb ocbVar = this.b;
        switch (b) {
            case 0:
                ocbVar.dismiss();
                return;
            case 1:
                ocbVar.dismiss();
                return;
            default:
                ocbVar.onBackPressed();
                return;
        }
    }
}

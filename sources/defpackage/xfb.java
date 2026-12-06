package defpackage;
public final class xfb implements Runnable {
    public final byte a;
    public final dgb b;

    public xfb(dgb dgbVar, byte b) {
        this.a = b;
        this.b = dgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dgb dgbVar = this.b;
        switch (b) {
            case 0:
                dgbVar.b();
                return;
            case 1:
                ul.e3(new xfb(dgbVar, (byte) 0));
                return;
            case 2:
                dgbVar.dismiss();
                return;
            default:
                ax9 ax9Var = dgbVar.I;
                if (ax9Var != null) {
                    ax9Var.a(null);
                    dgbVar.I = null;
                }
                dgbVar.dismiss();
                return;
        }
    }
}

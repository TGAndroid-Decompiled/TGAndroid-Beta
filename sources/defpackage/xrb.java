package defpackage;
public final class xrb implements Runnable {
    public final byte a;
    public final esb b;

    public xrb(esb esbVar, byte b) {
        this.a = b;
        this.b = esbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        esb esbVar = this.b;
        switch (b) {
            case 0:
                esbVar.b();
                return;
            case 1:
                an.h3(new xrb(esbVar, (byte) 0));
                return;
            case 2:
                esbVar.dismiss();
                return;
            default:
                rx9 rx9Var = esbVar.L;
                if (rx9Var != null) {
                    rx9Var.a(null);
                    esbVar.L = null;
                }
                esbVar.dismiss();
                return;
        }
    }
}

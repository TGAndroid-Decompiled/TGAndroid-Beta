package defpackage;
public final class zdb implements Runnable {
    public final byte a;
    public final feb b;

    public zdb(feb febVar, byte b) {
        this.a = b;
        this.b = febVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        feb febVar = this.b;
        switch (b) {
            case 0:
                febVar.b();
                return;
            case 1:
                pl.e3(new zdb(febVar, (byte) 0));
                return;
            case 2:
                febVar.dismiss();
                return;
            default:
                bn9 bn9Var = febVar.I;
                if (bn9Var != null) {
                    bn9Var.a(null);
                    febVar.I = null;
                }
                febVar.dismiss();
                return;
        }
    }
}

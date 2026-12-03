package defpackage;
public final class ydb implements Runnable {
    public final byte a;
    public final eeb b;

    public ydb(eeb eebVar, byte b) {
        this.a = b;
        this.b = eebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eeb eebVar = this.b;
        switch (b) {
            case 0:
                eebVar.b();
                return;
            case 1:
                ol.d3(new ydb(eebVar, (byte) 0));
                return;
            case 2:
                eebVar.dismiss();
                return;
            default:
                an9 an9Var = eebVar.I;
                if (an9Var != null) {
                    an9Var.a(null);
                    eebVar.I = null;
                }
                eebVar.dismiss();
                return;
        }
    }
}

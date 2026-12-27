package defpackage;
public final class wma implements Runnable {
    public final byte a;
    public final fna b;

    public wma(fna fnaVar, byte b) {
        this.a = b;
        this.b = fnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fna fnaVar = this.b;
        switch (b) {
            case 0:
                fnaVar.W0(false);
                return;
            case 1:
                fnaVar.W0(true);
                return;
            case 2:
                geb gebVar = new geb(fnaVar.getContext(), fnaVar.S1, fnaVar.T1, fnaVar.K0, null);
                long j = fnaVar.W1.id;
                String str = fnaVar.Z1;
                gebVar.r3 = true;
                sgb.v(gebVar.a, false).H(j, new pu9(gebVar, str, (byte) 15));
                return;
            case 3:
                t10.X0(fnaVar.K0, fnaVar.getContext(), fnaVar.W1);
                return;
            case 4:
                new mib(fnaVar.getContext(), fnaVar.K0).show();
                return;
            default:
                fnaVar.dismiss();
                return;
        }
    }
}

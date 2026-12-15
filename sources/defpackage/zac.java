package defpackage;
public final class zac implements Runnable {
    public final byte a;
    public final rbc b;

    public zac(rbc rbcVar, byte b) {
        this.a = b;
        this.b = rbcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rbc rbcVar = this.b;
        switch (b) {
            case 0:
                if (rbcVar.i()) {
                    rbcVar.j();
                    return;
                }
                return;
            default:
                hbc hbcVar = rbcVar.K;
                hbcVar.G1(true);
                fbc fbcVar = rbcVar.y;
                fbcVar.G1(true);
                rbcVar.N.a(true, true);
                bm.Y3(fbcVar);
                bm.Y3(hbcVar);
                return;
        }
    }
}

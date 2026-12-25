package defpackage;
public final class yhd implements Runnable {
    public final byte a = 0;
    public final aid b;
    public final zhd c;
    public final ohd d;

    public yhd(aid aidVar, ohd ohdVar, zhd zhdVar) {
        this.b = aidVar;
        this.d = ohdVar;
        this.c = zhdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohd ohdVar = this.d;
        zhd zhdVar = this.c;
        aid aidVar = this.b;
        switch (b) {
            case 0:
                if (ohdVar != null) {
                    aidVar.a(zhdVar, ohdVar);
                    return;
                } else if (zhdVar.e != null) {
                    aidVar.c(zhdVar);
                    return;
                } else {
                    aidVar.e(zhdVar);
                    return;
                }
            default:
                aidVar.a(zhdVar, ohdVar);
                return;
        }
    }

    public yhd(aid aidVar, zhd zhdVar, ohd ohdVar) {
        this.b = aidVar;
        this.c = zhdVar;
        this.d = ohdVar;
    }
}

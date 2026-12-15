package defpackage;
public final class zj9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final qmc c;

    public zj9(a7b a7bVar, boolean[] zArr, qmc qmcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = qmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qmc qmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && qmcVar != null) {
                    zArr[0] = true;
                    qmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && qmcVar != null) {
                    zArr[0] = true;
                    qmcVar.a(Boolean.TRUE);
                }
                bm.g3(new in6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && qmcVar != null) {
                    qmcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public zj9(byte b, qmc qmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = qmcVar;
    }
}

package defpackage;
public final class wd9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final rfc c;

    public wd9(e0b e0bVar, boolean[] zArr, rfc rfcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = rfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rfc rfcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && rfcVar != null) {
                    zArr[0] = true;
                    rfcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && rfcVar != null) {
                    zArr[0] = true;
                    rfcVar.a(Boolean.TRUE);
                }
                hm.d3(new qi6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && rfcVar != null) {
                    rfcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public wd9(byte b, rfc rfcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = rfcVar;
    }
}

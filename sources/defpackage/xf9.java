package defpackage;
public final class xf9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final vhc c;

    public xf9(j2b j2bVar, boolean[] zArr, vhc vhcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = vhcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vhc vhcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && vhcVar != null) {
                    zArr[0] = true;
                    vhcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && vhcVar != null) {
                    zArr[0] = true;
                    vhcVar.a(Boolean.TRUE);
                }
                gl.e3(new wj6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && vhcVar != null) {
                    vhcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public xf9(byte b, vhc vhcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = vhcVar;
    }
}

package defpackage;
public final class wf9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final shc c;

    public wf9(i2b i2bVar, boolean[] zArr, shc shcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = shcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        shc shcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && shcVar != null) {
                    zArr[0] = true;
                    shcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && shcVar != null) {
                    zArr[0] = true;
                    shcVar.a(Boolean.TRUE);
                }
                gl.e3(new xj6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && shcVar != null) {
                    shcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public wf9(byte b, shc shcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = shcVar;
    }
}

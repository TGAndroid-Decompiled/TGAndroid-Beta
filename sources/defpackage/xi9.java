package defpackage;
public final class xi9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final xkc c;

    public xi9(o5b o5bVar, boolean[] zArr, xkc xkcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = xkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && xkcVar != null) {
                    zArr[0] = true;
                    xkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && xkcVar != null) {
                    zArr[0] = true;
                    xkcVar.a(Boolean.TRUE);
                }
                am.g3(new km6((byte) 20), 220L);
                return;
            default:
                if (!zArr[0] && xkcVar != null) {
                    xkcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public xi9(byte b, xkc xkcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = xkcVar;
    }
}

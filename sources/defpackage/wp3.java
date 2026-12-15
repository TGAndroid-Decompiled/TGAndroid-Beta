package defpackage;
public final class wp3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final xmc c;

    public wp3(xmc xmcVar, String str) {
        this.c = xmcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xmc xmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                xmcVar.a(str);
                return;
            default:
                bm.f3(new wz8(xmcVar, v79.c(str, bm.M(240.0f), q74.M, 0.75f, null), (byte) 20));
                return;
        }
    }

    public wp3(String str, xmc xmcVar) {
        this.b = str;
        this.c = xmcVar;
    }
}

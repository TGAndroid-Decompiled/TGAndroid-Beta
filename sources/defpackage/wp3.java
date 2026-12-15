package defpackage;
public final class wp3 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final cnc c;

    public wp3(cnc cncVar, String str) {
        this.c = cncVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                cncVar.a(str);
                return;
            default:
                bm.f3(new zz8(cncVar, y79.c(str, bm.M(240.0f), r74.M, 0.75f, null), (byte) 20));
                return;
        }
    }

    public wp3(String str, cnc cncVar) {
        this.b = str;
        this.c = cncVar;
    }
}

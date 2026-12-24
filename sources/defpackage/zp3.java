package defpackage;
public final class zp3 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final cqc c;

    public zp3(cqc cqcVar, String str) {
        this.c = cqcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                cqcVar.a(str);
                return;
            default:
                bm.g3(new d09(cqcVar, t99.c(str, bm.M(240.0f), o74.M, 0.75f, null), (byte) 25));
                return;
        }
    }

    public zp3(String str, cqc cqcVar) {
        this.b = str;
        this.c = cqcVar;
    }
}

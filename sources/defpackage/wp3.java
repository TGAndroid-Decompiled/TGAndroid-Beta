package defpackage;
public final class wp3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final zmc c;

    public wp3(zmc zmcVar, String str) {
        this.c = zmcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                zmcVar.a(str);
                return;
            default:
                bm.f3(new xz8(zmcVar, w79.c(str, bm.M(240.0f), r74.M, 0.75f, null), (byte) 20));
                return;
        }
    }

    public wp3(String str, zmc zmcVar) {
        this.b = str;
        this.c = zmcVar;
    }
}

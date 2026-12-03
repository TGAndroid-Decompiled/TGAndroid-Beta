package defpackage;
public final class yo3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final pic c;

    public yo3(pic picVar, String str) {
        this.c = picVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pic picVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                picVar.a(str);
                return;
            default:
                ol.d3(new r49(picVar, a49.c(str, ol.M(240.0f), t64.M, 0.75f, null), (byte) 6));
                return;
        }
    }

    public yo3(String str, pic picVar) {
        this.b = str;
        this.c = picVar;
    }
}

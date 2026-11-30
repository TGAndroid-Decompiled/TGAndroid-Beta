package defpackage;
public final class w5c implements Runnable {
    public final byte a;
    public final zec b;
    public final String c;

    public w5c(zec zecVar, String str, byte b) {
        this.a = b;
        this.b = zecVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zec zecVar = this.b;
        switch (b) {
            case 0:
                zecVar.a(str, Boolean.FALSE);
                return;
            case 1:
                zecVar.a(null, str);
                return;
            case 2:
                zecVar.a(null, str);
                return;
            default:
                zecVar.a(null, str);
                return;
        }
    }
}

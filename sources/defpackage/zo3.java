package defpackage;
public final class zo3 implements Runnable {
    public final byte a = 0;
    public final String b;
    public final fkc c;

    public zo3(fkc fkcVar, String str) {
        this.c = fkcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                fkcVar.a(str);
                return;
            default:
                pl.e3(new qy8(fkcVar, l59.c(str, pl.M(240.0f), t64.M, 0.75f, null), (byte) 16));
                return;
        }
    }

    public zo3(String str, fkc fkcVar) {
        this.b = str;
        this.c = fkcVar;
    }
}

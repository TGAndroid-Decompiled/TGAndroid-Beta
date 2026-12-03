package defpackage;
public final class zo3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final qic c;

    public zo3(qic qicVar, String str) {
        this.c = qicVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                qicVar.a(str);
                return;
            default:
                pl.e3(new s49(qicVar, b49.c(str, pl.M(240.0f), u64.M, 0.75f, null), (byte) 6));
                return;
        }
    }

    public zo3(String str, qic qicVar) {
        this.b = str;
        this.c = qicVar;
    }
}

package defpackage;
public final class y9b implements Runnable {
    public final byte a;
    public final qab b;
    public final int c;
    public final int d;

    public y9b(qab qabVar, int i, int i2, byte b) {
        this.a = b;
        this.b = qabVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        qab qabVar = this.b;
        switch (b) {
            case 0:
                qabVar.g(i2 + 1, i + 1);
                return;
            default:
                if (!qabVar.i && i2 == qabVar.h) {
                    if (qabVar.m == i) {
                        qabVar.m = -1;
                    }
                    qabVar.A = false;
                    qabVar.q();
                    return;
                }
                return;
        }
    }
}

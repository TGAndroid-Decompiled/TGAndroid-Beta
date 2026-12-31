package defpackage;
public final class zvf implements Runnable {
    public final byte a;
    public final ewf b;
    public final int c;

    public zvf(ewf ewfVar, int i, byte b) {
        this.a = b;
        this.b = ewfVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ewf ewfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new zvf(ewfVar, i, (byte) 2));
                return;
            case 1:
                pm.h3(new zvf(ewfVar, i, (byte) 3));
                return;
            case 2:
                ewfVar.c(i);
                return;
            default:
                ewfVar.a(i);
                return;
        }
    }
}

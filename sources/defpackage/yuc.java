package defpackage;
public final class yuc implements Runnable {
    public final byte a;
    public final dvc b;
    public final int c;

    public yuc(dvc dvcVar, int i, byte b) {
        this.a = b;
        this.b = dvcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dvc dvcVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new yuc(dvcVar, i, (byte) 2));
                return;
            case 1:
                ul.e3(new yuc(dvcVar, i, (byte) 3));
                return;
            case 2:
                dvcVar.c(i);
                return;
            default:
                dvcVar.a(i);
                return;
        }
    }
}

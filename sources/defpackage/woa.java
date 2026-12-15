package defpackage;
public final class woa implements Runnable {
    public final byte a;
    public final tsa b;
    public final int c;

    public woa(tsa tsaVar, int i, byte b) {
        this.a = b;
        this.b = tsaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                tsaVar.Y0(i, tsaVar.m1, tsaVar.y1);
                return;
            case 1:
                tsaVar.r1(i, false);
                return;
            case 2:
                tsaVar.s1(i);
                return;
            case 3:
                tsaVar.Z0(i, tsaVar.m1, tsaVar.y1);
                return;
            default:
                tsaVar.s1(i);
                return;
        }
    }
}

package defpackage;
public final class wha implements Runnable {
    public final byte a;
    public final sla b;
    public final int c;

    public wha(sla slaVar, int i, byte b) {
        this.a = b;
        this.b = slaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sla slaVar = this.b;
        switch (b) {
            case 0:
                slaVar.U0(i, slaVar.m1, slaVar.y1);
                return;
            case 1:
                slaVar.n1(i, false);
                return;
            case 2:
                slaVar.o1(i);
                return;
            case 3:
                slaVar.V0(i, slaVar.m1, slaVar.y1);
                return;
            default:
                slaVar.o1(i);
                return;
        }
    }
}

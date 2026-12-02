package defpackage;
public final class zka implements Runnable {
    public final byte a;
    public final uoa b;
    public final int c;

    public zka(uoa uoaVar, int i, byte b) {
        this.a = b;
        this.b = uoaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                uoaVar.U0(i, uoaVar.m1, uoaVar.y1);
                return;
            case 1:
                uoaVar.n1(i, false);
                return;
            case 2:
                uoaVar.o1(i);
                return;
            case 3:
                uoaVar.V0(i, uoaVar.m1, uoaVar.y1);
                return;
            default:
                uoaVar.o1(i);
                return;
        }
    }
}

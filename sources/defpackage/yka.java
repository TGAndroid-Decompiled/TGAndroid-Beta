package defpackage;
public final class yka implements Runnable {
    public final byte a;
    public final toa b;
    public final int c;

    public yka(toa toaVar, int i, byte b) {
        this.a = b;
        this.b = toaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        toa toaVar = this.b;
        switch (b) {
            case 0:
                toaVar.U0(i, toaVar.m1, toaVar.y1);
                return;
            case 1:
                toaVar.n1(i, false);
                return;
            case 2:
                toaVar.o1(i);
                return;
            case 3:
                toaVar.V0(i, toaVar.m1, toaVar.y1);
                return;
            default:
                toaVar.o1(i);
                return;
        }
    }
}

package defpackage;
public final class w9b implements Runnable {
    public final byte a;
    public final ndb b;
    public final long c;

    public w9b(ndb ndbVar, long j, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.Y1(j);
                return;
            case 1:
                ndbVar.Y1(j);
                return;
            case 2:
                u9b u9bVar = ndbVar.y3;
                ndbVar.D2(1, true, null);
                if (j > 0) {
                    cn.r(u9bVar);
                    cn.g3(u9bVar);
                    return;
                }
                return;
            case 3:
                ndbVar.Y1(j);
                return;
            case 4:
                thb thbVar = new thb(ndbVar.getContext(), ndbVar.K0, this.c, 10, null, new xab(ndbVar, new boolean[]{false}, (byte) 6), 0L);
                thbVar.setOnDismissListener(new fbb(ndbVar, (byte) 0));
                thbVar.show();
                return;
            case 5:
                ndbVar.Y1(j);
                return;
            case 6:
                ndbVar.U1(j);
                return;
            case 7:
                ndbVar.Y1(j);
                return;
            case 8:
                ndbVar.U1(j);
                return;
            case 9:
                ndbVar.Y1(j);
                return;
            case 10:
                ndbVar.U1(j);
                return;
            case 11:
                ndbVar.Y1(j);
                return;
            default:
                ndbVar.U1(j);
                return;
        }
    }
}

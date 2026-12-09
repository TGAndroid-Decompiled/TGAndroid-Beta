package defpackage;
public final class vza implements Runnable {
    public final byte a;
    public final h3b b;
    public final long c;

    public vza(h3b h3bVar, long j, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.T1(j);
                return;
            case 1:
                h3bVar.T1(j);
                return;
            case 2:
                tza tzaVar = h3bVar.p3;
                h3bVar.v2(1, true, null);
                if (j > 0) {
                    bm.r(tzaVar);
                    bm.f3(tzaVar);
                    return;
                }
                return;
            case 3:
                h3bVar.T1(j);
                return;
            case 4:
                h3bVar.T1(j);
                return;
            case 5:
                h3bVar.P1(j);
                return;
            case 6:
                h3bVar.T1(j);
                return;
            case 7:
                m7b m7bVar = new m7b(h3bVar.getContext(), h3bVar.H0, this.c, 10, null, new fqa(h3bVar, new boolean[]{false}, (byte) 13), 0L);
                m7bVar.setOnDismissListener(new q0b(h3bVar, (byte) 1));
                m7bVar.show();
                return;
            case 8:
                h3bVar.P1(j);
                return;
            case 9:
                h3bVar.T1(j);
                return;
            case 10:
                h3bVar.P1(j);
                return;
            case 11:
                h3bVar.T1(j);
                return;
            default:
                h3bVar.P1(j);
                return;
        }
    }
}

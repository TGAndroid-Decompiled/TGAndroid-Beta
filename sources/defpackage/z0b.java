package defpackage;
public final class z0b implements Runnable {
    public final byte a;
    public final p4b b;
    public final long c;

    public z0b(p4b p4bVar, long j, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.V1(j);
                return;
            case 1:
                p4bVar.V1(j);
                return;
            case 2:
                x0b x0bVar = p4bVar.s3;
                p4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(x0bVar);
                    bm.f3(x0bVar);
                    return;
                }
                return;
            case 3:
                p4bVar.V1(j);
                return;
            case 4:
                p4bVar.V1(j);
                return;
            case 5:
                p4bVar.R1(j);
                return;
            case 6:
                v8b v8bVar = new v8b(p4bVar.getContext(), p4bVar.H0, this.c, 10, null, new hra(p4bVar, new boolean[]{false}, (byte) 15), 0L);
                v8bVar.setOnDismissListener(new f2b(p4bVar, (byte) 0));
                v8bVar.show();
                return;
            case 7:
                p4bVar.V1(j);
                return;
            case 8:
                p4bVar.R1(j);
                return;
            case 9:
                p4bVar.V1(j);
                return;
            case 10:
                p4bVar.R1(j);
                return;
            case 11:
                p4bVar.V1(j);
                return;
            default:
                p4bVar.R1(j);
                return;
        }
    }
}

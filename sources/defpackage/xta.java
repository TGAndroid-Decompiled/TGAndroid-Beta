package defpackage;
public final class xta implements Runnable {
    public final byte a;
    public final kxa b;
    public final long c;

    public xta(kxa kxaVar, long j, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.Z1(j);
                return;
            case 1:
                kxaVar.Z1(j);
                return;
            case 2:
                vta vtaVar = kxaVar.s3;
                kxaVar.A2(1, true, null);
                if (j > 0) {
                    gl.r(vtaVar);
                    gl.d3(vtaVar);
                    return;
                }
                return;
            case 3:
                kxaVar.Z1(j);
                return;
            case 4:
                kxaVar.Z1(j);
                return;
            case 5:
                r1b r1bVar = new r1b(kxaVar.getContext(), kxaVar.J0, this.c, 10, null, new x9a(kxaVar, new boolean[]{false}, (byte) 21), 0L);
                r1bVar.setOnDismissListener(new fva(kxaVar, (byte) 0));
                r1bVar.show();
                return;
            case 6:
                kxaVar.V1(j);
                return;
            case 7:
                kxaVar.Z1(j);
                return;
            case 8:
                kxaVar.V1(j);
                return;
            case 9:
                kxaVar.Z1(j);
                return;
            case 10:
                kxaVar.V1(j);
                return;
            case 11:
                kxaVar.Z1(j);
                return;
            default:
                kxaVar.V1(j);
                return;
        }
    }
}

package defpackage;
public final class zp2 implements wl7 {
    public final byte a;
    public final de b;
    public final long c;
    public final boolean d;
    public final qv7 e;

    public zp2(qv7 qv7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = qv7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        qv7 qv7Var = this.e;
        switch (b) {
            case 0:
                bq2 bq2Var = (bq2) qv7Var;
                deVar.dismiss();
                if (j != 0) {
                    bq2Var.b = -j;
                    bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
                    bq2Var.b0(j2, z);
                    return;
                }
                return;
            default:
                ir2 ir2Var = (ir2) qv7Var;
                deVar.dismiss();
                if (j != 0) {
                    ir2Var.A0(oj7.s1(ir2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

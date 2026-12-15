package defpackage;
public final class zp2 implements ul7 {
    public final byte a;
    public final de b;
    public final long c;
    public final boolean d;
    public final ov7 e;

    public zp2(ov7 ov7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = ov7Var;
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
        ov7 ov7Var = this.e;
        switch (b) {
            case 0:
                bq2 bq2Var = (bq2) ov7Var;
                deVar.dismiss();
                if (j != 0) {
                    bq2Var.b = -j;
                    bq2Var.c = bq2Var.getMessagesController().M0(Long.valueOf(j));
                    bq2Var.b0(j2, z);
                    return;
                }
                return;
            default:
                ir2 ir2Var = (ir2) ov7Var;
                deVar.dismiss();
                if (j != 0) {
                    ir2Var.A0(mj7.s1(ir2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

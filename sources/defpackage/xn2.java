package defpackage;
public final class xn2 implements qi7 {
    public final byte a;
    public final bf b;
    public final long c;
    public final boolean d;
    public final ss7 e;

    public xn2(ss7 ss7Var, bf bfVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = ss7Var;
        this.b = bfVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        bf bfVar = this.b;
        ss7 ss7Var = this.e;
        switch (b) {
            case 0:
                zn2 zn2Var = (zn2) ss7Var;
                bfVar.dismiss();
                if (j != 0) {
                    zn2Var.b = -j;
                    zn2Var.c = zn2Var.getMessagesController().O0(Long.valueOf(j));
                    zn2Var.f0(j2, z);
                    return;
                }
                return;
            default:
                fp2 fp2Var = (fp2) ss7Var;
                bfVar.dismiss();
                if (j != 0) {
                    fp2Var.A0(gg7.w1(fp2Var.a).O0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

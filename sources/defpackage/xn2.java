package defpackage;
public final class xn2 implements mg7 {
    public final byte a;
    public final hd b;
    public final long c;
    public final boolean d;
    public final ap7 e;

    public xn2(ap7 ap7Var, hd hdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = ap7Var;
        this.b = hdVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        hd hdVar = this.b;
        ap7 ap7Var = this.e;
        switch (b) {
            case 0:
                zn2 zn2Var = (zn2) ap7Var;
                hdVar.dismiss();
                if (j != 0) {
                    zn2Var.b = -j;
                    zn2Var.c = zn2Var.getMessagesController().M0(Long.valueOf(j));
                    zn2Var.Y(j2, z);
                    return;
                }
                return;
            default:
                gp2 gp2Var = (gp2) ap7Var;
                hdVar.dismiss();
                if (j != 0) {
                    gp2Var.G0(ce7.s1(gp2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

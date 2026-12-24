package defpackage;
public final class xp2 implements ym7 {
    public final byte a;
    public final de b;
    public final long c;
    public final boolean d;
    public final tw7 e;

    public xp2(tw7 tw7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = tw7Var;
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
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                zp2 zp2Var = (zp2) tw7Var;
                deVar.dismiss();
                if (j != 0) {
                    zp2Var.b = -j;
                    zp2Var.c = zp2Var.getMessagesController().M0(Long.valueOf(j));
                    zp2Var.a0(j2, z);
                    return;
                }
                return;
            default:
                gr2 gr2Var = (gr2) tw7Var;
                deVar.dismiss();
                if (j != 0) {
                    gr2Var.B0(pk7.u1(gr2Var.a).M0(Long.valueOf(j)), j2, z);
                    return;
                }
                return;
        }
    }
}

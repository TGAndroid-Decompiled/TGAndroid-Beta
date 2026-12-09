package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yg7 implements fl7 {
    public final xi7 a;
    public final long b;
    public final int c;
    public final boolean d;
    public final TLRPC.InputPeer e;
    public final long f;

    public yg7(xi7 xi7Var, long j, int i, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.a = xi7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = inputPeer;
        this.f = j2;
    }

    @Override
    public final void a(int i) {
        xi7 xi7Var = this.a;
        long e = xi7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            xi7Var.F1().b();
        }
        xi7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        xi7Var.H(1);
    }
}

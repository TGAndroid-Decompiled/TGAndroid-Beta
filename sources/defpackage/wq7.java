package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wq7 implements Runnable {
    public final int H;
    public final boolean I;
    public final int J;
    public final long K;
    public final int L;
    public final boolean M;
    public final int N;
    public final boolean O;
    public final boolean P;
    public final lbc Q;
    public final sr7 a;
    public final TLRPC.TL_messages_messages b;
    public final int c;
    public final long d;
    public final long e;
    public final int f;
    public final int h;
    public final int n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final int y;

    public wq7(sr7 sr7Var, TLRPC.TL_messages_messages tL_messages_messages, int i, long j, long j2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z, int i11, long j3, int i12, boolean z2, int i13, boolean z3, boolean z4, lbc lbcVar) {
        this.a = sr7Var;
        this.b = tL_messages_messages;
        this.c = i;
        this.d = j;
        this.e = j2;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = i5;
        this.s = i6;
        this.w = i7;
        this.x = i8;
        this.y = i9;
        this.H = i10;
        this.I = z;
        this.J = i11;
        this.K = j3;
        this.L = i12;
        this.M = z2;
        this.N = i13;
        this.O = z3;
        this.P = z4;
        this.Q = lbcVar;
    }

    @Override
    public final void run() {
        this.a.getMessagesController().V3(this.b, this.c, this.d, this.e, this.f, this.h, this.n, true, this.r, this.s, this.w, this.x, this.y, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q);
    }
}

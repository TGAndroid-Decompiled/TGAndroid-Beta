package defpackage;

import android.net.Uri;
import org.telegram.tgnet.TLRPC;
public final class z48 {
    public final int a;
    public final long b;
    public final boolean c;
    public final String d;
    public final TLRPC.User e;
    public final TLRPC.Chat f;
    public final r38 g;
    public final long h;
    public final String i;
    public final long[] j;
    public final int k;
    public final Uri l;
    public final byte m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final byte q;
    public final c58 r;

    public z48(c58 c58Var, int i, long j, boolean z, String str, TLRPC.User user, TLRPC.Chat chat, r38 r38Var, long j2, String str2, long[] jArr, int i2, Uri uri, int i3, boolean z2, boolean z3, boolean z4, int i4) {
        this.r = c58Var;
        this.h = j2;
        this.i = str2;
        this.j = jArr;
        this.k = i2;
        this.l = uri;
        this.m = i3;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = i4;
        this.a = i;
        this.d = str;
        this.e = user;
        this.f = chat;
        this.g = r38Var;
        this.b = j;
        this.c = z;
    }

    public final void a() {
        r38 r38Var = this.g;
        boolean z = a41.a;
        int i = this.a;
        if (z) {
            StringBuilder l = ayb.l(i, "show dialog notification with id ", " ");
            l.append(this.b);
            l.append(" user=");
            l.append(this.e);
            l.append(" chat=");
            l.append(this.f);
            mk4.l(l.toString());
        }
        try {
            c58.p0.e(null, i, r38Var.b());
        } catch (SecurityException e) {
            mk4.g(e, true);
            this.r.P(r38Var, this.b, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }
    }
}

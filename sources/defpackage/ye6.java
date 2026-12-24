package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ye6 implements Runnable {
    public final byte a;
    public final ze6 b;
    public final k5 c;
    public final long d;
    public final e e;

    public ye6(ze6 ze6Var, k5 k5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = ze6Var;
        this.c = k5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new ye6(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                k5 k5Var = this.c;
                int i = k5Var.a;
                pq7 v1 = pq7.v1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                fh2 h1 = v1.h1(j2, false, null);
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(j2));
                pq7.v1(i).m1(j);
                d8d.l(N0, null, false, Boolean.valueOf((h1 == null || !h1.b.rtmp_stream) ? true : true), this.b.h, this.e, k5Var);
                return;
        }
    }
}

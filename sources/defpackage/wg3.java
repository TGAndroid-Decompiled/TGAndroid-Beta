package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
public final class wg3 {
    public final Context a;
    public final dw2 b;
    public final unc c;
    public final cyf d;
    public final yj3 e;
    public final tg3 f;
    public final zq9 g;
    public final r39 h;
    public final rq2 i;
    public final h1c j;
    public final LogSessionId k;
    public final boolean l;
    public final ei3 m;
    public final String n;
    public final ye4 o = new ye4();
    public final n4a p = new n4a(this, (byte) 29);
    public coc q;

    public wg3(Context context, dw2 dw2Var, unc uncVar, cyf cyfVar, yj3 yj3Var, tg3 tg3Var, zq9 zq9Var, r39 r39Var, rq2 rq2Var, h1c h1cVar, LogSessionId logSessionId, boolean z, ei3 ei3Var, String str) {
        this.a = context;
        this.b = dw2Var;
        this.c = uncVar;
        this.d = cyfVar;
        this.e = yj3Var;
        this.f = tg3Var;
        this.g = zq9Var;
        this.h = r39Var;
        this.i = rq2Var;
        this.j = h1cVar;
        this.k = logSessionId;
        this.m = ei3Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        coc cocVar = this.q;
        if (cocVar != null) {
            synchronized (cocVar.s) {
                if (!cocVar.B) {
                    cocVar.e();
                    cocVar.i.d(null, 4, 1, 0).b();
                    cocVar.o.b();
                    cocVar.o.d();
                    RuntimeException runtimeException = cocVar.y;
                    if (runtimeException == null) {
                        return;
                    }
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(z50 z50Var) {
        int i;
        coc cocVar = this.q;
        if (cocVar == null) {
            return 0;
        }
        synchronized (cocVar.q) {
            i = cocVar.z;
            if (i == 2) {
                z50Var.a = cocVar.A;
            }
        }
        return i;
    }
}

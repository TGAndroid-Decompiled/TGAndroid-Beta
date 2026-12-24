package defpackage;

import android.os.Handler;
public final class w4a implements Runnable {
    public final byte a;
    public final d5a b;
    public final f5a c;

    public w4a(d5a d5aVar, f5a f5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
        this.c = f5aVar;
    }

    @Override
    public final void run() {
        v5a v5aVar;
        switch (this.a) {
            case 0:
                d5a d5aVar = this.b;
                f5a f5aVar = this.c;
                d5aVar.getClass();
                w4a w4aVar = new w4a(d5aVar, f5aVar, (byte) 3);
                Handler handler = d5aVar.n;
                if (handler != null) {
                    handler.post(w4aVar);
                    return;
                }
                return;
            case 1:
                d5a d5aVar2 = this.b;
                f5a f5aVar2 = this.c;
                d5aVar2.getClass();
                w4a w4aVar2 = new w4a(d5aVar2, f5aVar2, (byte) 2);
                Handler handler2 = d5aVar2.n;
                if (handler2 != null) {
                    handler2.post(w4aVar2);
                    return;
                }
                return;
            case 2:
                d5a d5aVar3 = this.b;
                f5a f5aVar3 = this.c;
                if (d5aVar3.V && !d5aVar3.Z && d5aVar3.w == f5aVar3) {
                    d5aVar3.f();
                    if (d5aVar3.i0 == 0) {
                        d5aVar3.i0 = f5aVar3.f;
                    }
                    g5a g5aVar = d5aVar3.j;
                    g5aVar.b("common A/V start completed: segmentElapsedMs=" + d5a.y(d5aVar3.F0));
                    f7a f7aVar = (f7a) d5aVar3.k.b;
                    f7aVar.i.post(new r6a(f7aVar, (byte) 2));
                    return;
                }
                return;
            default:
                d5a d5aVar4 = this.b;
                f5a f5aVar4 = this.c;
                if (d5aVar4.V && !d5aVar4.Z && d5aVar4.w == f5aVar4 && d5aVar4.z != null && (v5aVar = d5aVar4.v) != null) {
                    try {
                        long j = f5aVar4.G;
                        if (j > 0) {
                            v5aVar.z = j;
                            v5aVar.t0 = -1L;
                            v5aVar.u0 = 0L;
                            v5aVar.v0 = -1L;
                            v5aVar.A = Long.MAX_VALUE;
                            v5aVar.Y0 = true;
                            g5a g5aVar2 = d5aVar4.j;
                            g5aVar2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + d5a.y(d5aVar4.F0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        d5aVar4.f();
                        d5aVar4.P(e);
                        return;
                    }
                }
                return;
        }
    }
}

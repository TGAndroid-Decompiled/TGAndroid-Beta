package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class xo5 implements Runnable {
    public final byte a;
    public final yo5 b;
    public final long c;
    public final long d;

    public xo5(yo5 yo5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yo5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yo5 yo5Var = this.b;
                ConcurrentHashMap concurrentHashMap = yo5Var.h.u;
                String str = yo5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                hm.c3(new xo5(yo5Var, j, j2, (byte) 1));
                return;
            default:
                ro5 ro5Var = this.b.a;
                op7.f(ro5Var.o).k(142, ro5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}

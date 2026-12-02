package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class wq5 implements Runnable {
    public final byte a;
    public final xq5 b;
    public final long c;
    public final long d;

    public wq5(xq5 xq5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = xq5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xq5 xq5Var = this.b;
                ConcurrentHashMap concurrentHashMap = xq5Var.h.u;
                String str = xq5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                ol.d3(new wq5(xq5Var, j, j2, (byte) 1));
                return;
            default:
                qq5 qq5Var = this.b.a;
                es7.f(qq5Var.o).k(142, qq5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}

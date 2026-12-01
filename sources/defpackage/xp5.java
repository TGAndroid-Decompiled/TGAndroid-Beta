package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class xp5 implements Runnable {
    public final byte a;
    public final yp5 b;
    public final long c;
    public final long d;

    public xp5(yp5 yp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yp5 yp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = yp5Var.i.u;
                String str = yp5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new xp5(yp5Var, j, j2, (byte) 1));
                return;
            default:
                yp5 yp5Var2 = this.b;
                or7.f(yp5Var2.h).k(142, yp5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}

package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class yp5 implements Runnable {
    public final byte a;
    public final zp5 b;
    public final long c;
    public final long d;

    public yp5(zp5 zp5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = zp5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zp5 zp5Var = this.b;
                ConcurrentHashMap concurrentHashMap = zp5Var.i.u;
                String str = zp5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new yp5(zp5Var, j, j2, (byte) 1));
                return;
            default:
                zp5 zp5Var2 = this.b;
                nr7.f(zp5Var2.h).k(142, zp5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}

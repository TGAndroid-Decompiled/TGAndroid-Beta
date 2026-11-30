package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class xn5 implements Runnable {
    public final byte a;
    public final yn5 b;
    public final long c;
    public final long d;

    public xn5(yn5 yn5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = yn5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yn5 yn5Var = this.b;
                ConcurrentHashMap concurrentHashMap = yn5Var.i.u;
                String str = yn5Var.a;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                gl.d3(new xn5(yn5Var, j, j2, (byte) 1));
                return;
            default:
                yn5 yn5Var2 = this.b;
                ep7.f(yn5Var2.h).k(142, yn5Var2.a, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}

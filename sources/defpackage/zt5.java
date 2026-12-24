package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
public final class zt5 implements Runnable {
    public final byte a;
    public final au5 b;
    public final long c;
    public final long d;

    public zt5(au5 au5Var, long j, long j2, byte b) {
        this.a = b;
        this.b = au5Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                au5 au5Var = this.b;
                ConcurrentHashMap concurrentHashMap = au5Var.h.u;
                String str = au5Var.a.e;
                long j = this.c;
                long j2 = this.d;
                concurrentHashMap.put(str, new long[]{j, j2});
                bm.g3(new zt5(au5Var, j, j2, (byte) 1));
                return;
            default:
                tt5 tt5Var = this.b.a;
                xw7.f(tt5Var.o).k(144, tt5Var.e, Long.valueOf(this.c), Long.valueOf(this.d));
                return;
        }
    }
}

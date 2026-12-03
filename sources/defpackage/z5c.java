package defpackage;
public final class z5c implements Runnable {
    public final byte a;
    public final k6c b;

    public z5c(k6c k6cVar, byte b) {
        this.a = b;
        this.b = k6cVar;
    }

    @Override
    public final void run() {
        u86 u86Var;
        byte b = this.a;
        k6c k6cVar = this.b;
        switch (b) {
            case 0:
                k6cVar.P = null;
                k6cVar.j();
                return;
            default:
                long j = k6cVar.b;
                if (!k6cVar.d && k6cVar.y > 0.0f && (u86Var = (u86) k6cVar.r.getLayoutManager()) != null && u86Var.M0() >= k6cVar.s.c.size() - 3) {
                    if (k6cVar.i()) {
                        k6cVar.j();
                        return;
                    }
                    p4c p4cVar = yg7.s1(k6cVar.a).h4;
                    long j2 = -j;
                    if (!p4cVar.e(j2)) {
                        p4cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

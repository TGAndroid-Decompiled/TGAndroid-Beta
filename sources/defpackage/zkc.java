package defpackage;
public final class zkc implements Runnable {
    public final byte a;
    public final jlc b;

    public zkc(jlc jlcVar, byte b) {
        this.a = b;
        this.b = jlcVar;
    }

    @Override
    public final void run() {
        di6 di6Var;
        byte b = this.a;
        jlc jlcVar = this.b;
        switch (b) {
            case 0:
                jlcVar.S = null;
                jlcVar.j();
                return;
            default:
                long j = jlcVar.b;
                if (!jlcVar.d && jlcVar.y > 0.0f && (di6Var = (di6) jlcVar.r.getLayoutManager()) != null && di6Var.M0() >= jlcVar.s.c.size() - 3) {
                    if (jlcVar.i()) {
                        jlcVar.j();
                        return;
                    }
                    qjc qjcVar = pq7.v1(jlcVar.a).m4;
                    long j2 = -j;
                    if (!qjcVar.f(j2)) {
                        qjcVar.p(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

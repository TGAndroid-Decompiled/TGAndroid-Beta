package defpackage;
public final class wwc implements Runnable {
    public final byte a;
    public final pyc b;

    public wwc(pyc pycVar, byte b) {
        this.a = b;
        this.b = pycVar;
    }

    @Override
    public final void run() {
        boolean z;
        q65 q65Var;
        q65 q65Var2;
        byte b = this.a;
        pyc pycVar = this.b;
        switch (b) {
            case 0:
                pycVar.presentFragment(new c1d());
                return;
            case 1:
                pycVar.presentFragment(new cpb());
                return;
            case 2:
                pycVar.A0();
                return;
            case 3:
                pycVar.B0();
                return;
            case 4:
                pycVar.K0(false);
                return;
            case 5:
                pycVar.l1();
                return;
            case 6:
                t0d t0dVar = pycVar.p0;
                if (t0dVar != null && (q65Var = pycVar.M0) != null) {
                    t0dVar.a0(q65Var);
                }
                q65 q65Var3 = pycVar.M0;
                if (q65Var3 != null && !q65Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (pycVar.l0 != z) {
                    pycVar.R0(z);
                }
                if (z && pycVar.N0) {
                    h1d h1dVar = pycVar.o0;
                    if (h1dVar != null) {
                        h1dVar.b(false);
                    }
                    if (!pycVar.l0) {
                        pycVar.N0 = true;
                    } else {
                        pycVar.N0 = false;
                        pycVar.k0 = 1;
                        is1 is1Var = pycVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    }
                }
                wa waVar = pycVar.a;
                if (waVar != null && waVar.g3 != null) {
                    pycVar.f1(true);
                    return;
                }
                return;
            case 7:
                pycVar.i0(false);
                return;
            case 8:
                pycVar.I0();
                return;
            case 9:
                fhc fhcVar = pycVar.z0[1];
                if (pycVar.k0 == 1 && fhcVar != null && fhcVar.H && (q65Var2 = pycVar.M0) != null && !q65Var2.i && !q65Var2.g && q65Var2.m == null && fhcVar.f3.M0() >= fhcVar.g3.E.size() - 3) {
                    pycVar.M0.e();
                    return;
                }
                return;
            case 10:
                pycVar.K0(true);
                return;
            case 11:
                pycVar.K0(false);
                return;
            case 12:
                pycVar.K0(false);
                return;
            case 13:
                if (pycVar.S.isAttachedToWindow()) {
                    if (!pycVar.a.canScrollVertically(-1)) {
                        pycVar.a.f3.g1(0, 0);
                    }
                    pycVar.S.requestLayout();
                    return;
                }
                return;
            case 14:
                pycVar.V0 = null;
                return;
            case 15:
                pycVar.j0();
                return;
            case 16:
                pycVar.b1();
                return;
            case 17:
                c41.b0(pycVar).N(ag6.M0(2131745533, null), ag6.M0(2131751062, null)).j();
                return;
            case 18:
                pycVar.S.post(new wwc(pycVar, (byte) 13));
                return;
            default:
                pycVar.z0();
                return;
        }
    }
}

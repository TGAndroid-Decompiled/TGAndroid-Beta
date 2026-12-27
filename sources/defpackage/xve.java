package defpackage;
public final class xve implements Runnable {
    public final byte a;
    public final pxe b;

    public xve(pxe pxeVar, byte b) {
        this.a = b;
        this.b = pxeVar;
    }

    @Override
    public final void run() {
        boolean z;
        me5 me5Var;
        me5 me5Var2;
        byte b = this.a;
        pxe pxeVar = this.b;
        switch (b) {
            case 0:
                pxeVar.presentFragment(new f0f());
                return;
            case 1:
                pxeVar.presentFragment(new ild());
                return;
            case 2:
                pxeVar.I0();
                return;
            case 3:
                pxeVar.J0();
                return;
            case 4:
                pxeVar.U0(false);
                return;
            case 5:
                pxeVar.w1();
                return;
            case 6:
                uze uzeVar = pxeVar.s0;
                if (uzeVar != null && (me5Var = pxeVar.P0) != null) {
                    uzeVar.a0(me5Var);
                }
                me5 me5Var3 = pxeVar.P0;
                if (me5Var3 != null && !me5Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (pxeVar.o0 != z) {
                    pxeVar.b1(z);
                }
                if (z && pxeVar.Q0) {
                    k0f k0fVar = pxeVar.r0;
                    if (k0fVar != null) {
                        k0fVar.b(false);
                    }
                    if (!pxeVar.o0) {
                        pxeVar.Q0 = true;
                    } else {
                        pxeVar.Q0 = false;
                        pxeVar.n0 = 1;
                        zt1 zt1Var = pxeVar.A0;
                        if (zt1Var != null) {
                            zt1Var.setPosition(1);
                        }
                    }
                }
                za zaVar = pxeVar.a;
                if (zaVar != null && zaVar.j3 != null) {
                    pxeVar.q1(true);
                    return;
                }
                return;
            case 7:
                pxeVar.q0(false);
                return;
            case 8:
                pxeVar.S0();
                return;
            case 9:
                cee ceeVar = pxeVar.C0[1];
                if (pxeVar.n0 == 1 && ceeVar != null && ceeVar.K && (me5Var2 = pxeVar.P0) != null && !me5Var2.i && !me5Var2.g && me5Var2.m == null && ceeVar.i3.M0() >= ceeVar.j3.H.size() - 3) {
                    pxeVar.P0.f();
                    return;
                }
                return;
            case 10:
                pxeVar.U0(true);
                return;
            case 11:
                pxeVar.U0(false);
                return;
            case 12:
                pxeVar.U0(false);
                return;
            case 13:
                if (pxeVar.V.isAttachedToWindow()) {
                    if (!pxeVar.a.canScrollVertically(-1)) {
                        pxeVar.a.i3.g1(0, 0);
                    }
                    pxeVar.V.requestLayout();
                    return;
                }
                return;
            case 14:
                pxeVar.Y0 = null;
                return;
            case 15:
                pxeVar.r0();
                return;
            case 16:
                pxeVar.m1();
                return;
            case 17:
                pxeVar.V.post(new xve(pxeVar, (byte) 13));
                return;
            case 18:
                x51.b0(pxeVar).N(qo6.M0(2131745423, null), qo6.M0(2131751028, null)).j();
                return;
            default:
                pxeVar.H0();
                return;
        }
    }
}

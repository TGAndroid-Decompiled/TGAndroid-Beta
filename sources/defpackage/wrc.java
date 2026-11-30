package defpackage;
public final class wrc implements Runnable {
    public final byte a;
    public final otc b;

    public wrc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override
    public final void run() {
        boolean z;
        u35 u35Var;
        u35 u35Var2;
        byte b = this.a;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                tvc tvcVar = otcVar.k0;
                if (tvcVar != null && (u35Var = otcVar.H0) != null) {
                    tvcVar.a0(u35Var);
                }
                u35 u35Var3 = otcVar.H0;
                if (u35Var3 != null && !u35Var3.a.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (otcVar.g0 != z) {
                    otcVar.N0(z);
                }
                if (z && otcVar.I0) {
                    hwc hwcVar = otcVar.j0;
                    if (hwcVar != null) {
                        hwcVar.b(false);
                    }
                    if (!otcVar.g0) {
                        otcVar.I0 = true;
                    } else {
                        otcVar.I0 = false;
                        otcVar.f0 = 1;
                        kr1 kr1Var = otcVar.s0;
                        if (kr1Var != null) {
                            kr1Var.setPosition(1);
                        }
                    }
                }
                va vaVar = otcVar.a;
                if (vaVar != null && vaVar.g3 != null) {
                    otcVar.a1(true);
                    return;
                }
                return;
            case 1:
                otcVar.g0(false);
                return;
            case 2:
                otcVar.F0();
                return;
            case 3:
                hcc hccVar = otcVar.u0[1];
                if (otcVar.f0 == 1 && hccVar != null && hccVar.H && (u35Var2 = otcVar.H0) != null && !u35Var2.i && !u35Var2.g && u35Var2.m == null && hccVar.f3.M0() >= hccVar.g3.E.size() - 3) {
                    otcVar.H0.e();
                    return;
                }
                return;
            case 4:
                if (otcVar.S.isAttachedToWindow()) {
                    if (!otcVar.a.canScrollVertically(-1)) {
                        otcVar.a.f3.g1(0, 0);
                    }
                    otcVar.S.requestLayout();
                    return;
                }
                return;
            case 5:
                otcVar.h0();
                return;
            case 6:
                otcVar.W0();
                return;
            case 7:
                otcVar.Q0 = null;
                return;
            case 8:
                otcVar.S.post(new wrc(otcVar, (byte) 4));
                return;
            case 9:
                e31.b0(otcVar).N(sc6.M0(2131745581, null), sc6.M0(2131751062, null)).j();
                return;
            case 10:
                otcVar.y0();
                return;
            case 11:
                otcVar.presentFragment(new cwc());
                return;
            default:
                otcVar.presentFragment(new ikb());
                return;
        }
    }
}

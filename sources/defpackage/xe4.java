package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class xe4 implements Runnable {
    public final byte a;
    public final hf4 b;

    public xe4(hf4 hf4Var, byte b) {
        this.a = b;
        this.b = hf4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                if (hf4Var.Y == 1 && !hf4Var.Z) {
                    hf4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (hf4Var.j) {
                    if (o21.a) {
                        cg4.b("debug_loading: " + hf4Var.L0.getName() + " pause operation, clear requests");
                    }
                    hf4Var.c(null, false, true);
                    return;
                }
                while (i3 < hf4Var.G0.size()) {
                    ConnectionsManager.getInstance(hf4Var.R).failNotRunningRequest(((gf4) hf4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (hf4Var.Y == 5) {
                    hf4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                hf4Var.F0.clear();
                return;
            case 4:
                hf4Var.j();
                xf4.H(hf4Var.R).e(null, null, null, null, null, hf4Var.r);
                return;
            case 5:
                hf4Var.h(0, false);
                return;
            case 6:
                hf4Var.q(-1);
                return;
            default:
                if (hf4Var.Y != 3 && hf4Var.Y != 2) {
                    hf4Var.Y = (byte) 5;
                    xe4 xe4Var = new xe4(hf4Var, (byte) 2);
                    cg4.b("cancelRequests with callback");
                    if (hf4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < hf4Var.G0.size(); i4++) {
                            gf4 gf4Var = (gf4) hf4Var.G0.get(i4);
                            if (gf4Var.a != 0) {
                                gf4Var.j = true;
                                gf4Var.l = new g33(gf4Var, iArr, xe4Var, (byte) 22);
                                iArr[0] = iArr[0] + 1;
                                cg4.b("cancelRequests cancel " + gf4Var.a + " with callback");
                                ConnectionsManager.getInstance(hf4Var.R).cancelRequest(gf4Var.a, true, new bf4(gf4Var, (byte) 1));
                                int i5 = gf4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + gf4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (hf4Var.j && !pt3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (hf4Var.u0) {
                                    i2 = hf4Var.y0;
                                } else {
                                    i2 = hf4Var.T;
                                }
                                ConnectionsManager.getInstance(hf4Var.R).discardConnection(i2, i6);
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

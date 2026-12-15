package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class we4 implements Runnable {
    public final byte a;
    public final gf4 b;

    public we4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                if (gf4Var.Y == 1 && !gf4Var.Z) {
                    gf4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (gf4Var.j) {
                    if (o21.a) {
                        bg4.b("debug_loading: " + gf4Var.L0.getName() + " pause operation, clear requests");
                    }
                    gf4Var.c(null, false, true);
                    return;
                }
                while (i3 < gf4Var.G0.size()) {
                    ConnectionsManager.getInstance(gf4Var.R).failNotRunningRequest(((ff4) gf4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (gf4Var.Y == 5) {
                    gf4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                gf4Var.F0.clear();
                return;
            case 4:
                gf4Var.j();
                wf4.H(gf4Var.R).e(null, null, null, null, null, gf4Var.r);
                return;
            case 5:
                gf4Var.h(0, false);
                return;
            case 6:
                gf4Var.q(-1);
                return;
            default:
                if (gf4Var.Y != 3 && gf4Var.Y != 2) {
                    gf4Var.Y = (byte) 5;
                    we4 we4Var = new we4(gf4Var, (byte) 2);
                    bg4.b("cancelRequests with callback");
                    if (gf4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < gf4Var.G0.size(); i4++) {
                            ff4 ff4Var = (ff4) gf4Var.G0.get(i4);
                            if (ff4Var.a != 0) {
                                ff4Var.j = true;
                                ff4Var.l = new g33(ff4Var, iArr, we4Var, (byte) 22);
                                iArr[0] = iArr[0] + 1;
                                bg4.b("cancelRequests cancel " + ff4Var.a + " with callback");
                                ConnectionsManager.getInstance(gf4Var.R).cancelRequest(ff4Var.a, true, new af4(ff4Var, (byte) 1));
                                int i5 = ff4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + ff4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (gf4Var.j && !ot3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (gf4Var.u0) {
                                    i2 = gf4Var.y0;
                                } else {
                                    i2 = gf4Var.T;
                                }
                                ConnectionsManager.getInstance(gf4Var.R).discardConnection(i2, i6);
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

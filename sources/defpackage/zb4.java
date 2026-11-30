package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class zb4 implements Runnable {
    public final byte a;
    public final jc4 b;

    public zb4(jc4 jc4Var, byte b) {
        this.a = b;
        this.b = jc4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                if (jc4Var.Y == 1 && !jc4Var.Z) {
                    jc4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (jc4Var.j) {
                    if (g11.a) {
                        ed4.b("debug_loading: " + jc4Var.L0.getName() + " pause operation, clear requests");
                    }
                    jc4Var.c(null, false, true);
                    return;
                }
                while (i3 < jc4Var.G0.size()) {
                    ConnectionsManager.getInstance(jc4Var.R).failNotRunningRequest(((ic4) jc4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (jc4Var.Y == 5) {
                    jc4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                jc4Var.F0.clear();
                return;
            case 4:
                jc4Var.j();
                zc4.H(jc4Var.R).e(null, null, null, null, null, jc4Var.r);
                return;
            case 5:
                jc4Var.h(0, false);
                return;
            case 6:
                jc4Var.q(-1);
                return;
            default:
                if (jc4Var.Y != 3 && jc4Var.Y != 2) {
                    jc4Var.Y = (byte) 5;
                    zb4 zb4Var = new zb4(jc4Var, (byte) 2);
                    ed4.b("cancelRequests with callback");
                    if (jc4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < jc4Var.G0.size(); i4++) {
                            ic4 ic4Var = (ic4) jc4Var.G0.get(i4);
                            if (ic4Var.a != 0) {
                                ic4Var.j = true;
                                ic4Var.l = new nv2(ic4Var, iArr, zb4Var, (byte) 25);
                                iArr[0] = iArr[0] + 1;
                                ed4.b("cancelRequests cancel " + ic4Var.a + " with callback");
                                ConnectionsManager.getInstance(jc4Var.R).cancelRequest(ic4Var.a, true, new dc4(ic4Var, (byte) 1));
                                int i5 = ic4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + ic4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (jc4Var.j && !cr3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (jc4Var.u0) {
                                    i2 = jc4Var.y0;
                                } else {
                                    i2 = jc4Var.T;
                                }
                                ConnectionsManager.getInstance(jc4Var.R).discardConnection(i2, i6);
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

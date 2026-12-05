package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class zd4 implements Runnable {
    public final byte a;
    public final je4 b;

    public zd4(je4 je4Var, byte b) {
        this.a = b;
        this.b = je4Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        int i3 = 0;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                if (je4Var.Y == 1 && !je4Var.Z) {
                    je4Var.q(-1);
                    return;
                }
                return;
            case 1:
                if (je4Var.j) {
                    if (e21.a) {
                        ef4.b("debug_loading: " + je4Var.L0.getName() + " pause operation, clear requests");
                    }
                    je4Var.c(null, false, true);
                    return;
                }
                while (i3 < je4Var.G0.size()) {
                    ConnectionsManager.getInstance(je4Var.R).failNotRunningRequest(((ie4) je4Var.G0.get(i3)).a);
                    i3++;
                }
                return;
            case 2:
                if (je4Var.Y == 5) {
                    je4Var.h(1, false);
                    return;
                }
                return;
            case 3:
                je4Var.F0.clear();
                return;
            case 4:
                je4Var.j();
                ze4.H(je4Var.R).e(null, null, null, null, null, je4Var.r);
                return;
            case 5:
                je4Var.h(0, false);
                return;
            case 6:
                je4Var.q(-1);
                return;
            default:
                if (je4Var.Y != 3 && je4Var.Y != 2) {
                    je4Var.Y = (byte) 5;
                    zd4 zd4Var = new zd4(je4Var, (byte) 2);
                    ef4.b("cancelRequests with callback");
                    if (je4Var.G0 != null) {
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[8];
                        for (int i4 = 0; i4 < je4Var.G0.size(); i4++) {
                            ie4 ie4Var = (ie4) je4Var.G0.get(i4);
                            if (ie4Var.a != 0) {
                                ie4Var.j = true;
                                ie4Var.l = new dx2(ie4Var, iArr, zd4Var, (byte) 24);
                                iArr[0] = iArr[0] + 1;
                                ef4.b("cancelRequests cancel " + ie4Var.a + " with callback");
                                ConnectionsManager.getInstance(je4Var.R).cancelRequest(ie4Var.a, true, new de4(ie4Var, (byte) 1));
                                int i5 = ie4Var.d >>> 16;
                                iArr2[i5] = iArr2[i5] + ie4Var.c;
                            }
                        }
                        while (i3 < 8) {
                            int i6 = (i3 << 16) | 2;
                            int i7 = iArr2[i3];
                            if (je4Var.j && !ss3.d()) {
                                i = 262144;
                            } else {
                                i = 1048576;
                            }
                            if (i7 > i) {
                                if (je4Var.u0) {
                                    i2 = je4Var.y0;
                                } else {
                                    i2 = je4Var.T;
                                }
                                ConnectionsManager.getInstance(je4Var.R).discardConnection(i2, i6);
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

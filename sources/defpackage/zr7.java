package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class zr7 implements Runnable {
    public final byte a;
    public final zs7 b;

    public zr7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override
    public final void run() {
        qad qadVar;
        int i;
        cp6 cp6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        vs7[] vs7VarArr;
        at7 ad;
        bt7[] bt7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.x0();
                return;
            case 1:
                zs7Var.S = null;
                zs7Var.s1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    qadVar = launchActivity.g1;
                } else {
                    qadVar = null;
                }
                if ((qadVar == null || qadVar.c <= 0) && zs7Var.P != (i = zs7Var.Q)) {
                    zs7Var.P = i;
                    zs7Var.Z1(false);
                    return;
                }
                return;
            case 3:
                zs7Var.S1();
                return;
            case 4:
                zs7Var.l1();
                return;
            case 5:
                zs7Var.e2();
                zs7Var.V1(0);
                zs7Var.b2(0, true);
                zs7Var.D1(0);
                zs7Var.B1(0);
                return;
            case 6:
                zs7Var.e2();
                zs7Var.V1(1);
                zs7Var.b2(1, true);
                zs7Var.D1(1);
                zs7Var.B1(1);
                return;
            case 7:
                zs7Var.getClass();
                zs7Var.showDialog(new ys8((e) zs7Var, 3, true));
                return;
            case 8:
                zs7Var.J0();
                return;
            case 9:
                vs7[] vs7VarArr2 = zs7Var.b;
                xd4 xd4Var = zs7Var.b0;
                nd4[] nd4VarArr = zs7Var.Z;
                if (zs7Var.getParentLayout() != null) {
                    cp6Var = null;
                    for (e eVar : zs7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof cp6) {
                            cp6Var = (cp6) eVar;
                        }
                    }
                } else {
                    cp6Var = null;
                }
                if (cp6Var != null && cp6Var.c0() == zs7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (od4.e(cp6Var) && !od4.b(zs7Var)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                xd4Var.c(z2, z3, z4, od4.l(zs7Var));
                if (!z && zs7Var.d0) {
                    xd4Var.b();
                }
                if (z && !zs7Var.d0) {
                    for (bt7 bt7Var : zs7Var.s0) {
                        if (bt7Var != null) {
                            bt7Var.h = false;
                        }
                    }
                }
                zs7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < nd4VarArr.length) {
                    if (z2 && od4.d(vs7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        bt7 g0 = zs7Var.g0(i2);
                        ?? r12 = vs7VarArr2[i2].g;
                        if (g0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof zb4) && childAt.getHeight() > 0) {
                                    zb4 zb4Var = (zb4) childAt;
                                    boolean z9 = z7;
                                    if (!zb4Var.P) {
                                        vs7VarArr = vs7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = zb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(g0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        vs7VarArr2 = vs7VarArr;
                                        z7 = true;
                                    }
                                }
                                vs7VarArr = vs7VarArr2;
                                vs7VarArr2 = vs7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    zs7Var.d2(i2);
                    nd4VarArr[i2].a.b(z5);
                    nd4VarArr[i2].a.c();
                    i2++;
                    vs7VarArr2 = vs7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                zr7 zr7Var = zs7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                bm.g3(zr7Var, j);
                return;
            case 10:
                vs7[] vs7VarArr3 = zs7Var.b;
                if (zs7Var.w0) {
                    zs7Var.w0 = false;
                    zs7Var.Y1(vs7VarArr3[0]);
                    zs7Var.Y1(vs7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                zs7Var.n1();
                return;
            case 12:
                zs7Var.m0(false);
                return;
            case 13:
                if (zs7Var.q0) {
                    zs7Var.q0 = false;
                    zs7Var.p0 = false;
                    zs7Var.Y1(zs7Var.b[0]);
                    return;
                }
                return;
            case 14:
                zs7Var.getClass();
                zs7Var.presentFragment(new xt7(new so4(zs7Var, (byte) 19)));
                return;
            case 15:
                zs7Var.l0(true);
                return;
            case 16:
                zs7Var.l0(false);
                return;
            case 17:
                vs7[] vs7VarArr4 = zs7Var.b;
                if (zs7Var.i0 != 0) {
                    zs7Var.i0 = (byte) 0;
                    zs7Var.Y1(vs7VarArr4[1]);
                    HashSet hashSet = zs7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(zs7Var.U1())) {
                            zs7Var.n0 = null;
                            return;
                        }
                        us7 us7Var = vs7VarArr4[1].g;
                        if (us7Var == null) {
                            zs7Var.n0 = null;
                            return;
                        }
                        us7Var.animate().cancel();
                        us7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(t63.g).withEndAction(new sk7(zs7Var, us7Var, (byte) 11)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                zs7Var.I.setVisibility(8);
                return;
        }
    }
}

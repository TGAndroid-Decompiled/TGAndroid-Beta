package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class zp7 implements Runnable {
    public final byte a;
    public final wq7 b;

    public zp7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    @Override
    public final void run() {
        b8d b8dVar;
        int i;
        en6 en6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        tq7[] tq7VarArr;
        xq7 ad;
        yq7[] yq7VarArr;
        byte b = this.a;
        boolean z6 = false;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.n0();
                return;
            case 1:
                wq7Var.S = null;
                wq7Var.S0(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    b8dVar = launchActivity.g1;
                } else {
                    b8dVar = null;
                }
                if ((b8dVar == null || b8dVar.c <= 0) && wq7Var.P != (i = wq7Var.Q)) {
                    wq7Var.P = i;
                    wq7Var.s1(false);
                    return;
                }
                return;
            case 3:
                wq7Var.O0();
                return;
            case 4:
                wq7Var.x1();
                wq7Var.p1(0);
                wq7Var.u1(0, true);
                wq7Var.b1(0);
                wq7Var.Z0(0);
                return;
            case 5:
                wq7Var.x1();
                wq7Var.p1(1);
                wq7Var.u1(1, true);
                wq7Var.b1(1);
                wq7Var.Z0(1);
                return;
            case 6:
                wq7Var.getClass();
                wq7Var.showDialog(new cq8((e) wq7Var, 3, true));
                return;
            case 7:
                tq7[] tq7VarArr2 = wq7Var.b;
                fd4 fd4Var = wq7Var.b0;
                uc4[] uc4VarArr = wq7Var.Z;
                if (wq7Var.getParentLayout() != null) {
                    en6Var = null;
                    for (e eVar : wq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof en6) {
                            en6Var = (en6) eVar;
                        }
                    }
                } else {
                    en6Var = null;
                }
                if (en6Var != null && en6Var.c0() == wq7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (vc4.e(en6Var) && !vc4.b(wq7Var)) {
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
                fd4Var.c(z2, z3, z4, vc4.l(wq7Var));
                if (!z && wq7Var.d0) {
                    fd4Var.b();
                }
                if (z && !wq7Var.d0) {
                    for (yq7 yq7Var : wq7Var.f0) {
                        if (yq7Var != null) {
                            yq7Var.h = false;
                        }
                    }
                }
                wq7Var.d0 = z;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < uc4VarArr.length) {
                    if (z2 && vc4.d(tq7VarArr2[i2].g)) {
                        z5 = true;
                    } else {
                        z5 = z6;
                    }
                    z7 |= z5;
                    if (z5) {
                        yq7 f0 = wq7Var.f0(i2);
                        ?? r12 = tq7VarArr2[i2].g;
                        if (f0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof rb4) && childAt.getHeight() > 0) {
                                    rb4 rb4Var = (rb4) childAt;
                                    if (!rb4Var.P) {
                                        tq7VarArr = tq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = rb4Var.getAd()) != null && !ad.k) {
                                            ad.k = true;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(f0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        tq7VarArr2 = tq7VarArr;
                                    }
                                }
                                tq7VarArr = tq7VarArr2;
                                tq7VarArr2 = tq7VarArr;
                            }
                        }
                    }
                    wq7Var.w1(i2);
                    uc4VarArr[i2].a.b(z5);
                    uc4VarArr[i2].a.c();
                    i2++;
                    tq7VarArr2 = tq7VarArr2;
                    z6 = false;
                }
                zp7 zp7Var = wq7Var.a0;
                if (!z7 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                ol.e3(zp7Var, j);
                return;
            default:
                wq7Var.I.setVisibility(8);
                return;
        }
    }
}

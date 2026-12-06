package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class yxb extends d6 {
    public final jyb a;

    public yxb(jyb jybVar) {
        this.a = jybVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        jyb jybVar = this.a;
        if (i == -1) {
            if (jybVar.R0(true)) {
                jybVar.P0(false);
            }
        } else if (i >= 1 && i <= 3) {
            jybVar.d1(i, true);
        } else if (i == 4) {
            if (jybVar.x) {
                svb.v1(false);
            }
            qvb qvbVar = jybVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = jybVar.Y0;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            qvbVar.o = str2;
            qvbVar.p = jybVar.n1;
            qvbVar.q = jybVar.G1;
            if (((int) qvbVar.j) == 0) {
                qvbVar.j = 4294967296L;
            }
            if (((int) qvbVar.k) == 0) {
                qvbVar.k = 4294967296L;
            }
            if (((int) qvbVar.l) == 0) {
                qvbVar.l = 4294967296L;
            }
            if (((int) qvbVar.m) == 0) {
                qvbVar.m = 4294967296L;
            }
            jybVar.b1();
            yt7.e().n(jybVar, yt7.j4);
            svb.z1(jybVar.g0, true, false, false, true, false);
            svb.o();
            yt7.e().k(yt7.y4, jybVar.g0, Boolean.valueOf(jybVar.h0), null, -1);
            jybVar.finishFragment();
        } else if (i == 5) {
            if (jybVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (jybVar.H1) {
                    sb.append("blur");
                }
                if (jybVar.G1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = jybVar.D1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) jybVar).currentAccount;
                    sb2.append(qh7.s1(i2).P2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = f10.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof k4d) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = jybVar.Y0;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    k4d k4dVar = new k4d(str, jybVar.b1, jybVar.d1, jybVar.e1, jybVar.f1, jybVar.j1, jybVar.n1, jybVar.G1);
                    k4dVar.g = tL_wallPaper2;
                    b = k4dVar.b();
                } else {
                    boolean z = j21.a;
                    return;
                }
                jybVar.showDialog(new wxb(this, jybVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (fma.R <= 3) {
                fma.R = 10;
                SharedPreferences.Editor edit = qh7.e1().edit();
                int i3 = fma.R + 1;
                fma.R = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean b2 = jybVar.r1.b();
            byb bybVar = jybVar.r1;
            if (bybVar != null) {
                if (!bybVar.h()) {
                    jybVar.l1();
                    return;
                }
                jybVar.r1.j(true);
                d99 d99Var = jybVar.P1;
                d99Var.h = true;
                if (b2) {
                    d99Var.L(0);
                } else {
                    d99Var.L(36);
                }
                jybVar.P1.start();
                if (jybVar.O1) {
                    byb bybVar2 = jybVar.r1;
                    float f = 0.0f;
                    if (bybVar2 != null && bybVar2.b()) {
                        jybVar.T1.setVisibility(0);
                        jybVar.T1.a(jybVar.p1);
                    } else {
                        jybVar.T1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = jybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        jybVar.R1.cancel();
                    }
                    float f2 = jybVar.q1;
                    if (jybVar.r1.b()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    jybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new dxb(this, (byte) 1));
                    jybVar.R1.addListener(new tcb(this, (byte) 7));
                    jybVar.R1.setDuration(250L);
                    jybVar.R1.setInterpolator(n63.f);
                    jybVar.R1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = jybVar.D1;
            if ((obj2 instanceof l4d) && (file = ((l4d) obj2).e) != null) {
                ct6 ct6Var = new ct6(0, file.getAbsolutePath(), 0, false, 0, 0);
                ct6Var.b = false;
                ct6Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(ct6Var);
                PhotoViewer.r0().T1(jybVar.getParentActivity(), null, null);
                PhotoViewer.r0().o1(arrayList, 0, 3, false, new xxb(this, ct6Var), null);
            }
        }
    }
}

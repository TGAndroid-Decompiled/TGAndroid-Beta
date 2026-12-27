package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class ytd extends d6 {
    public final jud a;

    public ytd(jud judVar) {
        this.a = judVar;
    }

    @Override
    public final void b(int i) {
        File file;
        String str;
        String b;
        int i2;
        String str2;
        jud judVar = this.a;
        if (i == -1) {
            if (judVar.Z0(true)) {
                judVar.X0(false);
            }
        } else if (i >= 1 && i <= 3) {
            judVar.l1(i, true);
        } else if (i == 4) {
            if (judVar.x) {
                ord.u1(false);
            }
            mrd mrdVar = judVar.w;
            TLRPC.TL_wallPaper tL_wallPaper = judVar.b1;
            if (tL_wallPaper != null) {
                str2 = tL_wallPaper.slug;
            } else {
                str2 = "";
            }
            mrdVar.o = str2;
            mrdVar.p = judVar.q1;
            mrdVar.q = judVar.J1;
            if (((int) mrdVar.j) == 0) {
                mrdVar.j = 4294967296L;
            }
            if (((int) mrdVar.k) == 0) {
                mrdVar.k = 4294967296L;
            }
            if (((int) mrdVar.l) == 0) {
                mrdVar.l = 4294967296L;
            }
            if (((int) mrdVar.m) == 0) {
                mrdVar.m = 4294967296L;
            }
            judVar.j1();
            e38.e().n(judVar, e38.n4);
            ord.y1(judVar.j0, true, false, false, true, false);
            ord.o();
            e38.e().k(e38.C4, judVar.j0, Boolean.valueOf(judVar.k0), null, -1);
            judVar.finishFragment();
        } else if (i == 5) {
            if (judVar.getParentActivity() != null) {
                StringBuilder sb = new StringBuilder();
                if (judVar.K1) {
                    sb.append("blur");
                }
                if (judVar.J1) {
                    if (sb.length() > 0) {
                        sb.append("+");
                    }
                    sb.append("motion");
                }
                Object obj = judVar.G1;
                if (obj instanceof TLRPC.TL_wallPaper) {
                    StringBuilder sb2 = new StringBuilder("https://");
                    i2 = ((e) judVar).currentAccount;
                    sb2.append(kq7.w1(i2).S2);
                    sb2.append("/bg/");
                    sb2.append(((TLRPC.TL_wallPaper) obj).slug);
                    b = sb2.toString();
                    if (sb.length() > 0) {
                        StringBuilder l = w50.l(b, "?mode=");
                        l.append(sb.toString());
                        b = l.toString();
                    }
                } else if (obj instanceof g3f) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = judVar.b1;
                    if (tL_wallPaper2 != null) {
                        str = tL_wallPaper2.slug;
                    } else {
                        str = "c";
                    }
                    g3f g3fVar = new g3f(str, judVar.e1, judVar.g1, judVar.h1, judVar.i1, judVar.m1, judVar.q1, judVar.J1);
                    g3fVar.g = tL_wallPaper2;
                    b = g3fVar.b();
                } else {
                    boolean z = a41.a;
                    return;
                }
                judVar.showDialog(new wtd(this, judVar.getParentActivity(), b, b));
            }
        } else if (i == 6) {
            if (pxa.Q <= 3) {
                pxa.Q = 10;
                SharedPreferences.Editor edit = kq7.g1().edit();
                int i3 = pxa.Q + 1;
                pxa.Q = i3;
                edit.putInt("dayNightWallpaperSwitchHint", i3);
                edit.apply();
            }
            boolean a = judVar.u1.a();
            bud budVar = judVar.u1;
            if (budVar != null) {
                if (!budVar.c0()) {
                    judVar.t1();
                    return;
                }
                judVar.u1.N0(true);
                qj9 qj9Var = judVar.S1;
                qj9Var.h = true;
                if (a) {
                    qj9Var.L(0);
                } else {
                    qj9Var.L(36);
                }
                judVar.S1.start();
                if (judVar.R1) {
                    bud budVar2 = judVar.u1;
                    float f = 0.0f;
                    if (budVar2 != null && budVar2.a()) {
                        judVar.W1.setVisibility(0);
                        judVar.W1.a(judVar.s1);
                    } else {
                        judVar.W1.a(0.0f);
                    }
                    ValueAnimator valueAnimator = judVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        judVar.U1.cancel();
                    }
                    float f2 = judVar.t1;
                    if (judVar.u1.a()) {
                        f = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    judVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new yrb(this, (byte) 8));
                    judVar.U1.addListener(new wcb(this, (byte) 14));
                    judVar.U1.setDuration(250L);
                    judVar.U1.setInterpolator(d93.f);
                    judVar.U1.start();
                }
            }
        } else if (i == 7) {
            Object obj2 = judVar.G1;
            if ((obj2 instanceof h3f) && (file = ((h3f) obj2).e) != null) {
                t17 t17Var = new t17(0, file.getAbsolutePath(), 0, false, 0, 0);
                t17Var.b = false;
                t17Var.c = null;
                ArrayList arrayList = new ArrayList();
                arrayList.add(t17Var);
                PhotoViewer.s0().U1(judVar.getParentActivity(), null, null);
                PhotoViewer.s0().p1(arrayList, 0, 3, false, new xtd(this, t17Var), null);
            }
        }
    }
}

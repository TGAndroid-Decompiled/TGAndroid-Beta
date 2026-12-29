package defpackage;

import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.s;
import org.telegram.ui.w;
import org.telegram.ui.y;
public final class zh8 implements Runnable {
    public final byte a;
    public final Object b;

    public zh8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        ts1 ts1Var;
        int i;
        boolean z;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ei8) obj).a.invalidate();
                return;
            case 1:
                mk4 mk4Var = ((yi8) obj).c.p0;
                if (mk4Var != null) {
                    mk4Var.b(false, true, false);
                    return;
                }
                return;
            case 2:
                aj8 aj8Var = (aj8) obj;
                aj8Var.r = false;
                aj8Var.invalidate();
                return;
            case 3:
                kj8 kj8Var = (kj8) ((co0) obj).c;
                kj8Var.o0(kj8Var.T.getSearchField());
                return;
            case 4:
                ((fj8) obj).d0.P.f();
                return;
            case 5:
                ((bn8) obj).invalidate();
                return;
            case 6:
                l01 l01Var = (l01) obj;
                PhotoViewer photoViewer = (PhotoViewer) l01Var.e;
                long j = l01Var.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = l01Var.c;
                    photoViewer.l8 = j2;
                    if (photoViewer.k8 != j2) {
                        photoViewer.k8 = -1L;
                    }
                }
                l01Var.d = null;
                return;
            case 7:
                PhotoViewer photoViewer2 = (PhotoViewer) ((bj3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        nm.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    return;
                }
                return;
            case 8:
                yv1 yv1Var = ((vl8) obj).V2.n4;
                if (yv1Var != null && (ts1Var = yv1Var.e0) != null) {
                    ts1Var.u1();
                    return;
                }
                return;
            case 9:
                PhotoViewer photoViewer3 = (PhotoViewer) ((wa8) ((my7) obj).b).c;
                photoViewer3.K2 = false;
                yff yffVar = photoViewer3.J2;
                if (yffVar != null) {
                    yffVar.g0();
                }
                photoViewer3.L2 = null;
                return;
            case 10:
                PhotoViewer photoViewer4 = ((vk8) obj).a;
                photoViewer4.K2 = false;
                yff yffVar2 = photoViewer4.J2;
                if (yffVar2 != null) {
                    yffVar2.g0();
                }
                photoViewer4.L2 = null;
                return;
            case 11:
                PhotoViewer photoViewer5 = ((s) ((my7) obj).b).r;
                photoViewer5.y7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                return;
            case 12:
                PhotoViewer photoViewer6 = ((yl8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    return;
                }
                return;
            case 13:
                ((xm8) obj).y.e(true);
                return;
            case 14:
                ((an8) obj).d = true;
                return;
            case 15:
                w wVar = (w) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = nu8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = wVar.a;
                if (!photoViewer7.s) {
                    i = nm.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) wVar.a.S0.getLayoutParams();
                int E2 = nu8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = wVar.a;
                if (!photoViewer8.s) {
                    i2 = nm.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 16:
                ((mn8) obj).h = null;
                return;
            case 17:
                mn8 mn8Var = (mn8) ((ey3) obj).c;
                mn8Var.d.p0(mn8Var.e, false);
                return;
            case 18:
                pm8 pm8Var = (pm8) obj;
                if (pm8Var.y) {
                    pm8Var.g("pollPosition();");
                }
                if (pm8Var.K) {
                    nm.i3(pm8Var.P, 500L);
                    return;
                }
                return;
            case 19:
                xe3 xe3Var = (xe3) obj;
                ArrayList arrayList = (ArrayList) xe3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    po8 po8Var = (po8) arrayList.get(i5);
                    pq4 pq4Var = po8Var.e;
                    if (pq4Var != null && po8Var.c == 1 && pq4Var.i && !pq4Var.O) {
                        if (!pq4Var.d && pq4Var.b.u() && Settings.canDrawOverlays(pq4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != pq4Var.h) {
                            pq4Var.m();
                            pq4Var.a();
                        }
                    }
                }
                xe3Var.d();
                return;
            case 20:
                ((mo8) obj).U();
                return;
            case 21:
                po8 po8Var2 = (po8) obj;
                if (po8Var2.c == 1) {
                    po8Var2.a.Y();
                    return;
                }
                return;
            case 22:
                ((bq8) obj).u--;
                return;
            case 23:
                ((tq8) obj).f();
                return;
            case 24:
                nm.J3(((br8) obj).a);
                return;
            case 25:
                ((dv8) ((av8) obj).c).z0();
                return;
            case 26:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                premiumPreviewFragment.showDialog(new nk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                return;
            case 27:
                jw8 jw8Var = (jw8) obj;
                int size = 1073741823 - (1073741823 % jw8Var.i3.size());
                xb6 xb6Var = jw8Var.j3;
                jw8Var.w3 = size;
                xb6Var.g1(size, (jw8Var.getMeasuredHeight() - jw8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                jw8Var.I1(null, false);
                return;
            case 28:
                ((hlb) obj).r();
                return;
            default:
                ty8 ty8Var = (ty8) obj;
                ja6 ja6Var = ty8Var.f;
                if (ty8Var.b == 0) {
                    ty8Var.c = true;
                    ja6Var.e(x96.ON_PAUSE);
                }
                if (ty8Var.a == 0 && ty8Var.c) {
                    ja6Var.e(x96.ON_STOP);
                    ty8Var.d = true;
                    return;
                }
                return;
        }
    }
}

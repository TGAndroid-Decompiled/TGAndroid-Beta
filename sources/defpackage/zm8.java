package defpackage;

import android.graphics.RectF;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
import org.telegram.ui.z;
public final class zm8 implements Runnable {
    public final byte a;
    public final Object b;

    public zm8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = ((gm8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    return;
                }
                return;
            case 1:
                ((hn8) obj).y.e(true);
                return;
            case 2:
                ((ln8) obj).d = true;
                return;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = vu8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer2 = zVar.a;
                if (!photoViewer2.s) {
                    i = bm.m;
                } else {
                    i = 0;
                }
                int i3 = E + i;
                if (i3 != layoutParams.topMargin) {
                    layoutParams.topMargin = i3;
                    photoViewer2.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = vu8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer3 = zVar.a;
                if (!photoViewer3.s) {
                    i2 = bm.m;
                }
                int i4 = E2 + i2;
                if (layoutParams2.topMargin != i4) {
                    layoutParams2.topMargin = i4;
                    photoViewer3.P0.setLayoutParams(layoutParams2);
                    return;
                }
                return;
            case 4:
                ((xn8) obj).h = null;
                return;
            case 5:
                xn8 xn8Var = (xn8) ((xq4) obj).c;
                xn8Var.d.p0(xn8Var.e, false);
                return;
            case 6:
                ym8 ym8Var = (ym8) obj;
                if (ym8Var.y) {
                    ym8Var.h("pollPosition();");
                }
                if (ym8Var.H) {
                    bm.h3(ym8Var.M, 500L);
                    return;
                }
                return;
            case 7:
                xe3 xe3Var = (xe3) obj;
                ArrayList arrayList = (ArrayList) xe3Var.c;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    zo8 zo8Var = (zo8) arrayList.get(i5);
                    tp4 tp4Var = zo8Var.e;
                    if (tp4Var != null && zo8Var.c == 1 && tp4Var.h && !tp4Var.N) {
                        if (!tp4Var.d && tp4Var.b.C() && Settings.canDrawOverlays(tp4Var.c)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != tp4Var.g) {
                            tp4Var.m();
                            tp4Var.a();
                        }
                    }
                }
                xe3Var.d();
                return;
            case 8:
                ((wo8) obj).g0();
                return;
            case 9:
                zo8 zo8Var2 = (zo8) obj;
                if (zo8Var2.c == 1) {
                    zo8Var2.a.k0();
                    return;
                }
                return;
            case 10:
                ((kq8) obj).m--;
                return;
            case 11:
                ((cr8) obj).f();
                return;
            case 12:
                bm.I3(((kr8) obj).a);
                return;
            case 13:
                ((lv8) ((iv8) obj).c).z0();
                return;
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new uk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                return;
            case 15:
                tw8 tw8Var = (tw8) obj;
                int size = 1073741823 - (1073741823 % tw8Var.f3.size());
                cc6 cc6Var = tw8Var.g3;
                tw8Var.t3 = size;
                cc6Var.g1(size, (tw8Var.getMeasuredHeight() - tw8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                tw8Var.H1(null, false);
                return;
            case 16:
                ((nnb) obj).r();
                return;
            case 17:
                dz8 dz8Var = (dz8) obj;
                oa6 oa6Var = dz8Var.f;
                if (dz8Var.b == 0) {
                    dz8Var.c = true;
                    oa6Var.e(ca6.ON_PAUSE);
                }
                if (dz8Var.a == 0 && dz8Var.c) {
                    oa6Var.e(ca6.ON_STOP);
                    dz8Var.d = true;
                    return;
                }
                return;
            case 18:
                RectF rectF = ProfileActivity.g7;
                ((pz8) obj).a(0);
                return;
            case 19:
                o09 o09Var = (o09) obj;
                o09Var.Z0(o09Var.getTabProgress());
                return;
            case 20:
                r09 r09Var = (r09) obj;
                r09Var.G.getNotificationCenter().j(r09Var.F);
                return;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) ((k9a) obj).c;
                if (profileActivity.u5 != 1.0f) {
                    a19 a19Var = profileActivity.o0;
                    while (a19Var.E0.k(i2) != a19Var.getRealCount() - 1) {
                        i2++;
                    }
                    a19Var.x(i2, true);
                    return;
                }
                return;
            case 22:
                ProfileActivity profileActivity2 = ((t19) obj).b;
                RectF rectF2 = ProfileActivity.g7;
                profileActivity2.getMessagesController().u5(profileActivity2.e1, 0, true, new xq2(profileActivity2, true, (byte) 1));
                return;
            case 23:
                ((q29) obj).c();
                return;
            case 24:
                ((g39) obj).a();
                return;
            case 25:
                d39 d39Var = (d39) obj;
                d39Var.f.add(d39Var.c);
                d39Var.a();
                return;
            case 26:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                return;
            case 27:
                ((c69) obj).invalidate();
                return;
            case 28:
                d69 d69Var = (d69) obj;
                if (d69Var.getParent() instanceof bi9) {
                    ((bi9) d69Var.getParent()).getOnItemClickListener().e(RecyclerView.U(d69Var), d69Var);
                    return;
                } else {
                    d69Var.callOnClick();
                    return;
                }
            default:
                ((nhb) obj).f();
                return;
        }
    }
}

package defpackage;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.webrtc.VideoSource;
public final class x78 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public x78(nu8 nu8Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = nu8Var;
        this.b = z;
    }

    @Override
    public final void run() {
        int i;
        String str;
        float f;
        String str2;
        int i2;
        CheckBoxBase checkBoxBase;
        CheckBoxBase[] checkBoxBaseArr;
        CheckBoxBase checkBoxBase2;
        byte b = this.a;
        int i3 = 8;
        int i4 = 0;
        boolean z = false;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((z78) obj).e.q0.J.E(1 - (z2 ? 1 : 0));
                return;
            case 1:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (!z2) {
                    photoViewer.W0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj).Y3(z2, true);
                return;
            case 3:
                FrameLayout frameLayout = (FrameLayout) obj;
                if (z2) {
                    i4 = 4;
                }
                frameLayout.setVisibility(i4);
                return;
            case 4:
                Activity parentActivity = ((lw8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746423;
                } else {
                    i = 2131746425;
                }
                y01.u(parentActivity, ue6.M0(i, null));
                return;
            case 5:
                so9 so9Var = (so9) obj;
                wp9 wp9Var = so9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = so9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = wp9Var.Q;
                if (view != null) {
                    so9Var.r.a = view;
                }
                so9Var.r.f(-1, z3, true);
                View view2 = wp9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                dr9 dr9Var = (dr9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                dr9Var.r0(str, false);
                return;
            case 7:
                fs9 fs9Var = (fs9) obj;
                fs9Var.O = z2;
                fs9Var.P = fs9Var.E();
                fs9Var.Q = 0;
                fs9Var.R = 0;
                fs9Var.j.b("torch requested: enabled=" + z2 + ", available=" + fs9Var.E() + ", cameraId=" + fs9Var.o + ", facing=" + fs9Var.F);
                fs9Var.a();
                return;
            case 8:
                tv9 tv9Var = (tv9) obj;
                uv9 uv9Var = tv9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                uv9Var.X = f;
                tv9Var.L = true;
                tv9Var.requestLayout();
                return;
            case 9:
                j01 j01Var = ((iw9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                j01Var.getClass();
                if (z4) {
                    z = true;
                }
                j01Var.y = z;
                return;
            case 10:
                e eVar = ((r0a) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                a7a a7aVar = (a7a) obj;
                if (!z2) {
                    a7aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                coa coaVar = (coa) obj;
                if (!z2) {
                    coaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                yka ykaVar = (yka) obj;
                if (!z2) {
                    ykaVar.W.t0.setVisibility(8);
                    return;
                }
                return;
            case 14:
                cla claVar = (cla) obj;
                if (!z2) {
                    claVar.x.t0.setVisibility(8);
                    return;
                }
                return;
            case 15:
                sra sraVar = (sra) obj;
                ArrayList arrayList = sraVar.r;
                rra rraVar = sraVar.n;
                if (rraVar != null) {
                    rraVar.L(sraVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((rra) arrayList.get(i5)).L(sraVar.f, z2);
                }
                return;
            case 16:
                tra traVar = (tra) obj;
                ArrayList arrayList2 = traVar.r;
                rra rraVar2 = traVar.n;
                if (rraVar2 != null) {
                    rraVar2.L(traVar.o0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((rra) arrayList2.get(i6)).L(traVar.o0, z2);
                }
                return;
            case 17:
                bwa bwaVar = (bwa) obj;
                if (!z2) {
                    bwaVar.h2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                tza tzaVar = (tza) obj;
                if (z2) {
                    i2 = 2131750377;
                } else {
                    i2 = 2131750374;
                }
                tzaVar.p2(tzaVar.d3, gl.T2(ue6.a0(null, null, i2, tzaVar.n1())), true);
                return;
            case 19:
                tza tzaVar2 = ((cya) obj).W;
                TL_stars.SavedStarGift s1 = tzaVar2.s1(z2);
                if (s1 != null) {
                    tzaVar2.V2 = true;
                    tzaVar2.i2(s1, tzaVar2.x2);
                } else {
                    TL_stars.TL_starGiftUnique t1 = tzaVar2.t1(z2);
                    if (t1 != null) {
                        tzaVar2.V2 = true;
                        tzaVar2.h2(t1.slug, t1, tzaVar2.x2);
                    }
                }
                tzaVar2.L2 = -1;
                h31 h31Var = h31.x;
                if (h31Var != null) {
                    h31Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                sq3 sq3Var = ((h7b) ((nu8) obj).b).e;
                sq3Var.getClass();
                uj5 uj5Var = (uj5) sq3Var.a;
                u1f.p(uj5Var.k);
                if (z2 && uj5Var.m == null) {
                    uj5Var.f();
                    return;
                }
                return;
            case 21:
                vfb vfbVar = (vfb) obj;
                if (!z2) {
                    vfbVar.u2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                lyb lybVar = (lyb) obj;
                gl.d3(new dyb(lybVar, (byte) 1));
                yc2 yc2Var = lybVar.L;
                if (yc2Var != null) {
                    yc2Var.setVisibility(0);
                    if (!z2) {
                        yc2 yc2Var2 = lybVar.L;
                        int e2 = yc2Var2.e2(lybVar.P);
                        jyb jybVar = lybVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = yc2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && jybVar != null && (checkBoxBaseArr = jybVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    yc2 yc2Var3 = lybVar.L;
                    yc2Var3.c6 = -1;
                    yc2Var3.invalidate();
                }
                hu1 hu1Var = lybVar.d0;
                if (hu1Var != null) {
                    gl.d3(hu1Var);
                    lybVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((ihc) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((lec) obj).Q(z2);
                return;
            case 25:
                ((VideoCapturerDevice) obj).lambda$new$0(z2);
                return;
            case 26:
                ((VideoSource) obj).lambda$setIsScreencast$1(z2);
                return;
            case 27:
                ((VoIPService) obj).lambda$startGroupCall$30(z2);
                return;
            case 28:
                ((AudioManager) obj).setSpeakerphoneOn(z2);
                return;
            default:
                View view3 = (View) obj;
                if (z2) {
                    i3 = 0;
                }
                view3.setVisibility(i3);
                return;
        }
    }

    public x78(z78 z78Var, int i) {
        this.a = (byte) 0;
        this.c = z78Var;
        this.b = i;
    }

    public x78(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

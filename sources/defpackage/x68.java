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
public final class x68 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public x68(d39 d39Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = d39Var;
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
                ((z68) obj).e.q0.J.F(1 - (z2 ? 1 : 0));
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
                Activity parentActivity = ((lv8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746423;
                } else {
                    i = 2131746425;
                }
                n01.u(parentActivity, xd6.M0(i, null));
                return;
            case 5:
                sn9 sn9Var = (sn9) obj;
                wo9 wo9Var = sn9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = sn9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = wo9Var.Q;
                if (view != null) {
                    sn9Var.r.a = view;
                }
                sn9Var.r.f(-1, z3, true);
                View view2 = wo9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                dq9 dq9Var = (dq9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                dq9Var.r0(str, false);
                return;
            case 7:
                gr9 gr9Var = (gr9) obj;
                gr9Var.O = z2;
                gr9Var.P = gr9Var.E();
                gr9Var.Q = 0;
                gr9Var.R = 0;
                gr9Var.j.b("torch requested: enabled=" + z2 + ", available=" + gr9Var.E() + ", cameraId=" + gr9Var.o + ", facing=" + gr9Var.F);
                gr9Var.a();
                return;
            case 8:
                uu9 uu9Var = (uu9) obj;
                vu9 vu9Var = uu9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                vu9Var.X = f;
                uu9Var.L = true;
                uu9Var.requestLayout();
                return;
            case 9:
                yz0 yz0Var = ((jv9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                yz0Var.getClass();
                if (z4) {
                    z = true;
                }
                yz0Var.y = z;
                return;
            case 10:
                e eVar = ((rz9) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                a6a a6aVar = (a6a) obj;
                if (!z2) {
                    a6aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                yma ymaVar = (yma) obj;
                if (!z2) {
                    ymaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                wja wjaVar = (wja) obj;
                if (!z2) {
                    wjaVar.W.t0.setVisibility(8);
                    return;
                }
                return;
            case 14:
                zja zjaVar = (zja) obj;
                if (!z2) {
                    zjaVar.x.t0.setVisibility(8);
                    return;
                }
                return;
            case 15:
                rqa rqaVar = (rqa) obj;
                ArrayList arrayList = rqaVar.r;
                qqa qqaVar = rqaVar.n;
                if (qqaVar != null) {
                    qqaVar.K(rqaVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((qqa) arrayList.get(i5)).K(rqaVar.f, z2);
                }
                return;
            case 16:
                sqa sqaVar = (sqa) obj;
                ArrayList arrayList2 = sqaVar.r;
                qqa qqaVar2 = sqaVar.n;
                if (qqaVar2 != null) {
                    qqaVar2.K(sqaVar.o0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((qqa) arrayList2.get(i6)).K(sqaVar.o0, z2);
                }
                return;
            case 17:
                ava avaVar = (ava) obj;
                if (!z2) {
                    avaVar.l2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                sya syaVar = (sya) obj;
                if (z2) {
                    i2 = 2131750377;
                } else {
                    i2 = 2131750374;
                }
                syaVar.v2(syaVar.h3, hl.T2(xd6.a0(null, null, i2, syaVar.t1())), true);
                return;
            case 19:
                sya syaVar2 = ((bxa) obj).W;
                TL_stars.SavedStarGift y1 = syaVar2.y1(z2);
                if (y1 != null) {
                    syaVar2.Z2 = true;
                    syaVar2.o2(y1, syaVar2.B2);
                } else {
                    TL_stars.TL_starGiftUnique z1 = syaVar2.z1(z2);
                    if (z1 != null) {
                        syaVar2.Z2 = true;
                        syaVar2.n2(z1.slug, z1, syaVar2.B2);
                    }
                }
                syaVar2.P2 = -1;
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    w21Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                zh4 zh4Var = ((f6b) ((d39) obj).b).e;
                zh4Var.getClass();
                xi5 xi5Var = (xi5) zh4Var.b;
                u0f.p(xi5Var.k);
                if (z2 && xi5Var.m == null) {
                    xi5Var.f();
                    return;
                }
                return;
            case 21:
                ueb uebVar = (ueb) obj;
                if (!z2) {
                    uebVar.u2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                ixb ixbVar = (ixb) obj;
                hl.d3(new axb(ixbVar, (byte) 1));
                fc2 fc2Var = ixbVar.L;
                if (fc2Var != null) {
                    fc2Var.setVisibility(0);
                    if (!z2) {
                        fc2 fc2Var2 = ixbVar.L;
                        int e2 = fc2Var2.e2(ixbVar.P);
                        gxb gxbVar = ixbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = fc2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && gxbVar != null && (checkBoxBaseArr = gxbVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    fc2 fc2Var3 = ixbVar.L;
                    fc2Var3.c6 = -1;
                    fc2Var3.invalidate();
                }
                vt1 vt1Var = ixbVar.d0;
                if (vt1Var != null) {
                    hl.d3(vt1Var);
                    ixbVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((ggc) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((jdc) obj).Q(z2);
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

    public x68(z68 z68Var, int i) {
        this.a = (byte) 0;
        this.c = z68Var;
        this.b = i;
    }

    public x68(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

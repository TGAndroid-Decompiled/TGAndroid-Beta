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
public final class z58 implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public z58(e29 e29Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.c = e29Var;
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
                ((b68) obj).e.q0.J.F(1 - (z2 ? 1 : 0));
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
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) obj).c4(z2, true);
                return;
            case 3:
                FrameLayout frameLayout = (FrameLayout) obj;
                if (z2) {
                    i4 = 4;
                }
                frameLayout.setVisibility(i4);
                return;
            case 4:
                Activity parentActivity = ((lu8) obj).e.getParentActivity();
                if (z2) {
                    i = 2131746399;
                } else {
                    i = 2131746401;
                }
                m11.u(parentActivity, nd6.M0(i, null));
                return;
            case 5:
                vm9 vm9Var = (vm9) obj;
                zn9 zn9Var = vm9Var.a;
                boolean z3 = !z2 ? 1 : 0;
                TLObject tLObject = vm9Var.H;
                if (tLObject instanceof TL_iv.PageListItem) {
                    ((TL_iv.PageListItem) tLObject).checked = z3;
                } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                    ((TL_iv.PageListOrderedItem) tLObject).checked = z3;
                }
                View view = zn9Var.Q;
                if (view != null) {
                    vm9Var.r.a = view;
                }
                vm9Var.r.f(-1, z3, true);
                View view2 = zn9Var.Q;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 6:
                fp9 fp9Var = (fp9) obj;
                if (z2) {
                    str = "shown after a change away";
                } else {
                    str = "shown, height differs";
                }
                fp9Var.p0(str, false);
                return;
            case 7:
                iq9 iq9Var = (iq9) obj;
                iq9Var.O = z2;
                iq9Var.P = iq9Var.E();
                iq9Var.Q = 0;
                iq9Var.R = 0;
                iq9Var.j.b("torch requested: enabled=" + z2 + ", available=" + iq9Var.E() + ", cameraId=" + iq9Var.o + ", facing=" + iq9Var.F);
                iq9Var.a();
                return;
            case 8:
                vt9 vt9Var = (vt9) obj;
                wt9 wt9Var = vt9Var.P;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                wt9Var.X = f;
                vt9Var.L = true;
                vt9Var.requestLayout();
                return;
            case 9:
                x01 x01Var = ((ku9) obj).e;
                boolean z4 = !z2 ? 1 : 0;
                x01Var.getClass();
                if (z4) {
                    z = true;
                }
                x01Var.y = z;
                return;
            case 10:
                e eVar = ((sy9) obj).H;
                if (z2) {
                    str2 = "upload_speed";
                } else {
                    str2 = "download_speed";
                }
                eVar.presentFragment(new PremiumPreviewFragment(0, str2));
                return;
            case 11:
                a5a a5aVar = (a5a) obj;
                if (!z2) {
                    a5aVar.setVisibility(8);
                    return;
                }
                return;
            case 12:
                zla zlaVar = (zla) obj;
                if (!z2) {
                    zlaVar.p0.setVisibility(8);
                    return;
                }
                return;
            case 13:
                xia xiaVar = (xia) obj;
                if (!z2) {
                    xiaVar.W.t0.setVisibility(8);
                    return;
                }
                return;
            case 14:
                aja ajaVar = (aja) obj;
                if (!z2) {
                    ajaVar.x.t0.setVisibility(8);
                    return;
                }
                return;
            case 15:
                rpa rpaVar = (rpa) obj;
                ArrayList arrayList = rpaVar.r;
                qpa qpaVar = rpaVar.n;
                if (qpaVar != null) {
                    qpaVar.L(rpaVar.f, z2);
                }
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((qpa) arrayList.get(i5)).L(rpaVar.f, z2);
                }
                return;
            case 16:
                spa spaVar = (spa) obj;
                ArrayList arrayList2 = spaVar.r;
                qpa qpaVar2 = spaVar.n;
                if (qpaVar2 != null) {
                    qpaVar2.L(spaVar.o0, z2);
                }
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((qpa) arrayList2.get(i6)).L(spaVar.o0, z2);
                }
                return;
            case 17:
                bua buaVar = (bua) obj;
                if (!z2) {
                    buaVar.l2.setVisibility(8);
                    return;
                }
                return;
            case 18:
                sxa sxaVar = (sxa) obj;
                if (z2) {
                    i2 = 2131750353;
                } else {
                    i2 = 2131750350;
                }
                sxaVar.v2(sxaVar.h3, hm.S2(nd6.a0(null, null, i2, sxaVar.t1())), true);
                return;
            case 19:
                sxa sxaVar2 = ((awa) obj).W;
                TL_stars.SavedStarGift y1 = sxaVar2.y1(z2);
                if (y1 != null) {
                    sxaVar2.Z2 = true;
                    sxaVar2.o2(y1, sxaVar2.B2);
                } else {
                    TL_stars.TL_starGiftUnique z1 = sxaVar2.z1(z2);
                    if (z1 != null) {
                        sxaVar2.Z2 = true;
                        sxaVar2.n2(z1.slug, z1, sxaVar2.B2);
                    }
                }
                sxaVar2.P2 = -1;
                v31 v31Var = v31.x;
                if (v31Var != null) {
                    v31Var.c(0L, false);
                    return;
                }
                return;
            case 20:
                ci4 ci4Var = ((g5b) ((e29) obj).b).e;
                ci4Var.getClass();
                oi5 oi5Var = (oi5) ci4Var.b;
                kze.p(oi5Var.k);
                if (z2 && oi5Var.m == null) {
                    oi5Var.f();
                    return;
                }
                return;
            case 21:
                wdb wdbVar = (wdb) obj;
                if (!z2) {
                    wdbVar.u2.k1.setVisibility(8);
                    return;
                }
                return;
            case 22:
                lwb lwbVar = (lwb) obj;
                hm.c3(new ewb(lwbVar, (byte) 1));
                bd2 bd2Var = lwbVar.L;
                if (bd2Var != null) {
                    bd2Var.setVisibility(0);
                    if (!z2) {
                        bd2 bd2Var2 = lwbVar.L;
                        int e2 = bd2Var2.e2(lwbVar.P);
                        jwb jwbVar = lwbVar.J;
                        CheckBoxBase[] checkBoxBaseArr2 = bd2Var2.f7;
                        if (checkBoxBaseArr2 != null && e2 >= 0 && e2 < checkBoxBaseArr2.length && (checkBoxBase = checkBoxBaseArr2[e2]) != null && jwbVar != null && (checkBoxBaseArr = jwbVar.f7) != null && e2 >= 0 && e2 < checkBoxBaseArr.length && (checkBoxBase2 = checkBoxBaseArr[e2]) != null) {
                            ObjectAnimator objectAnimator = checkBoxBase.p;
                            if (objectAnimator != null) {
                                objectAnimator.cancel();
                                checkBoxBase.p = null;
                            }
                            checkBoxBase.setProgress(checkBoxBase2.getProgress());
                            checkBoxBase.f(-1, checkBoxBase2.q, true);
                        }
                    }
                    bd2 bd2Var3 = lwbVar.L;
                    bd2Var3.c6 = -1;
                    bd2Var3.invalidate();
                }
                su1 su1Var = lwbVar.d0;
                if (su1Var != null) {
                    hm.c3(su1Var);
                    lwbVar.d0 = null;
                    return;
                }
                return;
            case 23:
                ((kfc) obj).a(null, Boolean.valueOf(z2));
                return;
            case 24:
                ((ncc) obj).Q(z2);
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

    public z58(b68 b68Var, int i) {
        this.a = (byte) 0;
        this.c = b68Var;
        this.b = i;
    }

    public z58(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}

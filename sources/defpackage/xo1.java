package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.s;
public final class xo1 implements Runnable {
    public final byte a;
    public final yx1 b;

    public xo1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void run() {
        lu1 lu1Var;
        View sendButton;
        View sendButton2;
        boolean z;
        boolean z2;
        byte b = this.a;
        TLRPC.ChatTheme chatTheme = null;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                if (yx1Var.getUserConfig().p()) {
                    yx1Var.Vc = null;
                    yx1Var.Nd(true);
                    d61.b0(yx1Var).c(xo6.M0(2131754481, null)).j();
                    yx1Var.getMessagesController().n0(true);
                    return;
                }
                yx1Var.showDialog(new z19((e) yx1Var, 3, true));
                return;
            case 1:
                yx1Var.e0.u1();
                return;
            case 2:
                ArrayList arrayList = yx1Var.Q6;
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.Message message = ((fi7) arrayList.get(i)).k;
                    if (message.mentioned && !message.media_unread) {
                        message.media_unread = false;
                    }
                }
                yx1Var.H6 = 0;
                yx1Var.getMessagesController().A3(yx1Var.p6, yx1Var.c());
                yx1Var.I6 = true;
                yx1Var.xc(false);
                o8 o8Var = yx1Var.o9;
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            case 3:
                ArrayList arrayList2 = yx1Var.Q6;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    ((fi7) arrayList2.get(i2)).v5();
                }
                yx1Var.E1 = 0;
                yx1Var.xd(true);
                yx1Var.getMessagesController().F3(yx1Var.p6, yx1Var.c());
                o8 o8Var2 = yx1Var.o9;
                if (o8Var2 != null) {
                    o8Var2.dismiss();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList3 = yx1Var.Q6;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.Message message2 = ((fi7) arrayList3.get(i3)).k;
                    if (message2 != null) {
                        TLRPC.MessageMedia messageMedia = message2.media;
                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                            ((TLRPC.TL_messageMediaPoll) messageMedia).results.has_unread_votes = false;
                        }
                    }
                }
                yx1Var.F1 = 0;
                yx1Var.wd(true);
                yx1Var.getMessagesController().E3(yx1Var.p6, yx1Var.c());
                o8 o8Var3 = yx1Var.o9;
                if (o8Var3 != null) {
                    o8Var3.dismiss();
                    return;
                }
                return;
            case 5:
                yx1Var.k5();
                return;
            case 6:
                ou1 ou1Var = yx1Var.P8;
                if (ou1Var != null && ou1Var.getParent() != null) {
                    yx1Var.E0.n1();
                    yx1Var.R8.setDrawingReady(false);
                    yx1Var.P8.setTag(null);
                    yx1Var.q1.removeView(yx1Var.P8);
                    return;
                }
                return;
            case 7:
                yx1Var.V4(false, false, false);
                return;
            case 8:
                yx1Var.V4(false, true, false);
                return;
            case 9:
                yx1Var.V4(true, false, false);
                return;
            case 10:
                yx1Var.resumeDelayedFragmentAnimation();
                fs1 fs1Var = yx1Var.Ea;
                cn.r(fs1Var);
                fs1Var.run();
                yx1Var.getNotificationCenter().o();
                return;
            case 11:
                int childCount = yx1Var.E0.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = yx1Var.E0.getChildAt(i4);
                    if (childAt instanceof eg2) {
                        eg2 eg2Var = (eg2) childAt;
                        if (eg2Var.getMessageObject().D == 4) {
                            eg2Var.M1();
                        }
                    }
                }
                return;
            case 12:
                TLRPC.UserFull userFull = yx1Var.y8;
                if (userFull != null) {
                    chatTheme = userFull.theme;
                }
                yx1Var.Pb(chatTheme);
                return;
            case 13:
                if (yx1Var.getParentActivity() != null && yx1Var.fragmentView != null && (lu1Var = yx1Var.e0) != null && (sendButton = lu1Var.getSendButton()) != null && yx1Var.e0.getEditField() != null && yx1Var.e0.getEditField().getText().length() >= 5) {
                    boolean z3 = yxa.a;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    yxa.J = System.currentTimeMillis();
                    int i5 = yxa.I + 1;
                    yxa.I = i5;
                    edit.putInt("scheduledOrNoSoundHintShows", i5);
                    edit.putLong("scheduledOrNoSoundHintSeenAt", yxa.J);
                    edit.apply();
                    if (yx1Var.z2 == null) {
                        ws5 D4 = yx1Var.D4(280.0f, 3, -1, true);
                        yx1Var.z2 = D4;
                        D4.y0 = 0.0f;
                        D4.z0 = cn.M(56.0f) / 2.0f;
                        yx1Var.z2.v(xo6.M0(2131745406, null));
                    }
                    yx1Var.z2.A(sendButton, true);
                    yx1Var.A2 = true;
                    return;
                }
                return;
            case 14:
                yx1Var.U4 = null;
                yx1Var.T7();
                yx1Var.V7();
                return;
            case 15:
                yx1Var.T9 = false;
                yx1Var.J7(true);
                return;
            case 16:
                yx1Var.M7 = null;
                s sVar = yx1Var.u3;
                if (sVar != null) {
                    v36 cameraContainer = sVar.getCameraContainer();
                    AnimatorSet animatorSet = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_X, 0.5f);
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, View.SCALE_Y, 0.5f);
                    Property property = View.ALPHA;
                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(cameraContainer, property, 0.0f), ObjectAnimator.ofFloat(yx1Var.u3.getButtonsLayout(), property, 0.0f), ObjectAnimator.ofInt(yx1Var.u3.getPaint(), up.b, 0), ObjectAnimator.ofFloat(yx1Var.u3.getMuteImageView(), property, 0.0f));
                    animatorSet.addListener(new es1(yx1Var, (byte) 1));
                    animatorSet.start();
                    return;
                }
                return;
            case 17:
                if (yx1Var.getParentActivity() != null && yx1Var.fragmentView != null && yx1Var.e0 != null && yx1Var.nb == null && yx1Var.getMessagesController().P1(yx1Var.a()) <= 0 && (sendButton2 = yx1Var.e0.getSendButton()) != null && yx1Var.e0.getEditField() != null && yx1Var.e0.getEditField().getText().length() != 0) {
                    boolean z4 = yxa.a;
                    SharedPreferences.Editor edit2 = pq7.f1().edit();
                    yxa.L = System.currentTimeMillis();
                    int i6 = yxa.K + 1;
                    yxa.K = i6;
                    edit2.putInt("scheduledHintShows", i6);
                    edit2.putLong("scheduledHintSeenAt", yxa.L);
                    edit2.apply();
                    if (yx1Var.B2 == null) {
                        ws5 D42 = yx1Var.D4(280.0f, 3, -1, true);
                        yx1Var.B2 = D42;
                        D42.y0 = 0.0f;
                        D42.v(xo6.M0(2131745408, null));
                    }
                    yx1Var.B2.A(sendButton2, true);
                    yx1Var.C2 = true;
                    return;
                }
                return;
            case 18:
                if (yx1Var.Eb) {
                    yx1Var.Eb = false;
                    if (yx1Var.I0 != null && !yx1Var.isFinishing()) {
                        yx1Var.bd(true);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ArrayList arrayList4 = yx1Var.Q6;
                yx1Var.Qc = System.currentTimeMillis();
                if (yx1Var.E0 != null && yx1Var.H0 != null) {
                    int i7 = Integer.MAX_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = 0; i9 < yx1Var.E0.getChildCount(); i9++) {
                        View childAt2 = yx1Var.E0.getChildAt(i9);
                        if (childAt2 instanceof eg2) {
                            eg2 eg2Var2 = (eg2) childAt2;
                            if (eg2Var2.getCurrentMessagesGroup() != null) {
                                for (int i10 = 0; i10 < eg2Var2.getCurrentMessagesGroup().d.size(); i10++) {
                                    int i1 = ((fi7) eg2Var2.getCurrentMessagesGroup().d.get(i10)).i1();
                                    i7 = Math.min(i7, i1);
                                    i8 = Math.max(i8, i1);
                                }
                            } else if (eg2Var2.getMessageObject() != null) {
                                int i12 = eg2Var2.getMessageObject().i1();
                                i7 = Math.min(i7, i12);
                                i8 = Math.max(i8, i12);
                            }
                        }
                    }
                    if (i7 <= i8) {
                        ArrayList arrayList5 = new ArrayList();
                        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                            fi7 fi7Var = (fi7) arrayList4.get(i11);
                            ai7 ai7Var = (ai7) yx1Var.T6.f(fi7Var.g1());
                            if (ai7Var != null) {
                                ArrayList arrayList6 = ai7Var.d;
                                if (!arrayList5.contains(Long.valueOf(ai7Var.a))) {
                                    for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                        fi7 fi7Var2 = (fi7) arrayList6.get(i13);
                                        if (fi7Var2 != null) {
                                            int i14 = fi7Var2.i1();
                                            hqc hqcVar = yx1Var.getMessagesController().o4;
                                            if (i14 >= i7 - 7 && i14 <= i8 + 7) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            hqcVar.h(fi7Var2, z2, false);
                                        }
                                    }
                                    arrayList5.add(Long.valueOf(ai7Var.a));
                                }
                            } else {
                                int i15 = fi7Var.i1();
                                hqc hqcVar2 = yx1Var.getMessagesController().o4;
                                if (i15 >= i7 - 7 && i15 <= i8 + 7) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                hqcVar2.h(fi7Var, z, false);
                            }
                        }
                    }
                }
                if (yx1Var.d5 > 0 && yx1Var.b5 != null) {
                    yx1Var.getMessagesController().o4.h((fi7) yx1Var.b5.get(Integer.valueOf(yx1Var.d5)), true, false);
                }
                yx1Var.Sd();
                return;
            case 20:
                cn.F2(yx1Var.c1);
                return;
            case 21:
                yx1Var.H7();
                yx1Var.ud(0, true);
                return;
            case 22:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 23:
                yx1Var.oa();
                return;
            case 24:
                lu1 lu1Var2 = yx1Var.e0;
                if (lu1Var2 != null) {
                    lu1Var2.U0(true);
                    return;
                }
                return;
            case 25:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 26:
                yx1Var.D9();
                return;
            case 27:
                yx1Var.E6(false, true, 0.0f);
                return;
            case 28:
                yx1Var.finishFragment();
                return;
            default:
                cn.F2(yx1Var.e1);
                return;
        }
    }
}

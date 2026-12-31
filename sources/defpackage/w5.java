package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;
    public final Object c;

    public w5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj;
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    return;
                }
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj;
                if (animator.equals(actionBarLayout.u0)) {
                    actionBarLayout.l0.clear();
                    actionBarLayout.f0.clear();
                    actionBarLayout.g0.clear();
                    actionBarLayout.n0.clear();
                    actionBarLayout.s0 = 0;
                    actionBarLayout.t0 = null;
                    actionBarLayout.o0 = null;
                    ave.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    ru1 ru1Var = ((eo5) this.b).j;
                    if (ru1Var != null) {
                        ru1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (animator.equals(chatActivityEnterView.j3)) {
                    chatActivityEnterView.j3 = null;
                    return;
                }
                return;
            case 22:
                w34 w34Var = (w34) obj;
                if (animator.equals(w34Var.Q0)) {
                    w34Var.Q0 = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean[] zArr;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                a aVar = (a) obj2;
                AnimatorSet animatorSet = aVar.T;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    aVar.T = null;
                    kpa kpaVar = aVar.n[0];
                    if (kpaVar != null) {
                        kpaVar.setVisibility(4);
                    }
                    if (aVar.r != null && !TextUtils.isEmpty(aVar.E0)) {
                        aVar.r.setVisibility(4);
                    }
                    t6 t6Var = aVar.I;
                    if (t6Var != null) {
                        t6Var.setVisibility(4);
                    }
                    if (aVar.U == null) {
                        return;
                    }
                    while (true) {
                        View[] viewArr = aVar.U;
                        if (i < viewArr.length) {
                            View view = viewArr[i];
                            if (view != null && ((zArr = (boolean[]) obj) == null || i >= zArr.length || zArr[i])) {
                                view.setVisibility(4);
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
                break;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                actionBarLayout.v0.e();
                if (animator.equals(actionBarLayout.u0)) {
                    actionBarLayout.l0.clear();
                    actionBarLayout.f0.clear();
                    actionBarLayout.g0.clear();
                    actionBarLayout.n0.clear();
                    actionBarLayout.s0 = 0;
                    actionBarLayout.t0 = null;
                    actionBarLayout.o0 = null;
                    ave.em = null;
                    actionBarLayout.m0 = null;
                    actionBarLayout.k0 = null;
                    actionBarLayout.u0 = null;
                    ru1 ru1Var = ((eo5) obj).j;
                    if (ru1Var != null) {
                        ru1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((ActionBarLayout) obj2).n = false;
                ((e) obj).onPreviewOpenAnimationEnd();
                return;
            case 3:
                af afVar = (af) obj2;
                if (afVar.a == ((AnimatorSet) obj)) {
                    afVar.a = null;
                    afVar.c = true;
                    afVar.g();
                    return;
                }
                return;
            case 4:
                ArrayList arrayList = ((hh0) obj2).b;
                arrayList.clear();
                arrayList.add((ol1) obj);
                return;
            case 5:
                super.onAnimationEnd(animator);
                ArrayList arrayList2 = ((hh0) obj2).c;
                arrayList2.clear();
                arrayList2.add((jl1) obj);
                return;
            case 6:
                ((ct0) obj2).run();
                return;
            case 7:
                ((s21) obj2).run();
                return;
            case 8:
                wl1 wl1Var = (wl1) obj;
                wu1 wu1Var = (wu1) obj2;
                wu1Var.ja = 0.0f;
                if (animator == wu1Var.kc) {
                    ViewGroup viewGroup = (ViewGroup) wl1Var.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(wl1Var);
                    }
                    wu1Var.s3 = null;
                    wu1Var.kc = null;
                    return;
                }
                return;
            case 9:
                hc2 hc2Var = ((lt1) obj2).b;
                hc2Var.setAlpha(1.0f);
                hc2Var.getTransitionParams().y0 = false;
                eo eoVar = new eo("alpha", (byte) 7);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat((qu5) obj, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(hc2Var, eoVar, 1.0f));
                animatorSet2.setDuration(100L);
                animatorSet2.setInterpolator(new DecelerateInterpolator());
                animatorSet2.addListener(new hz0(this, (byte) 10));
                animatorSet2.start();
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                chatActivityEnterView.Z0 = null;
                chatActivityEnterView.C4.e();
                ((fw1) obj).run();
                return;
            case 11:
                ((hw1) obj).run();
                ((ChatActivityEnterView) obj2).C4.e();
                return;
            case 12:
                ((ChatActivityEnterView) obj2).t4 = null;
                ((fw1) obj).run();
                return;
            case 13:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                ImageView imageView = chatActivityEnterView2.T0;
                if (animator.equals(chatActivityEnterView2.j3)) {
                    if (((String) obj) != null) {
                        imageView.setVisibility(0);
                        chatActivityEnterView2.getSendButtonInternal().setVisibility(8);
                    } else {
                        chatActivityEnterView2.getSendButtonInternal().setVisibility(0);
                        imageView.setVisibility(8);
                    }
                    chatActivityEnterView2.d1.setVisibility(8);
                    vw1 vw1Var = chatActivityEnterView2.W0;
                    if (vw1Var != null) {
                        vw1Var.setVisibility(8);
                    }
                    chatActivityEnterView2.setSlowModeButtonVisible(false);
                    chatActivityEnterView2.j3 = null;
                    chatActivityEnterView2.n3 = (byte) 0;
                    return;
                }
                return;
            case 14:
                ChatActivityEnterView chatActivityEnterView3 = ((iy1) obj2).d;
                sba sbaVar = chatActivityEnterView3.t0;
                if (sbaVar != null && sbaVar.getTag() == ((ValueAnimator) obj)) {
                    chatActivityEnterView3.t0.setTag(null);
                    return;
                }
                return;
            case 15:
                g12 g12Var = (g12) obj;
                s12 s12Var = (s12) obj2;
                if (s12Var.X3 == animator) {
                    s12Var.X3 = null;
                    s12Var.i3.t = 0.0f;
                    g12Var.setTranslationY(0.0f);
                    g12Var.u();
                    return;
                }
                return;
            case 16:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (((ChatAttachAlertPhotoLayout) ((dig) obj2).a).B0()) {
                    ((ya9) obj).setIsVisible(false);
                    return;
                }
                return;
            case 17:
                md2 md2Var = (md2) obj2;
                md2Var.P = 0.0f;
                md2Var.O = 1.0f;
                ((jr1) obj).invalidate();
                md2Var.X.invalidate();
                ro1 ro1Var = md2Var.c0;
                if (ro1Var != null) {
                    ro1Var.run();
                    md2Var.c0 = null;
                    return;
                }
                return;
            case 18:
                CropAreaView cropAreaView = (CropAreaView) obj2;
                cropAreaView.setActualRect((RectF) obj);
                cropAreaView.o0 = null;
                return;
            case 19:
                super.onAnimationEnd(animator);
                ((ii3) obj2).f0.n0 = null;
                pm.F2((kpa) obj);
                return;
            case 20:
                q93 q93Var = (q93) obj;
                if (q93Var.getParent() != null) {
                    ((ViewGroup) q93Var.getParent()).removeView(q93Var);
                }
                ((jl3) obj2).a4 = null;
                return;
            case 21:
                px3 px3Var = ((mx3) obj2).a;
                if (px3Var.n1.getVisibility() == 0) {
                    px3Var.n1.setAlpha(1.0f);
                    px3Var.n1.setVisibility(4);
                }
                ((g7g) obj).run();
                return;
            case 22:
                rb9 rb9Var = (rb9) obj;
                w34 w34Var = (w34) obj2;
                if (animator.equals(w34Var.Q0)) {
                    rb9Var.setTranslationY(0.0f);
                    if (rb9Var == w34Var.H0) {
                        rb9Var.setPadding(0, 0, 0, w34Var.s2);
                    } else if (rb9Var == w34Var.T) {
                        rb9Var.setPadding(pm.M(5.0f), 0, pm.M(5.0f), w34Var.s2);
                    } else if (rb9Var == w34Var.l0) {
                        rb9Var.setPadding(0, w34Var.f1, 0, w34Var.s2);
                    }
                    w34Var.Q0 = null;
                    return;
                }
                return;
            case 23:
                ((do4) obj2).f((ke8) obj);
                return;
            case 24:
                ys4 ys4Var = (ys4) obj2;
                ys4Var.removeView((sg5) obj);
                ys4Var.e.clear();
                ys4Var.a = null;
                ys4Var.b = false;
                return;
            case 25:
                ys4 ys4Var2 = (ys4) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    ys4Var2.removeView((View) arrayList3.get(i2));
                }
                ys4Var2.e.clear();
                ys4Var2.a = null;
                ys4Var2.b = false;
                return;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setVisibility(4);
                }
                ((nw4) ((wn0) obj2).c).h.setVisibility(8);
                return;
            case 27:
                vw4 vw4Var = (vw4) obj2;
                vw4Var.l1 = null;
                vw4Var.n1 = null;
                sw4 sw4Var = (sw4) obj;
                if (sw4Var != null) {
                    sw4Var.run();
                    return;
                }
                return;
            case 28:
                aw5 aw5Var = (aw5) obj2;
                aw5Var.removeView((sg5) obj);
                aw5Var.d = null;
                aw5Var.a = null;
                aw5Var.b = false;
                return;
            default:
                yw5 yw5Var = (yw5) obj2;
                yw5Var.removeView((sg5) obj);
                yw5Var.c = null;
                yw5Var.e.W1 = null;
                yw5Var.a = false;
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) this.c).J.setVisibility(0);
                return;
            case 6:
                ((r21) obj).run();
                return;
            case 7:
                ((r21) obj).run();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public w5(Runnable runnable, Runnable runnable2, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = runnable2;
    }
}

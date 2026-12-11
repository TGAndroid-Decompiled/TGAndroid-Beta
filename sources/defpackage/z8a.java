package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class z8a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public z8a(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((mja) obj).n = null;
                return;
            case 2:
                ((era) obj).T1 = null;
                return;
            case 12:
                pic picVar = (pic) obj;
                AnimatorSet animatorSet = picVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    picVar.j1 = null;
                    return;
                }
                return;
            case 13:
                ekc ekcVar = (ekc) obj;
                AnimatorSet animatorSet2 = ekcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ekcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                x3d x3dVar = (x3d) obj;
                AnimatorSet animatorSet3 = x3dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    x3dVar.f = null;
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
        ih5 ih5Var;
        int i;
        Drawable[] drawableArr;
        Drawable drawable;
        byte b = this.a;
        float f = 1.0f;
        float f2 = 0.0f;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                a9a a9aVar = (a9a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a9aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                a9aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(r63.g.getInterpolation(a9aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = am.s(a9aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * am.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                a9aVar.O = null;
                return;
            case 1:
                mja mjaVar = (mja) obj;
                if (mjaVar.n != null && (ih5Var = mjaVar.r) != null) {
                    if (!z) {
                        ih5Var.setVisibility(4);
                    }
                    mjaVar.n = null;
                    return;
                }
                return;
            case 2:
                era eraVar = (era) obj;
                if (eraVar.T1 != null) {
                    eraVar.T1 = null;
                    if (!z) {
                        eraVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hra hraVar = (hra) obj;
                ValueAnimator valueAnimator = hraVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    hraVar.C0 = f;
                    hraVar.B0 = null;
                    return;
                }
                return;
            case 4:
                xhb xhbVar = (xhb) obj;
                if (z) {
                    xhbVar.setVisibility(8);
                }
                xhbVar.c = null;
                return;
            case 5:
                bkb bkbVar = (bkb) obj;
                if (!z) {
                    bkbVar.W0.setVisibility(8);
                }
                bkbVar.g2 = null;
                return;
            case 6:
                ukb ukbVar = (ukb) obj;
                ukbVar.J0.e();
                if (z) {
                    f2 = ukbVar.x.c;
                }
                ukbVar.f0 = f2;
                zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ukbVar.w.invalidate();
                ukbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                jzb jzbVar = (jzb) obj;
                if (!z) {
                    f = 0.0f;
                }
                jzbVar.N = f;
                jzbVar.invalidate();
                return;
            case 8:
                t1c t1cVar = (t1c) obj;
                if (!z) {
                    f = 0.0f;
                }
                t1cVar.E = f;
                return;
            case 9:
                r9c r9cVar = (r9c) obj;
                long j = r9cVar.f;
                if (r9cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    r9cVar.V = f;
                    r9cVar.m();
                    r9cVar.W = false;
                    ImageView imageView = r9cVar.I;
                    int i3 = 2131231894;
                    if (r9cVar.T) {
                        i = 2131231894;
                    } else {
                        i = 2131231891;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = r9cVar.H;
                    if (!r9cVar.T) {
                        i3 = 2131231892;
                    }
                    imageView2.setImageResource(i3);
                    r9cVar.e0 = null;
                    li7.s1(r9cVar.e).a4.edit().putBoolean(xz6.n(j, "topicssidetabs"), r9cVar.U).putBoolean(xz6.n(j, "topicssidetabsb"), r9cVar.T).apply();
                    Boolean bool = r9cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = r9cVar.d0.booleanValue();
                        r9cVar.d0 = null;
                        r9cVar.a(booleanValue);
                    }
                    am.f3(new hub(this, (byte) 15));
                    return;
                }
                return;
            case 10:
                m9c m9cVar = (m9c) obj;
                if (!z) {
                    f = 0.0f;
                }
                m9cVar.G = f;
                m9cVar.h();
                return;
            case 11:
                q9c q9cVar = (q9c) obj;
                if (!z) {
                    f = 0.0f;
                }
                q9cVar.V = f;
                q9cVar.h();
                q9cVar.g();
                return;
            case 12:
                pic picVar = (pic) obj;
                AnimatorSet animatorSet = picVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        picVar.k1.setVisibility(4);
                    }
                    picVar.j1 = null;
                    return;
                }
                return;
            case 13:
                ekc ekcVar = (ekc) obj;
                AnimatorSet animatorSet2 = ekcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ekcVar.n1.setVisibility(4);
                    }
                    ekcVar.o1 = null;
                    return;
                }
                return;
            case 14:
                suc sucVar = (suc) obj;
                sucVar.w = null;
                if (z) {
                    TextView[] textViewArr = sucVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!sucVar.H && (drawable = (drawableArr = sucVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                sucVar.H = false;
                if (!sucVar.P) {
                    sucVar.n = sucVar.r;
                }
                sucVar.s = 0.0f;
                sucVar.invalidate();
                return;
            case 15:
                x3d x3dVar = (x3d) obj;
                AnimatorSet animatorSet3 = x3dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    x3dVar.f = null;
                    if (!z) {
                        x3dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                a6d a6dVar = (a6d) obj;
                gu0 gu0Var = a6dVar.W;
                if (!a6dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                a6dVar.V = f;
                gu0Var.setAlpha(f);
                a6dVar.invalidate();
                if (a6dVar.U) {
                    gu0Var.requestFocus();
                    am.H3(gu0Var);
                    return;
                }
                gu0Var.clearFocus();
                am.w1(gu0Var);
                return;
            default:
                su suVar = (su) obj;
                gu0 gu0Var2 = suVar.c0;
                if (!suVar.a0) {
                    gu0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                suVar.b0 = f;
                gu0Var2.setAlpha(f);
                suVar.j(suVar.b0);
                suVar.S.setTranslationX(am.M(56.0f) * suVar.b0);
                suVar.P.setTranslationX(am.M(112.0f) * suVar.b0);
                suVar.invalidate();
                return;
        }
    }
}

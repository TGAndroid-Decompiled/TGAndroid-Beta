package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class z5a extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final Object c;

    public z5a(byte b, Object obj, boolean z) {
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
                ((nga) obj).n = null;
                return;
            case 2:
                ((coa) obj).R1 = null;
                return;
            case 12:
                pcc pccVar = (pcc) obj;
                AnimatorSet animatorSet = pccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pccVar.J = null;
                    return;
                }
                return;
            case 13:
                jfc jfcVar = (jfc) obj;
                AnimatorSet animatorSet2 = jfcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jfcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                xgc xgcVar = (xgc) obj;
                AnimatorSet animatorSet3 = xgcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xgcVar.o1 = null;
                    return;
                }
                return;
            case 16:
                q0d q0dVar = (q0d) obj;
                AnimatorSet animatorSet4 = q0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    q0dVar.f = null;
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
        ve5 ve5Var;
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
                a6a a6aVar = (a6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a6aVar.w;
                if (z) {
                    f2 = 1.0f;
                }
                a6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q53.g.getInterpolation(a6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = gl.s(a6aVar.M, i2, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2).setAlpha(s);
                }
                a6aVar.O = null;
                return;
            case 1:
                nga ngaVar = (nga) obj;
                if (ngaVar.n != null && (ve5Var = ngaVar.r) != null) {
                    if (!z) {
                        ve5Var.setVisibility(4);
                    }
                    ngaVar.n = null;
                    return;
                }
                return;
            case 2:
                coa coaVar = (coa) obj;
                if (coaVar.R1 != null) {
                    coaVar.R1 = null;
                    if (!z) {
                        coaVar.E0.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                foa foaVar = (foa) obj;
                ValueAnimator valueAnimator = foaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    if (!z) {
                        f = 0.0f;
                    }
                    foaVar.C0 = f;
                    foaVar.B0 = null;
                    return;
                }
                return;
            case 4:
                oeb oebVar = (oeb) obj;
                if (z) {
                    oebVar.setVisibility(8);
                }
                oebVar.c = null;
                return;
            case 5:
                rgb rgbVar = (rgb) obj;
                if (!z) {
                    rgbVar.W0.setVisibility(8);
                }
                rgbVar.g2 = null;
                return;
            case 6:
                khb khbVar = (khb) obj;
                khbVar.J0.e();
                if (z) {
                    f2 = khbVar.x.c;
                }
                khbVar.f0 = f2;
                ua8 currentPeerView = khbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                khbVar.w.invalidate();
                khbVar.v1 = null;
                return;
            case 7:
                super.onAnimationEnd(animator);
                zvb zvbVar = (zvb) obj;
                if (!z) {
                    f = 0.0f;
                }
                zvbVar.N = f;
                zvbVar.invalidate();
                return;
            case 8:
                lyb lybVar = (lyb) obj;
                if (!z) {
                    f = 0.0f;
                }
                lybVar.E = f;
                return;
            case 9:
                l6c l6cVar = (l6c) obj;
                long j = l6cVar.f;
                if (l6cVar.e0 == animator) {
                    if (!z) {
                        f = 0.0f;
                    }
                    l6cVar.V = f;
                    l6cVar.m();
                    l6cVar.W = false;
                    ImageView imageView = l6cVar.I;
                    int i3 = 2131231893;
                    if (l6cVar.T) {
                        i = 2131231893;
                    } else {
                        i = 2131231890;
                    }
                    imageView.setImageResource(i);
                    ImageView imageView2 = l6cVar.H;
                    if (!l6cVar.T) {
                        i3 = 2131231891;
                    }
                    imageView2.setImageResource(i3);
                    l6cVar.e0 = null;
                    fg7.s1(l6cVar.e).Y3.edit().putBoolean(rw6.n(j, "topicssidetabs"), l6cVar.U).putBoolean(rw6.n(j, "topicssidetabsb"), l6cVar.T).apply();
                    Boolean bool = l6cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = l6cVar.d0.booleanValue();
                        l6cVar.d0 = null;
                        l6cVar.a(booleanValue);
                    }
                    gl.d3(new cxb(this, (byte) 7));
                    return;
                }
                return;
            case 10:
                g6c g6cVar = (g6c) obj;
                if (!z) {
                    f = 0.0f;
                }
                g6cVar.G = f;
                g6cVar.h();
                return;
            case 11:
                k6c k6cVar = (k6c) obj;
                if (!z) {
                    f = 0.0f;
                }
                k6cVar.V = f;
                k6cVar.h();
                k6cVar.g();
                return;
            case 12:
                pcc pccVar = (pcc) obj;
                AnimatorSet animatorSet = pccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        pccVar.e.setVisibility(4);
                        return;
                    } else {
                        pccVar.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 13:
                jfc jfcVar = (jfc) obj;
                AnimatorSet animatorSet2 = jfcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jfcVar.k1.setVisibility(4);
                    }
                    jfcVar.j1 = null;
                    return;
                }
                return;
            case 14:
                xgc xgcVar = (xgc) obj;
                AnimatorSet animatorSet3 = xgcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        xgcVar.n1.setVisibility(4);
                    }
                    xgcVar.o1 = null;
                    return;
                }
                return;
            case 15:
                nrc nrcVar = (nrc) obj;
                nrcVar.w = null;
                if (z) {
                    TextView[] textViewArr = nrcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!nrcVar.H && (drawable = (drawableArr = nrcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                nrcVar.H = false;
                if (!nrcVar.P) {
                    nrcVar.n = nrcVar.r;
                }
                nrcVar.s = 0.0f;
                nrcVar.invalidate();
                return;
            case 16:
                q0d q0dVar = (q0d) obj;
                AnimatorSet animatorSet4 = q0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    q0dVar.f = null;
                    if (!z) {
                        q0dVar.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                r2d r2dVar = (r2d) obj;
                jt0 jt0Var = r2dVar.W;
                if (!r2dVar.U) {
                    jt0Var.setVisibility(8);
                    jt0Var.setText("");
                }
                if (!z) {
                    f = 0.0f;
                }
                r2dVar.V = f;
                jt0Var.setAlpha(f);
                r2dVar.invalidate();
                if (r2dVar.U) {
                    jt0Var.requestFocus();
                    gl.F3(jt0Var);
                    return;
                }
                jt0Var.clearFocus();
                gl.u1(jt0Var);
                return;
            default:
                vt vtVar = (vt) obj;
                jt0 jt0Var2 = vtVar.c0;
                if (!vtVar.a0) {
                    jt0Var2.setVisibility(8);
                }
                if (!z) {
                    f = 0.0f;
                }
                vtVar.b0 = f;
                jt0Var2.setAlpha(f);
                vtVar.j(vtVar.b0);
                vtVar.S.setTranslationX(gl.M(56.0f) * vtVar.b0);
                vtVar.P.setTranslationX(gl.M(112.0f) * vtVar.b0);
                vtVar.invalidate();
                return;
        }
    }
}

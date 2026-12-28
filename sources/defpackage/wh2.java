package defpackage;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class wh2 extends z92 {
    public gmf H0;
    public int I0;
    public float J0;

    @Override
    public final void E(Canvas canvas) {
        if (m0()) {
            l0();
            gmf gmfVar = this.H0;
            gmfVar.p = (this.M / 2.0f) + this.C0;
            gmfVar.q = this.D0 + getPaddingTop();
        }
        super.E(canvas);
    }

    @Override
    public final CharSequence P(xa7 xa7Var) {
        if (!m0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((ucc) xa7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return ki6.V(null, null, 2131742334, nn.cloneSpans(xa7Var.v), s);
    }

    @Override
    public final int Y() {
        return -1;
    }

    @Override
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (!super.Z(motionEvent, z)) {
            return false;
        }
        if (this.H0.x != -1) {
            m();
            return true;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.i4) {
            if (m0()) {
                this.v0 = null;
                this.y = 0;
                requestLayout();
                invalidate();
                return;
            }
            return;
        }
        super.didReceivedNotification(i, i2, objArr);
    }

    @Override
    public final void e0(xa7 xa7Var, boolean z) {
        boolean z2;
        if (xa7Var == null) {
            return;
        }
        xa7 messageObject = getMessageObject();
        if (messageObject != xa7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = xa7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof ucc) && this.I0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != xa7Var && messageObject.m1 == xa7Var.m1 && m0()) {
            xa7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.e0(xa7Var, z3);
    }

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getCardExtraHeight() {
        if (m0()) {
            return nm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override
    public ub2 getItemType() {
        return ub2.L;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public float getWalletSlidingOffset() {
        return this.J0;
    }

    @Override
    public final defpackage.o8 k0(defpackage.xa7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.k0(xa7, boolean):o8");
    }

    public final boolean m0() {
        o8 o8Var = this.B0;
        if (o8Var != null && o8Var == this.H0) {
            return true;
        }
        return false;
    }

    public final boolean n0(float f, float f2, qo1 qo1Var) {
        xa7 messageObject = getMessageObject();
        if (m0() && !messageObject.b4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + nm.M(140.0f) <= f2) {
                gmf gmfVar = this.H0;
                pa9 pa9Var = gmfVar.l;
                if (gmfVar.i0 && gmfVar.j0 == null) {
                    gmfVar.i0 = false;
                    gmfVar.k0 = qo1Var;
                    gmfVar.K.f(true, 0.0f);
                    gmfVar.M = false;
                    gmfVar.N = 0L;
                    gmfVar.l();
                    gmfVar.p();
                    gmfVar.t = 18.0f;
                    gmfVar.u.f();
                    pa9Var.P(true, 0.0f);
                    pa9Var.start();
                    gmfVar.H = true;
                    float f4 = gmfVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gmfVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    gmfVar.j0.setInterpolator(h63.h);
                    gmfVar.j0.addUpdateListener(new ao1(gmfVar, f4, (byte) 9));
                    gmfVar.j0.addListener(new igf(gmfVar, (byte) 8));
                    gmfVar.j0.start();
                    gmfVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    xl7.b0(getCurrentAccount()).d2(xa7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(getCurrentAccount()).b(this, yv7.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(getCurrentAccount()).n(this, yv7.i4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        fmf fmfVar;
        gmf gmfVar = this.H0;
        if (gmfVar == null) {
            fmfVar = null;
        } else {
            fmfVar = gmfVar.m;
        }
        if (fmfVar != null) {
            fmfVar.layout(0, 0, nm.M(42.0f), nm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        fmf fmfVar;
        gmf gmfVar = this.H0;
        if (gmfVar == null) {
            fmfVar = null;
        } else {
            fmfVar = gmfVar.m;
        }
        if (fmfVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), 1073741824);
            fmfVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        gmf gmfVar = this.H0;
        if (gmfVar != null) {
            gmfVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override
    public final void u(xa7 xa7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.u(xa7Var, z, z2);
        gmf gmfVar = this.H0;
        if (gmfVar != null) {
            wh2 wh2Var = gmfVar.a;
            gmfVar.n = z;
            boolean z3 = true;
            if (z && gmfVar.m == null && !gmfVar.o && vs8.B(wh2Var) && fna.o() != 0 && (activityManager = (ActivityManager) wh2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                fmf fmfVar = new fmf(gmfVar, wh2Var.getContext(), new cmf(gmfVar, (byte) 1));
                gmfVar.m = fmfVar;
                wh2Var.addView(fmfVar, new ViewGroup.LayoutParams(nm.M(42.0f), nm.M(42.0f)));
            }
            fmf fmfVar2 = gmfVar.m;
            if (fmfVar2 != null) {
                if (z && !gmfVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                fmfVar2.setVisibility(i);
                fmf fmfVar3 = gmfVar.m;
                if (z && !gmfVar.o) {
                    z3 = false;
                }
                fmfVar3.setPaused(z3);
            }
            if (!z) {
                gmfVar.o();
                gmfVar.s();
            }
        }
    }
}

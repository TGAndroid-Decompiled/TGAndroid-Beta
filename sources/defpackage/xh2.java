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
public final class xh2 extends aa2 {
    public aqf H0;
    public int I0;
    public float J0;

    @Override
    public final void E(Canvas canvas) {
        if (m0()) {
            l0();
            aqf aqfVar = this.H0;
            aqfVar.p = (this.M / 2.0f) + this.C0;
            aqfVar.q = this.D0 + getPaddingTop();
        }
        super.E(canvas);
    }

    @Override
    public final CharSequence P(dc7 dc7Var) {
        if (!m0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((mfc) dc7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return fj6.V(null, null, 2131742299, nn.cloneSpans(dc7Var.v), s);
    }

    @Override
    public final int Z() {
        return -1;
    }

    @Override
    public final boolean a0(MotionEvent motionEvent, boolean z) {
        if (!super.a0(motionEvent, z)) {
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
        if (i == ex7.i4) {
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
    public final void e0(dc7 dc7Var, boolean z) {
        boolean z2;
        if (dc7Var == null) {
            return;
        }
        dc7 messageObject = getMessageObject();
        if (messageObject != dc7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = dc7Var.k;
        boolean z3 = false;
        if (message != null && (message.action instanceof mfc) && this.I0 != message.send_state) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (messageObject != null && messageObject != dc7Var && messageObject.m1 == dc7Var.m1 && m0()) {
            dc7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        if (z || z2) {
            z3 = true;
        }
        super.e0(dc7Var, z3);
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
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override
    public vb2 getItemType() {
        return vb2.L;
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
    public final defpackage.o8 k0(defpackage.dc7 r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh2.k0(dc7, boolean):o8");
    }

    public final boolean m0() {
        o8 o8Var = this.B0;
        if (o8Var != null && o8Var == this.H0) {
            return true;
        }
        return false;
    }

    public final boolean n0(float f, float f2, so1 so1Var) {
        dc7 messageObject = getMessageObject();
        if (m0() && !messageObject.c4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + nm.M(140.0f) <= f2) {
                aqf aqfVar = this.H0;
                ic9 ic9Var = aqfVar.l;
                if (aqfVar.i0 && aqfVar.j0 == null) {
                    aqfVar.i0 = false;
                    aqfVar.k0 = so1Var;
                    aqfVar.K.f(true, 0.0f);
                    aqfVar.M = false;
                    aqfVar.N = 0L;
                    aqfVar.l();
                    aqfVar.p();
                    aqfVar.t = 18.0f;
                    aqfVar.u.f();
                    ic9Var.P(true, 0.0f);
                    ic9Var.start();
                    aqfVar.H = true;
                    float f4 = aqfVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    aqfVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    aqfVar.j0.setInterpolator(i63.h);
                    aqfVar.j0.addUpdateListener(new bo1(aqfVar, f4, (byte) 9));
                    aqfVar.j0.addListener(new fkf(aqfVar, (byte) 8));
                    aqfVar.j0.start();
                    aqfVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    cn7.c0(getCurrentAccount()).e2(dc7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(getCurrentAccount()).b(this, ex7.i4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(getCurrentAccount()).n(this, ex7.i4);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zpf zpfVar;
        aqf aqfVar = this.H0;
        if (aqfVar == null) {
            zpfVar = null;
        } else {
            zpfVar = aqfVar.m;
        }
        if (zpfVar != null) {
            zpfVar.layout(0, 0, nm.M(42.0f), nm.M(42.0f));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zpf zpfVar;
        aqf aqfVar = this.H0;
        if (aqfVar == null) {
            zpfVar = null;
        } else {
            zpfVar = aqfVar.m;
        }
        if (zpfVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), 1073741824);
            zpfVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        aqf aqfVar = this.H0;
        if (aqfVar != null) {
            aqfVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override
    public final void u(dc7 dc7Var, boolean z, boolean z2) {
        int i;
        ActivityManager activityManager;
        super.u(dc7Var, z, z2);
        aqf aqfVar = this.H0;
        if (aqfVar != null) {
            xh2 xh2Var = aqfVar.a;
            aqfVar.n = z;
            boolean z3 = true;
            if (z && aqfVar.m == null && !aqfVar.o && nu8.B(xh2Var) && apa.o() != 0 && (activityManager = (ActivityManager) xh2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                zpf zpfVar = new zpf(aqfVar, xh2Var.getContext(), new wpf(aqfVar, (byte) 1));
                aqfVar.m = zpfVar;
                xh2Var.addView(zpfVar, new ViewGroup.LayoutParams(nm.M(42.0f), nm.M(42.0f)));
            }
            zpf zpfVar2 = aqfVar.m;
            if (zpfVar2 != null) {
                if (z && !aqfVar.o) {
                    i = 0;
                } else {
                    i = 8;
                }
                zpfVar2.setVisibility(i);
                zpf zpfVar3 = aqfVar.m;
                if (z && !aqfVar.o) {
                    z3 = false;
                }
                zpfVar3.setPaused(z3);
            }
            if (!z) {
                aqfVar.o();
                aqfVar.s();
            }
        }
    }
}

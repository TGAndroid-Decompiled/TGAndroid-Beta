package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.RectF;
import android.text.Spannable;
import android.text.TextPaint;
import android.view.Menu;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
public final class wa8 extends ChatActivityEnterView {
    public ValueAnimator A9;
    public int B9;
    public int C9;
    public int D9;
    public final xb8 E9;

    public wa8(xb8 xb8Var, Activity activity, xb8 xb8Var2, vv0 vv0Var) {
        super(activity, xb8Var2, null, true, vv0Var);
        this.E9 = xb8Var;
    }

    public final void C3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa8.C3():void");
    }

    @Override
    public final void H0(Menu menu) {
        wu1.M6(menu, null, false, !this.E9.s1.f, true, true);
    }

    @Override
    public final boolean L1() {
        long messageMinPrice;
        int i;
        int i2;
        if (this.s2.getAlpha() < 0.5f) {
            v1();
            return false;
        }
        xb8 xb8Var = this.E9;
        if (xb8Var.s1.f) {
            long j = xb8Var.o3;
            messageMinPrice = xb8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence k0 = z77.k0(textWithEntities, false, false, new TextPaint());
            int length = k0.length();
            int[] iArr = gg7.w1(xb8Var.g2).Z3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.f0;
                if (numberTextView != null) {
                    pm.F3(3.5f, numberTextView, null);
                    try {
                        this.f0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!xb8Var.p0(true)) {
                if (k0 instanceof Spannable) {
                    Spannable spannable = (Spannable) k0;
                    i2 = ((pn[]) spannable.getSpans(0, k0.length(), pn.class)).length + ((tx3[]) spannable.getSpans(0, k0.length(), tx3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > pj5.b(xb8Var.g2, i3, 2) || k0.length() > pj5.b(xb8Var.g2, i3, 1)) {
                    xb8Var.B0();
                    return false;
                }
            }
            xb8Var.p0.n(textWithEntities, max);
            this.I0.setText("");
            pm.x1(this);
            xb8Var.o3 = 0L;
            xb8Var.b0(true);
            R(true);
            return true;
        }
        return super.L1();
    }

    @Override
    public final void L2(int i, boolean z) {
        super.L2(i, z);
        C3();
    }

    @Override
    public final boolean M1(boolean z, int i, int i2, long j, boolean z2) {
        xb8 xb8Var = this.E9;
        if (gg7.w1(xb8Var.g2).B2()) {
            rzg.b(xb8Var.g2);
            return false;
        }
        return super.M1(z, i, i2, j, z2);
    }

    @Override
    public final void Q2(boolean z) {
        boolean z2;
        xb8 xb8Var = this.E9;
        if (!xb8Var.j1 && !xb8Var.k1) {
            z2 = false;
        } else {
            z2 = true;
        }
        R2(z2, z);
    }

    @Override
    public final void Z1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.E9.K1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.Z1(f, f2, f3, z);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = pm.P;
            float width = getWidth();
            xb8 xb8Var = this.E9;
            if (xb8Var.M1 != null) {
                f = this.H * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = xb8Var.M1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = xb8Var.M1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        xb8Var.S0();
                    }
                    xb8Var.M1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = xb8Var.M1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = xb8Var.M1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void e1() {
        C3();
    }

    @Override
    public final int getMessagesCount() {
        if (this.E9.s1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        xb8 xb8Var = this.E9;
        if (xb8Var.s1.f) {
            messageMinPrice = xb8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, xb8Var.o3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean n2(Runnable runnable) {
        this.E9.X(runnable);
        return true;
    }

    @Override
    public final void o1(int i, int i2) {
        xb8 xb8Var = this.E9;
        if (xb8Var.F1 != null) {
            this.f4 = true;
            this.C9 = this.I0.getMeasuredHeight();
            this.D9 = this.I0.getScrollY();
            invalidate();
            xb8Var.invalidate();
            this.B9 = xb8Var.F1.getBackgroundTop();
        }
    }

    @Override
    public final boolean x() {
        return this.E9.p0(true);
    }
}

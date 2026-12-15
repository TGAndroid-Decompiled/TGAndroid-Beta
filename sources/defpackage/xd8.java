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
public final class xd8 extends ChatActivityEnterView {
    public ValueAnimator V7;
    public int W7;
    public int X7;
    public int Y7;
    public final ef8 Z7;

    public xd8(ef8 ef8Var, Activity activity, ef8 ef8Var2, yv0 yv0Var) {
        super(activity, ef8Var2, null, true, yv0Var);
        this.Z7 = ef8Var;
    }

    @Override
    public final void B2(int i, boolean z) {
        super.B2(i, z);
        V2();
    }

    @Override
    public final boolean D1() {
        long messageMinPrice;
        int i;
        int i2;
        if (this.p2.getAlpha() < 0.5f) {
            n1();
            return false;
        }
        ef8 ef8Var = this.Z7;
        if (ef8Var.p1.f) {
            long j = ef8Var.l3;
            messageMinPrice = ef8Var.getMessageMinPrice();
            long max = Math.max(j, messageMinPrice);
            TLRPC.TL_textWithEntities textWithEntities = getTextWithEntities();
            CharSequence j0 = ab7.j0(textWithEntities, false, false, new TextPaint());
            int length = j0.length();
            int[] iArr = lj7.s1(ef8Var.d2).W3;
            if (iArr != null && iArr.length > 2) {
                i = iArr[2];
            } else {
                i = 400;
            }
            if (length > i) {
                NumberTextView numberTextView = this.c0;
                if (numberTextView != null) {
                    bm.D3(3.5f, numberTextView, null);
                    try {
                        this.c0.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            if (!ef8Var.p0(true)) {
                if (j0 instanceof Spannable) {
                    Spannable spannable = (Spannable) j0;
                    i2 = ((bn[]) spannable.getSpans(0, j0.length(), bn.class)).length + ((ny3[]) spannable.getSpans(0, j0.length(), ny3.class)).length;
                } else {
                    i2 = 0;
                }
                int i3 = (int) max;
                if (i2 > nm5.b(ef8Var.d2, i3, 2) || j0.length() > nm5.b(ef8Var.d2, i3, 1)) {
                    ef8Var.B0();
                    return false;
                }
            }
            ef8Var.m0.n(textWithEntities, max);
            this.F0.setText("");
            bm.w1(this);
            ef8Var.l3 = 0L;
            ef8Var.b0(true);
            Q(true);
            return true;
        }
        return super.D1();
    }

    @Override
    public final void E0(Menu menu) {
        gw1.D6(menu, null, false, !this.Z7.p1.f, true, true);
    }

    @Override
    public final boolean E1(boolean z, int i, int i2, long j, boolean z2) {
        ef8 ef8Var = this.Z7;
        if (lj7.s1(ef8Var.d2).x2()) {
            i5.b(ef8Var.d2);
            return false;
        }
        return super.E1(z, i, i2, j, z2);
    }

    @Override
    public final void F2(boolean z) {
        boolean z2;
        ef8 ef8Var = this.Z7;
        if (!ef8Var.g1 && !ef8Var.h1) {
            z2 = false;
        } else {
            z2 = true;
        }
        G2(z2, z);
    }

    @Override
    public final void R1(float f, float f2, float f3, boolean z) {
        LinearLayout linearLayout = this.Z7.H1;
        if (linearLayout != null) {
            linearLayout.setTranslationX((1.0f - f3) * f);
        }
        super.R1(f, f2, f3, z);
    }

    public final void V2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd8.V2():void");
    }

    @Override
    public final void X0() {
        V2();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        TextView textView;
        TextView textView2;
        if (!isEnabled()) {
            RectF rectF = bm.P;
            float width = getWidth();
            ef8 ef8Var = this.Z7;
            if (ef8Var.J1 != null) {
                f = this.E * 1.5f;
            } else {
                f = 0.0f;
            }
            rectF.set(0.0f, 0.0f, width + f, getHeight());
            boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (contains && (textView2 = ef8Var.J1) != null) {
                    textView2.setPressed(true);
                }
            } else if (motionEvent.getAction() == 1) {
                TextView textView3 = ef8Var.J1;
                if (textView3 != null) {
                    if (contains && textView3.isPressed()) {
                        ef8Var.S0();
                    }
                    ef8Var.J1.setPressed(false);
                }
            } else if (motionEvent.getAction() == 3 && (textView = ef8Var.J1) != null) {
                textView.setPressed(false);
            }
            TextView textView4 = ef8Var.J1;
            if (textView4 == null || !textView4.isPressed()) {
                return false;
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean f2(Runnable runnable) {
        this.Z7.X(runnable);
        return true;
    }

    @Override
    public final void g1(int i, int i2) {
        ef8 ef8Var = this.Z7;
        if (ef8Var.C1 != null) {
            this.c4 = true;
            this.X7 = this.F0.getMeasuredHeight();
            this.Y7 = this.F0.getScrollY();
            invalidate();
            ef8Var.invalidate();
            this.W7 = ef8Var.C1.getBackgroundTop();
        }
    }

    @Override
    public final int getMessagesCount() {
        if (this.Z7.p1.f) {
            return 1;
        }
        return super.getMessagesCount();
    }

    @Override
    public final long getStarsPrice() {
        long messageMinPrice;
        ef8 ef8Var = this.Z7;
        if (ef8Var.p1.f) {
            messageMinPrice = ef8Var.getMessageMinPrice();
            return Math.max(messageMinPrice, ef8Var.l3);
        }
        return super.getStarsPrice();
    }

    @Override
    public final boolean w() {
        return this.Z7.p0(true);
    }
}

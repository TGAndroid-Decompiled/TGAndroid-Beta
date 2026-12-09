package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ys1 extends ChatActivityEnterView {
    public int X7;
    public int Y7;
    public int Z7;
    public final kw1 a8;

    public ys1(kw1 kw1Var, Activity activity, hva hvaVar, kw1 kw1Var2, boolean z, iwb iwbVar) {
        super(activity, hvaVar, kw1Var2, z, iwbVar);
        this.a8 = kw1Var;
    }

    @Override
    public final void Q0(boolean z) {
        super.Q0(z);
        kw1 kw1Var = this.a8;
        sn1 sn1Var = kw1Var.lc;
        if (sn1Var != null) {
            bm.f3(sn1Var);
            kw1Var.lc = null;
        }
    }

    public final void U2() {
        a aVar;
        t63 t63Var;
        t63 t63Var2;
        kw1 kw1Var = this.a8;
        aVar = ((e) kw1Var).actionBar;
        if (!aVar.C() && !kw1Var.b8()) {
            int backgroundTop = getBackgroundTop();
            int i = kw1Var.d0;
            if (i != 0 && backgroundTop != i && this.X7 == kw1Var.m1.getMeasuredHeight()) {
                int i2 = (this.I2 + kw1Var.d0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = kw1Var.O9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    kw1Var.O9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                kw1Var.O9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ys1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ys1 ys1Var = this.b;
                        switch (b) {
                            case 0:
                                kw1 kw1Var2 = ys1Var.a8;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ys1Var.setAnimatedTop((int) floatValue);
                                View view2 = ys1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ys1Var.v2.setTranslationY(((1.0f - ys1Var.getTopViewEnterProgress()) * ys1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    kw1Var2.N7();
                                    kw1Var2.P7();
                                }
                                ys1Var.n2.invalidate();
                                ys1Var.invalidate();
                                return;
                            default:
                                ys1Var.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                kw1Var.O9.addListener(new l91(this, (byte) 8));
                kw1Var.O9.setDuration(G0());
                ValueAnimator valueAnimator2 = kw1Var.O9;
                t63 t63Var3 = zc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (t63Var2 = this.G1) != null) {
                    t63Var3 = t63Var2;
                }
                valueAnimator2.setInterpolator(t63Var3);
                kw1Var.O9.setStartDelay(getLineAnimationDelay());
                if (!kw1Var.N9) {
                    kw1Var.O9.start();
                }
                kw1Var.N7();
                kw1Var.P7();
                kw1Var.d0 = 0;
            } else if (this.X7 != kw1Var.m1.getMeasuredHeight()) {
                kw1Var.d0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.Z7 - this.F0.getScrollY()) + (this.Y7 - this.F0.getMeasuredHeight());
                ez1 ez1Var = this.F0;
                ez1Var.setOffsetY(ez1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ys1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        ys1 ys1Var = this.b;
                        switch (b) {
                            case 0:
                                kw1 kw1Var2 = ys1Var.a8;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ys1Var.setAnimatedTop((int) floatValue);
                                View view2 = ys1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ys1Var.v2.setTranslationY(((1.0f - ys1Var.getTopViewEnterProgress()) * ys1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    kw1Var2.N7();
                                    kw1Var2.P7();
                                }
                                ys1Var.n2.invalidate();
                                ys1Var.invalidate();
                                return;
                            default:
                                ys1Var.F0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = kw1Var.P9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                kw1Var.P9 = ofFloat2;
                ofFloat2.setDuration(G0());
                t63 t63Var4 = zc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (t63Var = this.G1) != null) {
                    t63Var4 = t63Var;
                }
                ofFloat2.setInterpolator(t63Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.X7 = kw1Var.m1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = kw1Var.P9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = kw1Var.O9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        kw1Var.d0 = 0;
        this.c4 = false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void e1(float f) {
        this.a8.C5();
    }

    @Override
    public final void g1(int i, int i2) {
        a aVar;
        a aVar2;
        kw1 kw1Var = this.a8;
        if (kw1Var.a0 != null) {
            if (kw1Var.A0 != null) {
                if (kw1Var.db <= 0.0f) {
                    aVar = ((e) kw1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) kw1Var).actionBar;
                        if (aVar2.C()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.c4 = true;
            this.Y7 = this.F0.getMeasuredHeight();
            this.Z7 = this.F0.getScrollY();
            kw1Var.m1.invalidate();
            kw1Var.d0 = kw1Var.a0.getBackgroundTop();
        }
    }

    @Override
    public final void n1() {
        if (this.a8.eb != null) {
            return;
        }
        super.n1();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a8.Tc();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() != 1.0f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        kw1 kw1Var = this.a8;
        duf dufVar = kw1Var.Gd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !kw1Var.wd) {
            z2 = true;
        }
        dufVar.s(1, z, z2);
        kw1Var.Tc();
    }

    @Override
    public final boolean t1() {
        if (!this.a8.f6) {
            return false;
        }
        return true;
    }
}

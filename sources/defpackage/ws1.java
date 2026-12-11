package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ws1 extends ChatActivityEnterView {
    public int X7;
    public int Y7;
    public int Z7;
    public final hw1 a8;

    public ws1(hw1 hw1Var, Activity activity, bva bvaVar, hw1 hw1Var2, boolean z, ewb ewbVar) {
        super(activity, bvaVar, hw1Var2, z, ewbVar);
        this.a8 = hw1Var;
    }

    @Override
    public final void Q0(boolean z) {
        super.Q0(z);
        hw1 hw1Var = this.a8;
        pn1 pn1Var = hw1Var.pc;
        if (pn1Var != null) {
            am.f3(pn1Var);
            hw1Var.pc = null;
        }
    }

    public final void V2() {
        a aVar;
        r63 r63Var;
        r63 r63Var2;
        hw1 hw1Var = this.a8;
        aVar = ((e) hw1Var).actionBar;
        if (!aVar.C() && !hw1Var.c8()) {
            int backgroundTop = getBackgroundTop();
            int i = hw1Var.d0;
            if (i != 0 && backgroundTop != i && this.X7 == hw1Var.m1.getMeasuredHeight()) {
                int i2 = (this.I2 + hw1Var.d0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = hw1Var.O9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    hw1Var.O9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                hw1Var.O9 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ws1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b = r2;
                        ws1 ws1Var = this.b;
                        switch (b) {
                            case 0:
                                hw1 hw1Var2 = ws1Var.a8;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ws1Var.setAnimatedTop((int) floatValue);
                                View view2 = ws1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    hw1Var2.O7();
                                    hw1Var2.Q7();
                                }
                                ws1Var.n2.invalidate();
                                ws1Var.invalidate();
                                return;
                            default:
                                ws1Var.F0.setOffsetY(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                hw1Var.O9.addListener(new l91(this, (byte) 8));
                hw1Var.O9.setDuration(G0());
                ValueAnimator valueAnimator2 = hw1Var.O9;
                r63 r63Var3 = xc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (r63Var2 = this.G1) != null) {
                    r63Var3 = r63Var2;
                }
                valueAnimator2.setInterpolator(r63Var3);
                hw1Var.O9.setStartDelay(getLineAnimationDelay());
                if (!hw1Var.N9) {
                    hw1Var.O9.start();
                }
                hw1Var.O7();
                hw1Var.Q7();
                hw1Var.d0 = 0;
            } else if (this.X7 != hw1Var.m1.getMeasuredHeight()) {
                hw1Var.d0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.Z7 - this.F0.getScrollY()) + (this.Y7 - this.F0.getMeasuredHeight());
                az1 az1Var = this.F0;
                az1Var.setOffsetY(az1Var.getOffsetY() - scrollY);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.F0.getOffsetY(), 0.0f);
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final ws1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                        byte b = r2;
                        ws1 ws1Var = this.b;
                        switch (b) {
                            case 0:
                                hw1 hw1Var2 = ws1Var.a8;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ws1Var.setAnimatedTop((int) floatValue);
                                View view2 = ws1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    hw1Var2.O7();
                                    hw1Var2.Q7();
                                }
                                ws1Var.n2.invalidate();
                                ws1Var.invalidate();
                                return;
                            default:
                                ws1Var.F0.setOffsetY(((Float) valueAnimator22.getAnimatedValue()).floatValue());
                                return;
                        }
                    }
                });
                ValueAnimator valueAnimator3 = hw1Var.P9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                hw1Var.P9 = ofFloat2;
                ofFloat2.setDuration(G0());
                r63 r63Var4 = xc2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (r63Var = this.G1) != null) {
                    r63Var4 = r63Var;
                }
                ofFloat2.setInterpolator(r63Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.X7 = hw1Var.m1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = hw1Var.P9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = hw1Var.O9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        hw1Var.d0 = 0;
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
        this.a8.D5();
    }

    @Override
    public final void g1(int i, int i2) {
        a aVar;
        a aVar2;
        hw1 hw1Var = this.a8;
        if (hw1Var.a0 != null) {
            if (hw1Var.A0 != null) {
                if (hw1Var.hb <= 0.0f) {
                    aVar = ((e) hw1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) hw1Var).actionBar;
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
            hw1Var.m1.invalidate();
            hw1Var.d0 = hw1Var.a0.getBackgroundTop();
        }
    }

    @Override
    public final void n1() {
        if (this.a8.ib != null) {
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
        this.a8.Uc();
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
        hw1 hw1Var = this.a8;
        vtf vtfVar = hw1Var.Kd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !hw1Var.Ad) {
            z2 = true;
        }
        vtfVar.s(1, z, z2);
        hw1Var.Uc();
    }

    @Override
    public final boolean t1() {
        if (!this.a8.f6) {
            return false;
        }
        return true;
    }
}

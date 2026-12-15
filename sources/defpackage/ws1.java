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
    public int V7;
    public int W7;
    public int X7;
    public final gw1 Y7;

    public ws1(gw1 gw1Var, Activity activity, nwa nwaVar, gw1 gw1Var2, boolean z, ayb aybVar) {
        super(activity, nwaVar, gw1Var2, z, aybVar);
        this.Y7 = gw1Var;
    }

    @Override
    public final void Q0(boolean z) {
        super.Q0(z);
        gw1 gw1Var = this.Y7;
        on1 on1Var = gw1Var.oc;
        if (on1Var != null) {
            bm.f3(on1Var);
            gw1Var.oc = null;
        }
    }

    public final void V2() {
        a aVar;
        f73 f73Var;
        f73 f73Var2;
        gw1 gw1Var = this.Y7;
        aVar = ((e) gw1Var).actionBar;
        if (!aVar.C() && !gw1Var.Y7()) {
            int backgroundTop = getBackgroundTop();
            int i = gw1Var.d0;
            if (i != 0 && backgroundTop != i && this.V7 == gw1Var.m1.getMeasuredHeight()) {
                int i2 = (this.I2 + gw1Var.d0) - backgroundTop;
                setAnimatedTop(i2);
                this.n2.invalidate();
                ValueAnimator valueAnimator = gw1Var.O9;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    gw1Var.O9.cancel();
                }
                View view = this.v2;
                if (view != null && view.getVisibility() == 0) {
                    this.v2.setTranslationY(((1.0f - getTopViewEnterProgress()) * this.v2.getLayoutParams().height) + this.I2);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(i2, 0.0f);
                gw1Var.O9 = ofFloat;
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
                                gw1 gw1Var2 = ws1Var.Y7;
                                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ws1Var.setAnimatedTop((int) floatValue);
                                View view2 = ws1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    gw1Var2.K7();
                                    gw1Var2.M7();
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
                gw1Var.O9.addListener(new o91(this, (byte) 8));
                gw1Var.O9.setDuration(G0());
                ValueAnimator valueAnimator2 = gw1Var.O9;
                f73 f73Var3 = cd2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (f73Var2 = this.G1) != null) {
                    f73Var3 = f73Var2;
                }
                valueAnimator2.setInterpolator(f73Var3);
                gw1Var.O9.setStartDelay(getLineAnimationDelay());
                if (!gw1Var.N9) {
                    gw1Var.O9.start();
                }
                gw1Var.K7();
                gw1Var.M7();
                gw1Var.d0 = 0;
            } else if (this.V7 != gw1Var.m1.getMeasuredHeight()) {
                gw1Var.d0 = 0;
            }
            if (this.c4) {
                float scrollY = (this.X7 - this.F0.getScrollY()) + (this.W7 - this.F0.getMeasuredHeight());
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
                                gw1 gw1Var2 = ws1Var.Y7;
                                float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                ws1Var.setAnimatedTop((int) floatValue);
                                View view2 = ws1Var.v2;
                                if (view2 != null && view2.getVisibility() == 0) {
                                    ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + floatValue);
                                } else {
                                    gw1Var2.K7();
                                    gw1Var2.M7();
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
                ValueAnimator valueAnimator3 = gw1Var.P9;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                gw1Var.P9 = ofFloat2;
                ofFloat2.setDuration(G0());
                f73 f73Var4 = cd2.V;
                if (this.F1 > 0 && SystemClock.uptimeMillis() < this.F1 && (f73Var = this.G1) != null) {
                    f73Var4 = f73Var;
                }
                ofFloat2.setInterpolator(f73Var4);
                ofFloat2.setStartDelay(getLineAnimationDelay());
                ofFloat2.start();
                this.c4 = false;
            }
            this.V7 = gw1Var.m1.getMeasuredHeight();
            return;
        }
        ValueAnimator valueAnimator4 = gw1Var.P9;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = gw1Var.O9;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        gw1Var.d0 = 0;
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
        this.Y7.B5();
    }

    @Override
    public final void g1(int i, int i2) {
        a aVar;
        a aVar2;
        gw1 gw1Var = this.Y7;
        if (gw1Var.a0 != null) {
            if (gw1Var.A0 != null) {
                if (gw1Var.gb <= 0.0f) {
                    aVar = ((e) gw1Var).actionBar;
                    if (aVar != null) {
                        aVar2 = ((e) gw1Var).actionBar;
                        if (aVar2.C()) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.c4 = true;
            this.W7 = this.F0.getMeasuredHeight();
            this.X7 = this.F0.getScrollY();
            gw1Var.m1.invalidate();
            gw1Var.d0 = gw1Var.a0.getBackgroundTop();
        }
    }

    @Override
    public final void n1() {
        if (this.Y7.hb != null) {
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
        this.Y7.Rc();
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
        gw1 gw1Var = this.Y7;
        awf awfVar = gw1Var.Jd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0 && !gw1Var.zd) {
            z2 = true;
        }
        awfVar.s(1, z, z2);
        gw1Var.Rc();
    }

    @Override
    public final boolean t1() {
        if (!this.Y7.f6) {
            return false;
        }
        return true;
    }
}

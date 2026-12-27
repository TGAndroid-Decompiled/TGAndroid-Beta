package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wd0 extends b6b {
    public final ai9 a0;
    public final ge0 b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final ge0 g0;

    public wd0(ge0 ge0Var, Context context) {
        super(context, null);
        this.g0 = ge0Var;
        this.b0 = ge0Var;
        this.a0 = new ai9((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        n4b n4bVar;
        n4b n4bVar2;
        ea5 ea5Var;
        n4b n4bVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        ge0 ge0Var = this.g0;
        if (!ge0Var.W) {
            float f2 = ge0Var.Q;
            Paint paint = ge0Var.R;
            if (f2 > 0.0f) {
                paint.setColor(ge0Var.getThemedColor(ord.U6));
                paint.setAlpha((int) (ge0Var.Q * 255.0f));
                float measuredWidth = getMeasuredWidth();
                n4bVar3 = ((e) ge0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, n4bVar3.getMeasuredHeight(), paint);
            }
            if (!ge0Var.h) {
                canvas.save();
                float x = ge0Var.a.getX() + ge0Var.r.getX();
                float y = ge0Var.a.getY() + ge0Var.r.getY();
                int i = ge0Var.d - ge0Var.c;
                float V1 = an.V1(y, an.m + ((a.getCurrentActionBarHeight() - ge0Var.c) >> 1), ge0Var.Q);
                canvas.translate(x, V1);
                ge0Var.a.draw(canvas);
                xd0 xd0Var = ge0Var.a;
                ge0 ge0Var2 = xd0Var.S;
                xd0Var.J = x;
                xd0Var.K = V1;
                float f3 = xd0Var.s.c;
                if (xd0Var.L != x || xd0Var.M != V1 || xd0Var.N != xd0Var.H || xd0Var.O != xd0Var.y || xd0Var.P != f3 || xd0Var.Q != xd0Var.f || xd0Var.R != xd0Var.h) {
                    xd0Var.L = x;
                    xd0Var.M = V1;
                    xd0Var.N = xd0Var.H;
                    xd0Var.O = xd0Var.y;
                    xd0Var.P = f3;
                    xd0Var.Q = xd0Var.f;
                    xd0Var.R = xd0Var.h;
                    ea5Var = ((e) ge0Var2).glassEngine;
                    ea5Var.g();
                }
                ge0Var2.C0();
                RectF rectF = an.P;
                float f4 = i / 2.0f;
                rectF.set(x, V1 - (ge0Var.I * f4), ge0Var.a.getMeasuredWidth() + x, (f4 * ge0Var.I) + ge0Var.a.getMeasuredHeight() + V1);
                xd0 xd0Var2 = ge0Var.a;
                float f5 = x + xd0Var2.H;
                float f6 = V1 + xd0Var2.I;
                xd1 xd1Var = ge0Var.N;
                float f7 = xd0Var2.y;
                xd1Var.getClass();
                rectF.set((int) (f5 - f7), (int) (f6 - f7), (int) (f5 + f7), (int) (f6 + f7));
                xd1Var.i = false;
                xd1Var.c = 0;
                xd1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            if (ge0Var.e.getVisibility() == 0) {
                f = ge0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f8 = 1.0f - f;
            if (f8 > 0.0f && !ge0Var.h) {
                int i2 = (f8 > 1.0f ? 1 : (f8 == 1.0f ? 0 : -1));
                if (i2 < 0) {
                    float measuredWidth2 = getMeasuredWidth();
                    n4bVar2 = ((e) ge0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, n4bVar2.getBottom(), (int) (f8 * 255.0f));
                }
                n4bVar = ((e) ge0Var).simpleActionBar;
                super.drawChild(canvas, n4bVar, getDrawingTime());
                if (i2 < 0) {
                    canvas.restore();
                }
            }
        }
        if (ge0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n4b n4bVar;
        ge0 ge0Var = this.g0;
        n4bVar = ((e) ge0Var).simpleActionBar;
        if (view == n4bVar && !ge0Var.W) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.g0.Q == 0.0f) {
            return false;
        }
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        float f;
        n4b n4bVar;
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        ge0 ge0Var = this.g0;
        float f2 = 0.0f;
        if (z != ge0Var.W) {
            ge0Var.W = z;
            an.F2(ge0Var.a);
            an.Z2(ge0Var.getParentActivity(), ge0Var.getClassGuid());
            if (ge0Var.W) {
                ge0Var.x0(false, 0.0f);
                ge0Var.a.setExpanded(false);
                addView(ge0Var.a, 0, tzg.c(-1.0f, -1));
            } else {
                ge0Var.r.addView(ge0Var.a, 0, tzg.c(-2.0f, -1));
            }
            an.a3(ge0Var.getParentActivity(), ge0Var.getClassGuid());
        }
        if (ge0Var.W) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) ge0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) ge0Var.y.getLayoutParams()).rightMargin = an.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) ge0Var.Y.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.X.getLayoutParams()).topMargin = an.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).bottomMargin = an.M(64.0f);
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) ge0Var.y.getLayoutParams()).rightMargin = an.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ge0Var.Y.getLayoutParams()).topMargin = an.M(10.0f);
            ((ViewGroup.MarginLayoutParams) ge0Var.X.getLayoutParams()).topMargin = an.M(18.0f);
        }
        boolean z3 = ge0Var.O;
        if (this.f >= an.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ge0Var.O = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (ge0Var.O) {
                n4bVar = ((e) ge0Var).simpleActionBar;
                i3 = an.M(8.0f) + n4bVar.getMeasuredHeight() + (-ge0Var.b.getTop());
            } else {
                i3 = 0;
            }
            csd csdVar = ge0Var.r;
            csdVar.setTranslationY((csdVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) ge0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = ge0Var.O;
            if (!ge0Var.W) {
                float f3 = ge0Var.Q;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ge0Var.P = ValueAnimator.ofFloat(f3, f);
                float f4 = ((ge0Var.d - ge0Var.c) - an.m) * ge0Var.I;
                if (z4) {
                    ge0Var.a.setExpanded(false);
                    f4 = ge0Var.r.getTranslationY();
                } else {
                    f2 = ge0Var.r.getTranslationY();
                }
                if (ge0Var.J && !z4) {
                    ge0Var.a.setExpanded(true);
                } else {
                    ge0Var.J = false;
                }
                ge0Var.P.addUpdateListener(new ae0(ge0Var, f4, f2, z4));
                ge0Var.P.addListener(new ud0(ge0Var, (byte) 1));
                ge0Var.P.setDuration(250L);
                ge0Var.P.setInterpolator(kb.w);
                ge0Var.P.start();
            }
        }
        super.onMeasure(i, i2);
        ge0Var.c = ge0Var.a.getMeasuredHeight();
        ge0Var.d = ge0Var.a.getMeasuredWidth();
    }

    @Override
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        ge0 ge0Var = this.b0;
        if (ge0Var.Q <= 0.0f && !ge0Var.W && i2 > 0 && ge0Var.I > 0.0f) {
            ge0Var.s0();
            ge0Var.x0(true, Utilities.i(ge0Var.I - (i2 / ge0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ge0 ge0Var = this.b0;
        if (ge0Var.Q <= 0.0f && !ge0Var.W && i4 != 0) {
            ge0Var.s0();
            ge0Var.x0(true, Utilities.i(ge0Var.I - (i4 / ge0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.b = i;
        this.b0.s0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ge0 ge0Var = this.b0;
        if (ge0Var.Q <= 0.0f && !ge0Var.W) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.a0.b = 0;
        ge0 ge0Var = this.b0;
        if (ge0Var.I > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        ge0Var.v0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        ge0 ge0Var = this.g0;
        if (!ge0Var.N.b(motionEvent)) {
            if (!ge0Var.W) {
                if (motionEvent.getAction() == 0) {
                    zd0 zd0Var = ge0Var.b;
                    Rect rect = an.Q;
                    zd0Var.getHitRect(rect);
                    rect.offset(0, (int) ge0Var.r.getY());
                    if (ge0Var.Q == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.c0 = true;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.c0) || this.d0)) {
                    float f = this.f0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > an.e) {
                            this.c0 = false;
                            this.d0 = true;
                            this.e0 = ge0Var.I;
                            motionEvent.getX();
                            this.f0 = motionEvent.getY();
                        }
                    } else {
                        ge0Var.x0(true, Utilities.i(((-(f - motionEvent.getY())) / ge0Var.d) + this.e0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.d0) {
                        if (ge0Var.I > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ge0Var.v0(z, false, false);
                    }
                    this.c0 = false;
                    this.d0 = false;
                }
            }
            if (!this.d0 && !super.onTouchEvent(motionEvent) && !this.c0) {
                return false;
            }
        }
        return true;
    }
}

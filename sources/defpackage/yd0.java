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
public final class yd0 extends j5b {
    public final gh9 a0;
    public final ie0 b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final ie0 g0;

    public yd0(ie0 ie0Var, Context context) {
        super(context, null);
        this.g0 = ie0Var;
        this.b0 = ie0Var;
        this.a0 = new gh9((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        v3b v3bVar;
        v3b v3bVar2;
        ia5 ia5Var;
        v3b v3bVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        ie0 ie0Var = this.g0;
        if (!ie0Var.W) {
            float f2 = ie0Var.Q;
            Paint paint = ie0Var.R;
            if (f2 > 0.0f) {
                paint.setColor(ie0Var.getThemedColor(d7c.U6));
                paint.setAlpha((int) (ie0Var.Q * 255.0f));
                float measuredWidth = getMeasuredWidth();
                v3bVar3 = ((e) ie0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, v3bVar3.getMeasuredHeight(), paint);
            }
            if (!ie0Var.h) {
                canvas.save();
                float x = ie0Var.a.getX() + ie0Var.r.getX();
                float y = ie0Var.a.getY() + ie0Var.r.getY();
                int i = ie0Var.d - ie0Var.c;
                float V1 = cn.V1(y, cn.m + ((a.getCurrentActionBarHeight() - ie0Var.c) >> 1), ie0Var.Q);
                canvas.translate(x, V1);
                ie0Var.a.draw(canvas);
                zd0 zd0Var = ie0Var.a;
                ie0 ie0Var2 = zd0Var.S;
                zd0Var.J = x;
                zd0Var.K = V1;
                float f3 = zd0Var.s.c;
                if (zd0Var.L != x || zd0Var.M != V1 || zd0Var.N != zd0Var.H || zd0Var.O != zd0Var.y || zd0Var.P != f3 || zd0Var.Q != zd0Var.f || zd0Var.R != zd0Var.h) {
                    zd0Var.L = x;
                    zd0Var.M = V1;
                    zd0Var.N = zd0Var.H;
                    zd0Var.O = zd0Var.y;
                    zd0Var.P = f3;
                    zd0Var.Q = zd0Var.f;
                    zd0Var.R = zd0Var.h;
                    ia5Var = ((e) ie0Var2).glassEngine;
                    ia5Var.g();
                }
                ie0Var2.C0();
                RectF rectF = cn.P;
                float f4 = i / 2.0f;
                rectF.set(x, V1 - (ie0Var.I * f4), ie0Var.a.getMeasuredWidth() + x, (f4 * ie0Var.I) + ie0Var.a.getMeasuredHeight() + V1);
                zd0 zd0Var2 = ie0Var.a;
                float f5 = x + zd0Var2.H;
                float f6 = V1 + zd0Var2.I;
                be1 be1Var = ie0Var.N;
                float f7 = zd0Var2.y;
                be1Var.getClass();
                rectF.set((int) (f5 - f7), (int) (f6 - f7), (int) (f5 + f7), (int) (f6 + f7));
                be1Var.i = false;
                be1Var.c = 0;
                be1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            if (ie0Var.e.getVisibility() == 0) {
                f = ie0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f8 = 1.0f - f;
            if (f8 > 0.0f && !ie0Var.h) {
                int i2 = (f8 > 1.0f ? 1 : (f8 == 1.0f ? 0 : -1));
                if (i2 < 0) {
                    float measuredWidth2 = getMeasuredWidth();
                    v3bVar2 = ((e) ie0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, v3bVar2.getBottom(), (int) (f8 * 255.0f));
                }
                v3bVar = ((e) ie0Var).simpleActionBar;
                super.drawChild(canvas, v3bVar, getDrawingTime());
                if (i2 < 0) {
                    canvas.restore();
                }
            }
        }
        if (ie0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v3b v3bVar;
        ie0 ie0Var = this.g0;
        v3bVar = ((e) ie0Var).simpleActionBar;
        if (view == v3bVar && !ie0Var.W) {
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
        v3b v3bVar;
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        ie0 ie0Var = this.g0;
        float f2 = 0.0f;
        if (z != ie0Var.W) {
            ie0Var.W = z;
            cn.F2(ie0Var.a);
            cn.Y2(ie0Var.getParentActivity(), ie0Var.getClassGuid());
            if (ie0Var.W) {
                ie0Var.x0(false, 0.0f);
                ie0Var.a.setExpanded(false);
                addView(ie0Var.a, 0, eff.c(-1.0f, -1));
            } else {
                ie0Var.r.addView(ie0Var.a, 0, eff.c(-2.0f, -1));
            }
            cn.Z2(ie0Var.getParentActivity(), ie0Var.getClassGuid());
        }
        if (ie0Var.W) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) ie0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) ie0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) ie0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) ie0Var.y.getLayoutParams()).rightMargin = cn.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) ie0Var.Y.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ie0Var.X.getLayoutParams()).topMargin = cn.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) ie0Var.r.getLayoutParams()).bottomMargin = cn.M(64.0f);
            ((ViewGroup.MarginLayoutParams) ie0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) ie0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) ie0Var.y.getLayoutParams()).rightMargin = cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) ie0Var.Y.getLayoutParams()).topMargin = cn.M(10.0f);
            ((ViewGroup.MarginLayoutParams) ie0Var.X.getLayoutParams()).topMargin = cn.M(18.0f);
        }
        boolean z3 = ie0Var.O;
        if (this.f >= cn.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ie0Var.O = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (ie0Var.O) {
                v3bVar = ((e) ie0Var).simpleActionBar;
                i3 = cn.M(8.0f) + v3bVar.getMeasuredHeight() + (-ie0Var.b.getTop());
            } else {
                i3 = 0;
            }
            r7c r7cVar = ie0Var.r;
            r7cVar.setTranslationY((r7cVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) ie0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) ie0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = ie0Var.O;
            if (!ie0Var.W) {
                float f3 = ie0Var.Q;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ie0Var.P = ValueAnimator.ofFloat(f3, f);
                float f4 = ((ie0Var.d - ie0Var.c) - cn.m) * ie0Var.I;
                if (z4) {
                    ie0Var.a.setExpanded(false);
                    f4 = ie0Var.r.getTranslationY();
                } else {
                    f2 = ie0Var.r.getTranslationY();
                }
                if (ie0Var.J && !z4) {
                    ie0Var.a.setExpanded(true);
                } else {
                    ie0Var.J = false;
                }
                ie0Var.P.addUpdateListener(new ce0(ie0Var, f4, f2, z4));
                ie0Var.P.addListener(new wd0(ie0Var, (byte) 1));
                ie0Var.P.setDuration(250L);
                ie0Var.P.setInterpolator(kb.w);
                ie0Var.P.start();
            }
        }
        super.onMeasure(i, i2);
        ie0Var.c = ie0Var.a.getMeasuredHeight();
        ie0Var.d = ie0Var.a.getMeasuredWidth();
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
        ie0 ie0Var = this.b0;
        if (ie0Var.Q <= 0.0f && !ie0Var.W && i2 > 0 && ie0Var.I > 0.0f) {
            ie0Var.r0();
            ie0Var.x0(true, Utilities.i(ie0Var.I - (i2 / ie0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        ie0 ie0Var = this.b0;
        if (ie0Var.Q <= 0.0f && !ie0Var.W && i4 != 0) {
            ie0Var.r0();
            ie0Var.x0(true, Utilities.i(ie0Var.I - (i4 / ie0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.b = i;
        this.b0.r0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        ie0 ie0Var = this.b0;
        if (ie0Var.Q <= 0.0f && !ie0Var.W) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.a0.b = 0;
        ie0 ie0Var = this.b0;
        if (ie0Var.I > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        ie0Var.v0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        ie0 ie0Var = this.g0;
        if (!ie0Var.N.b(motionEvent)) {
            if (!ie0Var.W) {
                if (motionEvent.getAction() == 0) {
                    be0 be0Var = ie0Var.b;
                    Rect rect = cn.Q;
                    be0Var.getHitRect(rect);
                    rect.offset(0, (int) ie0Var.r.getY());
                    if (ie0Var.Q == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.c0 = true;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.c0) || this.d0)) {
                    float f = this.f0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > cn.e) {
                            this.c0 = false;
                            this.d0 = true;
                            this.e0 = ie0Var.I;
                            motionEvent.getX();
                            this.f0 = motionEvent.getY();
                        }
                    } else {
                        ie0Var.x0(true, Utilities.i(((-(f - motionEvent.getY())) / ie0Var.d) + this.e0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.d0) {
                        if (ie0Var.I > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ie0Var.v0(z, false, false);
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

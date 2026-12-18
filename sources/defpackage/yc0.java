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
public final class yc0 extends l4b {
    public final mg9 a0;
    public final id0 b0;
    public boolean c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final id0 g0;

    public yc0(id0 id0Var, Context context) {
        super(context, null);
        this.g0 = id0Var;
        this.b0 = id0Var;
        this.a0 = new mg9((byte) 3);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        z2b z2bVar;
        z2b z2bVar2;
        b95 b95Var;
        z2b z2bVar3;
        int save = canvas.save();
        super.dispatchDraw(canvas);
        id0 id0Var = this.g0;
        if (!id0Var.W) {
            float f2 = id0Var.Q;
            Paint paint = id0Var.R;
            if (f2 > 0.0f) {
                paint.setColor(id0Var.getThemedColor(j6c.U6));
                paint.setAlpha((int) (id0Var.Q * 255.0f));
                float measuredWidth = getMeasuredWidth();
                z2bVar3 = ((e) id0Var).simpleActionBar;
                canvas.drawRect(0.0f, 0.0f, measuredWidth, z2bVar3.getMeasuredHeight(), paint);
            }
            if (!id0Var.h) {
                canvas.save();
                float x = id0Var.a.getX() + id0Var.r.getX();
                float y = id0Var.a.getY() + id0Var.r.getY();
                int i = id0Var.d - id0Var.c;
                float U1 = cm.U1(y, cm.m + ((a.getCurrentActionBarHeight() - id0Var.c) >> 1), id0Var.Q);
                canvas.translate(x, U1);
                id0Var.a.draw(canvas);
                zc0 zc0Var = id0Var.a;
                id0 id0Var2 = zc0Var.S;
                zc0Var.J = x;
                zc0Var.K = U1;
                float f3 = zc0Var.s.c;
                if (zc0Var.L != x || zc0Var.M != U1 || zc0Var.N != zc0Var.H || zc0Var.O != zc0Var.y || zc0Var.P != f3 || zc0Var.Q != zc0Var.f || zc0Var.R != zc0Var.h) {
                    zc0Var.L = x;
                    zc0Var.M = U1;
                    zc0Var.N = zc0Var.H;
                    zc0Var.O = zc0Var.y;
                    zc0Var.P = f3;
                    zc0Var.Q = zc0Var.f;
                    zc0Var.R = zc0Var.h;
                    b95Var = ((e) id0Var2).glassEngine;
                    b95Var.g();
                }
                id0Var2.C0();
                RectF rectF = cm.P;
                float f4 = i / 2.0f;
                rectF.set(x, U1 - (id0Var.I * f4), id0Var.a.getMeasuredWidth() + x, (f4 * id0Var.I) + id0Var.a.getMeasuredHeight() + U1);
                zc0 zc0Var2 = id0Var.a;
                float f5 = x + zc0Var2.H;
                float f6 = U1 + zc0Var2.I;
                ed1 ed1Var = id0Var.N;
                float f7 = zc0Var2.y;
                ed1Var.getClass();
                rectF.set((int) (f5 - f7), (int) (f6 - f7), (int) (f5 + f7), (int) (f6 + f7));
                ed1Var.i = false;
                ed1Var.c = 0;
                ed1Var.a(rectF);
                canvas.restore();
            }
            canvas.restoreToCount(save);
            if (id0Var.e.getVisibility() == 0) {
                f = id0Var.e.getAlpha();
            } else {
                f = 0.0f;
            }
            float f8 = 1.0f - f;
            if (f8 > 0.0f && !id0Var.h) {
                int i2 = (f8 > 1.0f ? 1 : (f8 == 1.0f ? 0 : -1));
                if (i2 < 0) {
                    float measuredWidth2 = getMeasuredWidth();
                    z2bVar2 = ((e) id0Var).simpleActionBar;
                    canvas.saveLayerAlpha(0.0f, 0.0f, measuredWidth2, z2bVar2.getBottom(), (int) (f8 * 255.0f));
                }
                z2bVar = ((e) id0Var).simpleActionBar;
                super.drawChild(canvas, z2bVar, getDrawingTime());
                if (i2 < 0) {
                    canvas.restore();
                }
            }
        }
        if (id0Var.f) {
            invalidate();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z2b z2bVar;
        id0 id0Var = this.g0;
        z2bVar = ((e) id0Var).simpleActionBar;
        if (view == z2bVar && !id0Var.W) {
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
        z2b z2bVar;
        J();
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2) + this.f) {
            z = true;
        } else {
            z = false;
        }
        id0 id0Var = this.g0;
        float f2 = 0.0f;
        if (z != id0Var.W) {
            id0Var.W = z;
            cm.E2(id0Var.a);
            cm.X2(id0Var.getParentActivity(), id0Var.getClassGuid());
            if (id0Var.W) {
                id0Var.w0(false, 0.0f);
                id0Var.a.setExpanded(false);
                addView(id0Var.a, 0, zdf.c(-1.0f, -1));
            } else {
                id0Var.r.addView(id0Var.a, 0, zdf.c(-2.0f, -1));
            }
            cm.Y2(id0Var.getParentActivity(), id0Var.getClassGuid());
        }
        if (id0Var.W) {
            int size = (int) (View.MeasureSpec.getSize(i) * 0.55f);
            ((ViewGroup.MarginLayoutParams) id0Var.r.getLayoutParams()).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) id0Var.r.getLayoutParams()).leftMargin = (int) (View.MeasureSpec.getSize(i) * 0.45f);
            ((ViewGroup.MarginLayoutParams) id0Var.a.getLayoutParams()).rightMargin = size;
            ((ViewGroup.MarginLayoutParams) id0Var.y.getLayoutParams()).rightMargin = cm.M(16.0f) + size;
            ((ViewGroup.MarginLayoutParams) id0Var.Y.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) id0Var.X.getLayoutParams()).topMargin = cm.M(10.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) id0Var.r.getLayoutParams()).bottomMargin = cm.M(64.0f);
            ((ViewGroup.MarginLayoutParams) id0Var.r.getLayoutParams()).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) id0Var.a.getLayoutParams()).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) id0Var.y.getLayoutParams()).rightMargin = cm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) id0Var.Y.getLayoutParams()).topMargin = cm.M(10.0f);
            ((ViewGroup.MarginLayoutParams) id0Var.X.getLayoutParams()).topMargin = cm.M(18.0f);
        }
        boolean z3 = id0Var.O;
        if (this.f >= cm.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        id0Var.O = z2;
        if (z3 != z2) {
            super.onMeasure(i, i2);
            if (id0Var.O) {
                z2bVar = ((e) id0Var).simpleActionBar;
                i3 = cm.M(8.0f) + z2bVar.getMeasuredHeight() + (-id0Var.b.getTop());
            } else {
                i3 = 0;
            }
            y6c y6cVar = id0Var.r;
            y6cVar.setTranslationY((y6cVar.getTranslationY() + ((ViewGroup.MarginLayoutParams) id0Var.r.getLayoutParams()).topMargin) - i3);
            ((ViewGroup.MarginLayoutParams) id0Var.r.getLayoutParams()).topMargin = i3;
            boolean z4 = id0Var.O;
            if (!id0Var.W) {
                float f3 = id0Var.Q;
                if (z4) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                id0Var.P = ValueAnimator.ofFloat(f3, f);
                float f4 = ((id0Var.d - id0Var.c) - cm.m) * id0Var.I;
                if (z4) {
                    id0Var.a.setExpanded(false);
                    f4 = id0Var.r.getTranslationY();
                } else {
                    f2 = id0Var.r.getTranslationY();
                }
                if (id0Var.J && !z4) {
                    id0Var.a.setExpanded(true);
                } else {
                    id0Var.J = false;
                }
                id0Var.P.addUpdateListener(new cd0(id0Var, f4, f2, z4));
                id0Var.P.addListener(new wc0(id0Var, (byte) 1));
                id0Var.P.setDuration(250L);
                id0Var.P.setInterpolator(kb.w);
                id0Var.P.start();
            }
        }
        super.onMeasure(i, i2);
        id0Var.c = id0Var.a.getMeasuredHeight();
        id0Var.d = id0Var.a.getMeasuredWidth();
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
        id0 id0Var = this.b0;
        if (id0Var.Q <= 0.0f && !id0Var.W && i2 > 0 && id0Var.I > 0.0f) {
            id0Var.r0();
            id0Var.w0(true, Utilities.i(id0Var.I - (i2 / id0Var.d), 1.0f, 0.0f));
            iArr[1] = i2;
        }
    }

    @Override
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        id0 id0Var = this.b0;
        if (id0Var.Q <= 0.0f && !id0Var.W && i4 != 0) {
            id0Var.r0();
            id0Var.w0(true, Utilities.i(id0Var.I - (i4 / id0Var.d), 1.0f, 0.0f));
        }
    }

    @Override
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a0.b = i;
        this.b0.r0();
    }

    @Override
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        id0 id0Var = this.b0;
        if (id0Var.Q <= 0.0f && !id0Var.W) {
            return true;
        }
        return false;
    }

    @Override
    public final void onStopNestedScroll(View view) {
        boolean z;
        this.a0.b = 0;
        id0 id0Var = this.b0;
        if (id0Var.I > 0.5f) {
            z = true;
        } else {
            z = false;
        }
        id0Var.u0(z, false, false);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        id0 id0Var = this.g0;
        if (!id0Var.N.b(motionEvent)) {
            if (!id0Var.W) {
                if (motionEvent.getAction() == 0) {
                    bd0 bd0Var = id0Var.b;
                    Rect rect = cm.Q;
                    bd0Var.getHitRect(rect);
                    rect.offset(0, (int) id0Var.r.getY());
                    if (id0Var.Q == 0.0f && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        this.c0 = true;
                        motionEvent.getX();
                        this.f0 = motionEvent.getY();
                    }
                } else if (motionEvent.getAction() == 2 && ((z2 = this.c0) || this.d0)) {
                    float f = this.f0;
                    if (z2) {
                        if (Math.abs(f - motionEvent.getY()) > cm.e) {
                            this.c0 = false;
                            this.d0 = true;
                            this.e0 = id0Var.I;
                            motionEvent.getX();
                            this.f0 = motionEvent.getY();
                        }
                    } else {
                        id0Var.w0(true, Utilities.i(((-(f - motionEvent.getY())) / id0Var.d) + this.e0, 1.0f, 0.0f));
                    }
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (this.d0) {
                        if (id0Var.I > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        id0Var.u0(z, false, false);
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

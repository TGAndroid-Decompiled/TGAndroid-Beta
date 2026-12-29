package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class zna extends uwa {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final sn j0;
    public final noa k0;

    public zna(noa noaVar, Context context) {
        super(context, null);
        this.k0 = noaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new yna(this, this);
        nm.B(yle.u0(yle.b5, noaVar.K0));
        this.j0 = new sn(this, 0L, 350L, i63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        noa noaVar = this.k0;
        canvas.clipRect(0.0f, getPaddingTop() + noaVar.n2, getMeasuredWidth(), getMeasuredHeight() + noaVar.n2 + nm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        in0 in0Var = this.k0.O2;
        if ((view instanceof u54) && in0Var != null) {
            canvas.save();
            in0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(in0Var.m());
            in0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ib ibVar = this.L;
        ibVar.b = this;
        ibVar.c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        boolean z;
        int i;
        int M;
        Paint paint;
        boolean z2;
        canvas.save();
        noa noaVar = this.k0;
        Drawable drawable = noaVar.L1;
        FrameLayout frameLayout = noaVar.v1;
        canvas.translate(0.0f, noaVar.n2);
        int M2 = nm.M(6.0f) + (noaVar.j2 - noaVar.u0) + this.d0;
        int M3 = ((noaVar.j2 - noaVar.u0) - nm.M(13.0f)) + this.d0;
        noaVar.R1 = M3;
        int M4 = nm.M(60.0f) + getMeasuredHeight();
        int i2 = noaVar.u0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!noaVar.Y) {
            int i4 = noaVar.A2.b;
            M2 += i4;
            if (this.c0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.j0.e(z2);
            M3 = nm.Y1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = noaVar.u0 + M3 + noaVar.n2;
        if (noaVar.q1 != f2) {
            noaVar.q1 = f2;
            noaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= noaVar.A2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                o41 o41Var = o41.x;
                if (o41Var != null) {
                    t31 t31Var = o41Var.e;
                    if (t31Var != null) {
                        t31Var.setTop(true);
                    }
                    o41Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + noaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + nm.M(36.0f)) / 2;
            float M5 = nm.M(4.0f) + M2;
            RectF rectF = this.b0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            yle.q0.setColor(yle.u0(yle.rj, noaVar.K0));
            yle.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (nm.B(yle.u0(yle.b5, noaVar.K0)) > 0.721f && 0.0f > noaVar.A2.b * 0.5f) {
            z = true;
        } else {
            z = false;
        }
        if ((systemUiVisibility & 8192) <= 0) {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                i = systemUiVisibility | 8192;
            } else {
                i = systemUiVisibility & (-8193);
            }
            setSystemUiVisibility(i);
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        noa noaVar = this.k0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - nm.M(30.0f)) {
                noaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && noaVar.j2 != 0 && motionEvent.getY() < noaVar.j2 - nm.M(30.0f)) {
            noaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zna.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int emojiPadding;
        zna znaVar = this;
        noa noaVar = znaVar.k0;
        ona onaVar = noaVar.A1;
        FrameLayout frameLayout = noaVar.W1;
        ona onaVar2 = noaVar.z1;
        ch9 ch9Var = noaVar.y1;
        if (znaVar.getLayoutParams().height > 0) {
            size = znaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        pd5 pd5Var = noaVar.B1;
        int i8 = 0;
        if (znaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        pd5Var.G = z;
        mi4 mi4Var = noaVar.D1;
        if (znaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        mi4Var.G = z2;
        if (!noaVar.Y) {
            znaVar.a0 = true;
            int i9 = noaVar.v0;
            znaVar.setPadding(i9, noaVar.A2.b, i9, 0);
            znaVar.a0 = false;
        }
        int paddingTop = size - znaVar.getPaddingTop();
        int max = Math.max(noaVar.G1.b(), noaVar.E1.b() - 1);
        int x = y69.x(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + noaVar.u0;
        if (ch9Var.getVisibility() != 8) {
            int x2 = y69.x(103.0f, Math.max(2, (int) Math.ceil((noaVar.F1.b() - 1) / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + noaVar.u0;
            if (x2 > x) {
                x = nm.Y1(ch9Var.getAlpha(), x, x2);
            }
        }
        if (x < paddingTop) {
            i3 = 0;
        } else {
            i3 = paddingTop - ((paddingTop / 5) * 3);
        }
        int i10 = 48;
        if (frameLayout != null) {
            i4 = 48;
        } else {
            i4 = 0;
        }
        int M = nm.M(i4 + 100) + noaVar.A2.d;
        if (onaVar2.getPaddingTop() != i3 || onaVar2.getPaddingBottom() != M) {
            znaVar.a0 = true;
            onaVar2.setPadding(0, i3, 0, M);
            ch9Var.setPadding(0, i3, 0, M);
            znaVar.a0 = false;
        }
        if (noaVar.d && znaVar.getLayoutParams().height <= 0 && onaVar.getPaddingTop() != i3) {
            znaVar.a0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            onaVar.setPadding(0, 0, 0, nm.M(i10 + 60) + noaVar.A2.d);
            znaVar.a0 = false;
        }
        if (x >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        znaVar.c0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - x;
        }
        znaVar.d0 = i5;
        znaVar.a0 = true;
        noaVar.z0(false);
        znaVar.a0 = false;
        znaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = noaVar.v0;
        FrameLayout frameLayout2 = noaVar.s1;
        sna snaVar = noaVar.m1;
        int i12 = size2 - (i11 << 1);
        int J = znaVar.J();
        noaVar.H2 = J;
        if (!snaVar.Q && J <= nm.M(20.0f) && !snaVar.e && !snaVar.R) {
            znaVar.a0 = true;
            snaVar.k();
            znaVar.a0 = false;
        }
        znaVar.a0 = true;
        if (noaVar.H2 <= nm.M(20.0f)) {
            if (!nm.E) {
                if (noaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = snaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (snaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!snaVar.o()) {
                snaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        znaVar.a0 = false;
        int childCount = znaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = znaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (snaVar.n(childAt)) {
                    if (!nm.E && !nm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (nm.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(200.0f), znaVar.getPaddingTop() + (i14 - noaVar.A2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(znaVar.getPaddingTop() + (i14 - noaVar.A2.b), 1073741824));
                    }
                } else {
                    znaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            znaVar = this;
        }
        noaVar.P0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.k0.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}

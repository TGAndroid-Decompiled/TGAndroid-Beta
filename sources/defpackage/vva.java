package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class vva extends j5b {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final io j0;
    public final jwa k0;

    public vva(jwa jwaVar, Context context) {
        super(context, null);
        this.k0 = jwaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new uva(this, this);
        cn.B(d7c.u0(d7c.b5, jwaVar.K0));
        this.j0 = new io(this, 0L, 350L, k93.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        jwa jwaVar = this.k0;
        canvas.clipRect(0.0f, getPaddingTop() + jwaVar.n2, getMeasuredWidth(), getMeasuredHeight() + jwaVar.n2 + cn.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ho0 ho0Var = this.k0.O2;
        if ((view instanceof n94) && ho0Var != null) {
            canvas.save();
            ho0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(ho0Var.m());
            ho0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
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
        jwa jwaVar = this.k0;
        Drawable drawable = jwaVar.L1;
        FrameLayout frameLayout = jwaVar.v1;
        canvas.translate(0.0f, jwaVar.n2);
        int M2 = cn.M(6.0f) + (jwaVar.j2 - jwaVar.u0) + this.d0;
        int M3 = ((jwaVar.j2 - jwaVar.u0) - cn.M(13.0f)) + this.d0;
        jwaVar.R1 = M3;
        int M4 = cn.M(60.0f) + getMeasuredHeight();
        int i2 = jwaVar.u0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!jwaVar.Y) {
            int i4 = jwaVar.A2.b;
            M2 += i4;
            if (this.c0 && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.j0.e(z2);
            M3 = cn.Y1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = jwaVar.u0 + M3 + jwaVar.n2;
        if (jwaVar.q1 != f2) {
            jwaVar.q1 = f2;
            jwaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= jwaVar.A2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                u51 u51Var = u51.x;
                if (u51Var != null) {
                    y41 y41Var = u51Var.e;
                    if (y41Var != null) {
                        y41Var.setTop(true);
                    }
                    u51Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + jwaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + cn.M(36.0f)) / 2;
            float M5 = cn.M(4.0f) + M2;
            RectF rectF = this.b0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            d7c.q0.setColor(d7c.u0(d7c.rj, jwaVar.K0));
            d7c.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), d7c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (cn.B(d7c.u0(d7c.b5, jwaVar.K0)) > 0.721f && 0.0f > jwaVar.A2.b * 0.5f) {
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
        jwa jwaVar = this.k0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - cn.M(30.0f)) {
                jwaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && jwaVar.j2 != 0 && motionEvent.getY() < jwaVar.j2 - cn.M(30.0f)) {
            jwaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vva.onLayout(boolean, int, int, int, int):void");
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
        vva vvaVar = this;
        jwa jwaVar = vvaVar.k0;
        kva kvaVar = jwaVar.A1;
        FrameLayout frameLayout = jwaVar.W1;
        kva kvaVar2 = jwaVar.z1;
        un9 un9Var = jwaVar.y1;
        if (vvaVar.getLayoutParams().height > 0) {
            size = vvaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        wh5 wh5Var = jwaVar.B1;
        int i8 = 0;
        if (vvaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        wh5Var.G = z;
        jm4 jm4Var = jwaVar.D1;
        if (vvaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jm4Var.G = z2;
        if (!jwaVar.Y) {
            vvaVar.a0 = true;
            int i9 = jwaVar.v0;
            vvaVar.setPadding(i9, jwaVar.A2.b, i9, 0);
            vvaVar.a0 = false;
        }
        int paddingTop = size - vvaVar.getPaddingTop();
        int max = Math.max(jwaVar.G1.b(), jwaVar.E1.b() - 1);
        int x = hd9.x(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jwaVar.u0;
        if (un9Var.getVisibility() != 8) {
            int x2 = hd9.x(103.0f, Math.max(2, (int) Math.ceil((jwaVar.F1.b() - 1) / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jwaVar.u0;
            if (x2 > x) {
                x = cn.Y1(un9Var.getAlpha(), x, x2);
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
        int M = cn.M(i4 + 100) + jwaVar.A2.d;
        if (kvaVar2.getPaddingTop() != i3 || kvaVar2.getPaddingBottom() != M) {
            vvaVar.a0 = true;
            kvaVar2.setPadding(0, i3, 0, M);
            un9Var.setPadding(0, i3, 0, M);
            vvaVar.a0 = false;
        }
        if (jwaVar.d && vvaVar.getLayoutParams().height <= 0 && kvaVar.getPaddingTop() != i3) {
            vvaVar.a0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            kvaVar.setPadding(0, 0, 0, cn.M(i10 + 60) + jwaVar.A2.d);
            vvaVar.a0 = false;
        }
        if (x >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        vvaVar.c0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - x;
        }
        vvaVar.d0 = i5;
        vvaVar.a0 = true;
        jwaVar.z0(false);
        vvaVar.a0 = false;
        vvaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = jwaVar.v0;
        FrameLayout frameLayout2 = jwaVar.s1;
        ova ovaVar = jwaVar.m1;
        int i12 = size2 - (i11 << 1);
        int J = vvaVar.J();
        jwaVar.H2 = J;
        if (!ovaVar.Q && J <= cn.M(20.0f) && !ovaVar.e && !ovaVar.R) {
            vvaVar.a0 = true;
            ovaVar.k();
            vvaVar.a0 = false;
        }
        vvaVar.a0 = true;
        if (jwaVar.H2 <= cn.M(20.0f)) {
            if (!cn.E) {
                if (jwaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = ovaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (ovaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!ovaVar.o()) {
                ovaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        vvaVar.a0 = false;
        int childCount = vvaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = vvaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (ovaVar.n(childAt)) {
                    if (!cn.E && !cn.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (cn.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(200.0f), vvaVar.getPaddingTop() + (i14 - jwaVar.A2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(vvaVar.getPaddingTop() + (i14 - jwaVar.A2.b), 1073741824));
                    }
                } else {
                    vvaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            vvaVar = this;
        }
        jwaVar.P0();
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

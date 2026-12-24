package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class vwa extends i6b {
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
    public final jxa k0;

    public vwa(jxa jxaVar, Context context) {
        super(context, null);
        this.k0 = jxaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new uwa(this, this);
        cn.B(l8c.u0(l8c.b5, jxaVar.K0));
        this.j0 = new io(this, 0L, 350L, m93.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        jxa jxaVar = this.k0;
        canvas.clipRect(0.0f, getPaddingTop() + jxaVar.n2, getMeasuredWidth(), getMeasuredHeight() + jxaVar.n2 + cn.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        io0 io0Var = this.k0.O2;
        if ((view instanceof p94) && io0Var != null) {
            canvas.save();
            io0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(io0Var.m());
            io0Var.draw(canvas);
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
        jxa jxaVar = this.k0;
        Drawable drawable = jxaVar.L1;
        FrameLayout frameLayout = jxaVar.v1;
        canvas.translate(0.0f, jxaVar.n2);
        int M2 = cn.M(6.0f) + (jxaVar.j2 - jxaVar.u0) + this.d0;
        int M3 = ((jxaVar.j2 - jxaVar.u0) - cn.M(13.0f)) + this.d0;
        jxaVar.R1 = M3;
        int M4 = cn.M(60.0f) + getMeasuredHeight();
        int i2 = jxaVar.u0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!jxaVar.Y) {
            int i4 = jxaVar.A2.b;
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
        float f2 = jxaVar.u0 + M3 + jxaVar.n2;
        if (jxaVar.q1 != f2) {
            jxaVar.q1 = f2;
            jxaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= jxaVar.A2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                w51 w51Var = w51.x;
                if (w51Var != null) {
                    a51 a51Var = w51Var.e;
                    if (a51Var != null) {
                        a51Var.setTop(true);
                    }
                    w51Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + jxaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + cn.M(36.0f)) / 2;
            float M5 = cn.M(4.0f) + M2;
            RectF rectF = this.b0;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            l8c.q0.setColor(l8c.u0(l8c.rj, jxaVar.K0));
            l8c.q0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (cn.B(l8c.u0(l8c.b5, jxaVar.K0)) > 0.721f && 0.0f > jxaVar.A2.b * 0.5f) {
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
        jxa jxaVar = this.k0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - cn.M(30.0f)) {
                jxaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && jxaVar.j2 != 0 && motionEvent.getY() < jxaVar.j2 - cn.M(30.0f)) {
            jxaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r13, int r14, int r15, int r16, int r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vwa.onLayout(boolean, int, int, int, int):void");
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
        vwa vwaVar = this;
        jxa jxaVar = vwaVar.k0;
        kwa kwaVar = jxaVar.A1;
        FrameLayout frameLayout = jxaVar.W1;
        kwa kwaVar2 = jxaVar.z1;
        uo9 uo9Var = jxaVar.y1;
        if (vwaVar.getLayoutParams().height > 0) {
            size = vwaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        ai5 ai5Var = jxaVar.B1;
        int i8 = 0;
        if (vwaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        ai5Var.G = z;
        lm4 lm4Var = jxaVar.D1;
        if (vwaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        lm4Var.G = z2;
        if (!jxaVar.Y) {
            vwaVar.a0 = true;
            int i9 = jxaVar.v0;
            vwaVar.setPadding(i9, jxaVar.A2.b, i9, 0);
            vwaVar.a0 = false;
        }
        int paddingTop = size - vwaVar.getPaddingTop();
        int max = Math.max(jxaVar.G1.b(), jxaVar.E1.b() - 1);
        int y = dg9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jxaVar.u0;
        if (uo9Var.getVisibility() != 8) {
            int y2 = dg9.y(103.0f, Math.max(2, (int) Math.ceil((jxaVar.F1.b() - 1) / 4.0f)), cn.M(48.0f) + cn.M(103.0f)) + jxaVar.u0;
            if (y2 > y) {
                y = cn.Y1(uo9Var.getAlpha(), y, y2);
            }
        }
        if (y < paddingTop) {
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
        int M = cn.M(i4 + 100) + jxaVar.A2.d;
        if (kwaVar2.getPaddingTop() != i3 || kwaVar2.getPaddingBottom() != M) {
            vwaVar.a0 = true;
            kwaVar2.setPadding(0, i3, 0, M);
            uo9Var.setPadding(0, i3, 0, M);
            vwaVar.a0 = false;
        }
        if (jxaVar.d && vwaVar.getLayoutParams().height <= 0 && kwaVar.getPaddingTop() != i3) {
            vwaVar.a0 = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            kwaVar.setPadding(0, 0, 0, cn.M(i10 + 60) + jxaVar.A2.d);
            vwaVar.a0 = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        vwaVar.c0 = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        vwaVar.d0 = i5;
        vwaVar.a0 = true;
        jxaVar.z0(false);
        vwaVar.a0 = false;
        vwaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = jxaVar.v0;
        FrameLayout frameLayout2 = jxaVar.s1;
        owa owaVar = jxaVar.m1;
        int i12 = size2 - (i11 << 1);
        int J = vwaVar.J();
        jxaVar.H2 = J;
        if (!owaVar.Q && J <= cn.M(20.0f) && !owaVar.e && !owaVar.R) {
            vwaVar.a0 = true;
            owaVar.k();
            vwaVar.a0 = false;
        }
        vwaVar.a0 = true;
        if (jxaVar.H2 <= cn.M(20.0f)) {
            if (!cn.E) {
                if (jxaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = owaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (owaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!owaVar.o()) {
                owaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        vwaVar.a0 = false;
        int childCount = vwaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = vwaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (owaVar.n(childAt)) {
                    if (!cn.E && !cn.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (cn.S1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(200.0f), vwaVar.getPaddingTop() + (i14 - jxaVar.A2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(vwaVar.getPaddingTop() + (i14 - jxaVar.A2.b), 1073741824));
                    }
                } else {
                    vwaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            vwaVar = this;
        }
        jxaVar.P0();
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

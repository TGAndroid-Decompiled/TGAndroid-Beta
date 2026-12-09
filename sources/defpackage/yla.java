package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class yla extends hva {
    public boolean T;
    public final RectF U;
    public boolean V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public final gn f0;
    public final nma g0;

    public yla(nma nmaVar, Context context) {
        super(context, null);
        this.g0 = nmaVar;
        this.T = false;
        this.U = new RectF();
        this.I = new xla(this, this);
        bm.B(nwb.w0(nwb.h5, nmaVar.H0));
        this.f0 = new gn(this, 0L, 350L, t63.h);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        nma nmaVar = this.g0;
        canvas.clipRect(0.0f, getPaddingTop() + nmaVar.k2, getMeasuredWidth(), getMeasuredHeight() + nmaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qm0 qm0Var = this.g0.L2;
        if ((view instanceof a54) && qm0Var != null) {
            canvas.save();
            qm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(qm0Var.m());
            qm0Var.draw(canvas);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.I;
        kbVar.b = this;
        kbVar.c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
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
        nma nmaVar = this.g0;
        Drawable drawable = nmaVar.I1;
        FrameLayout frameLayout = nmaVar.s1;
        canvas.translate(0.0f, nmaVar.k2);
        int M2 = bm.M(6.0f) + (nmaVar.g2 - nmaVar.r0) + this.W;
        int M3 = ((nmaVar.g2 - nmaVar.r0) - bm.M(13.0f)) + this.W;
        nmaVar.O1 = M3;
        int M4 = bm.M(60.0f) + getMeasuredHeight();
        int i2 = nmaVar.r0;
        int i3 = M4 + i2;
        boolean z3 = true;
        if (!nmaVar.V) {
            int i4 = nmaVar.x2.b;
            M2 += i4;
            if (this.V && M3 + i2 < i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = this.f0.d(z2);
            M3 = bm.X1(f, M3 + i4, -i2);
        } else {
            f = 0.0f;
        }
        drawable.setBounds(0, M3, getMeasuredWidth(), i3);
        drawable.draw(canvas);
        float f2 = nmaVar.r0 + M3 + nmaVar.k2;
        if (nmaVar.n1 != f2) {
            nmaVar.n1 = f2;
            nmaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M3 <= nmaVar.x2.b && frameLayout.getChildCount() > 0) {
                frameLayout.setTranslationY(0.0f);
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    i31 i31Var = e41Var.e;
                    if (i31Var != null) {
                        i31Var.setTop(true);
                    }
                    e41Var.b();
                }
            } else {
                frameLayout.setTranslationY(Math.max(0, ((M3 + nmaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            }
        }
        if (f < 1.0f) {
            float f3 = M2;
            float measuredWidth = (getMeasuredWidth() + bm.M(36.0f)) / 2;
            float M5 = bm.M(4.0f) + M2;
            RectF rectF = this.U;
            rectF.set((getMeasuredWidth() - M) / 2, f3, measuredWidth, M5);
            nwb.s0.setColor(nwb.w0(nwb.xj, nmaVar.H0));
            nwb.s0.setAlpha((int) ((1.0f - f) * paint.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), nwb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        if (bm.B(nwb.w0(nwb.h5, nmaVar.H0)) > 0.721f && 0.0f > nmaVar.x2.b * 0.5f) {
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
        this.a0 = this.W;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.V;
        nma nmaVar = this.g0;
        if (!z) {
            if (motionEvent.getAction() == 0 && motionEvent.getY() < this.W - bm.M(30.0f)) {
                nmaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && nmaVar.g2 != 0 && motionEvent.getY() < nmaVar.g2 - bm.M(30.0f)) {
            nmaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yla.onLayout(boolean, int, int, int, int):void");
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
        yla ylaVar = this;
        nma nmaVar = ylaVar.g0;
        nla nlaVar = nmaVar.x1;
        FrameLayout frameLayout = nmaVar.T1;
        nla nlaVar2 = nmaVar.w1;
        hf9 hf9Var = nmaVar.v1;
        if (ylaVar.getLayoutParams().height > 0) {
            size = ylaVar.getLayoutParams().height;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        gb5 gb5Var = nmaVar.y1;
        int i8 = 0;
        if (ylaVar.getLayoutParams().height <= 0) {
            z = true;
        } else {
            z = false;
        }
        gb5Var.G = z;
        dh4 dh4Var = nmaVar.A1;
        if (ylaVar.getLayoutParams().height <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        dh4Var.G = z2;
        if (!nmaVar.V) {
            ylaVar.T = true;
            int i9 = nmaVar.s0;
            ylaVar.setPadding(i9, nmaVar.x2.b, i9, 0);
            ylaVar.T = false;
        }
        int paddingTop = size - ylaVar.getPaddingTop();
        int max = Math.max(nmaVar.D1.b(), nmaVar.B1.b() - 1);
        int y = op9.y(103.0f, Math.max(2, (int) Math.ceil(max / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + nmaVar.r0;
        if (hf9Var.getVisibility() != 8) {
            int y2 = op9.y(103.0f, Math.max(2, (int) Math.ceil((nmaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + nmaVar.r0;
            if (y2 > y) {
                y = bm.X1(hf9Var.getAlpha(), y, y2);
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
        int M = bm.M(i4 + 100) + nmaVar.x2.d;
        if (nlaVar2.getPaddingTop() != i3 || nlaVar2.getPaddingBottom() != M) {
            ylaVar.T = true;
            nlaVar2.setPadding(0, i3, 0, M);
            hf9Var.setPadding(0, i3, 0, M);
            ylaVar.T = false;
        }
        if (nmaVar.d && ylaVar.getLayoutParams().height <= 0 && nlaVar.getPaddingTop() != i3) {
            ylaVar.T = true;
            if (frameLayout == null) {
                i10 = 0;
            }
            nlaVar.setPadding(0, 0, 0, bm.M(i10 + 60) + nmaVar.x2.d);
            ylaVar.T = false;
        }
        if (y >= size) {
            z3 = true;
        } else {
            z3 = false;
        }
        ylaVar.V = z3;
        if (z3) {
            i5 = 0;
        } else {
            i5 = size - y;
        }
        ylaVar.W = i5;
        ylaVar.T = true;
        nmaVar.y0(false);
        ylaVar.T = false;
        ylaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i11 = nmaVar.s0;
        FrameLayout frameLayout2 = nmaVar.p1;
        rla rlaVar = nmaVar.j1;
        int i12 = size2 - (i11 << 1);
        int J = ylaVar.J();
        nmaVar.E2 = J;
        if (!rlaVar.N && J <= bm.M(20.0f) && !rlaVar.e && !rlaVar.O) {
            ylaVar.T = true;
            rlaVar.k();
            ylaVar.T = false;
        }
        ylaVar.T = true;
        if (nmaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                if (nmaVar.d) {
                    emojiPadding = 0;
                } else {
                    emojiPadding = rlaVar.getEmojiPadding();
                }
                size3 -= emojiPadding;
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
            }
            if (rlaVar.e) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i7);
            }
            i6 = 8;
        } else {
            if (!rlaVar.o()) {
                rlaVar.k();
            }
            i6 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i13 = makeMeasureSpec;
        int i14 = size3;
        ylaVar.T = false;
        int childCount = ylaVar.getChildCount();
        while (i8 < childCount) {
            View childAt = ylaVar.getChildAt(i8);
            if (childAt != null && childAt.getVisibility() != i6) {
                if (rlaVar.n(childAt)) {
                    if (!bm.E && !bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                    } else if (bm.R1()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), ylaVar.getPaddingTop() + (i14 - nmaVar.x2.b)), 1073741824));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), View.MeasureSpec.makeMeasureSpec(ylaVar.getPaddingTop() + (i14 - nmaVar.x2.b), 1073741824));
                    }
                } else {
                    ylaVar.measureChildWithMargins(childAt, i, 0, i13, 0);
                }
            }
            i8++;
            ylaVar = this;
        }
        nmaVar.O0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.g0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }
}

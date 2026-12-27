package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class wk5 extends b6b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final pl5 h0;

    public wk5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = pl5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pl5 pl5Var = this.h0;
        xi5 xi5Var = pl5Var.n1;
        gj5 gj5Var = pl5Var.d4;
        yk5 yk5Var = pl5Var.I1;
        kj5 kj5Var = pl5Var.S3;
        if (pl5Var.j4) {
            if (view == yk5Var) {
                int childCount = yk5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = yk5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == kj5Var || view == xi5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (pl5.u5 || kj5Var.c != 1.0f || (view != pl5Var.G1 && view != pl5Var.Y1 && view != pl5Var.F1 && view != pl5Var.W2 && view != pl5Var.t3)) {
            if (pl5Var.u4 && view == kj5Var) {
                canvas.save();
                canvas.translate(gj5Var.getX() + kj5Var.getX(), gj5Var.getY() + kj5Var.getY());
                gj5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != pl5Var.r4 && view != pl5Var.W3 && view != pl5Var.L4 && (!pl5Var.c4 || !pl5Var.Y3 || (view != yk5Var && view != xi5Var && view != pl5Var.U1 && view != pl5Var.j3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.R1.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h0.R1.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = an.M(74.0f);
        pl5 pl5Var = this.h0;
        ImageReceiver imageReceiver = pl5Var.R1;
        Drawable drawable = pl5Var.X1;
        kj5 kj5Var = pl5Var.S3;
        float f2 = pl5Var.r2 - M2;
        int M3 = an.M(15.0f) + getMeasuredHeight();
        int i = pl5Var.u0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - pl5Var.u0) / ((M2 - pl5Var.u0) - an.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        pl5Var.K1();
        if (kj5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                ord.q0.setColor(pl5Var.N3);
                float M4 = pl5Var.u0 + paddingTop + an.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(pl5Var.v0, pl5Var.u0 + paddingTop, getMeasuredWidth() - pl5Var.v0, M4);
                canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, ord.q0);
            }
            ord.q0.setColor(Color.argb((int) (pl5Var.G1.getAlpha() * 255.0f), (int) (Color.red(pl5Var.N3) * 0.8f), (int) (Color.green(pl5Var.N3) * 0.8f), (int) (Color.blue(pl5Var.N3) * 0.8f)));
            canvas.drawRect(pl5Var.v0, 0.0f, getMeasuredWidth() - pl5Var.v0, (int) (pl5Var.i0 * 1.0f), ord.q0);
            gk5 gk5Var = pl5Var.s2;
            if (gk5Var != null) {
                ord.q0.setColor(gk5Var.getBackgroundColor());
                canvas.drawRect(pl5Var.v0, 0.0f, getMeasuredWidth() - pl5Var.v0, (int) (pl5Var.i0 * 1.0f), ord.q0);
            }
        }
        if (kj5Var.c != 0.0f) {
            ord.q0.setColor(gr2.p(ord.v0(null, ord.Pg, false), (int) (kj5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ord.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - an.M(30.0f), (getMeasuredHeight() / 2.0f) - an.M(30.0f), an.M(60.0f), an.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pl5 pl5Var = this.h0;
        oj5 oj5Var = pl5Var.r4;
        if (pl5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = pl5Var.W3.getX();
            float y2 = pl5Var.W3.getY();
            float x3 = pl5Var.W3.getX() + pl5Var.W3.getMeasuredWidth();
            float y3 = pl5Var.W3.getY() + pl5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(oj5Var.getX(), oj5Var.getY(), oj5Var.getX() + oj5Var.getMeasuredWidth(), oj5Var.getY() + oj5Var.getMeasuredWidth() + pl5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                pl5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && pl5Var.r2 != 0.0f && motionEvent.getY() < pl5Var.r2 - an.M(37.0f) && pl5Var.G1.getAlpha() == 0.0f && !pl5Var.X3 && pl5Var.s2 == null && !pl5Var.S3.b) {
            pl5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        pl5 pl5Var = this.h0;
        if (pl5Var.L4 != null && i == 4) {
            pl5Var.P0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        pl5 pl5Var = this.h0;
        View view = pl5Var.z4;
        View view2 = pl5Var.y4;
        xi5 xi5Var = pl5Var.n1;
        kj5 kj5Var = pl5Var.S3;
        yk5 yk5Var = pl5Var.I1;
        if (pl5.u5 && this.e0 != pl5Var.x4 && this.f0) {
            f = yk5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = pl5Var.x4;
        kj5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        kj5Var.s = false;
        pl5Var.B1();
        this.f0 = true;
        if (z2 && yk5Var.getLeft() != f) {
            float left = f - yk5Var.getLeft();
            yk5Var.setTranslationX(left);
            xi5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = yk5Var.animate().translationX(0.0f).setDuration(350L);
            d93 d93Var = d93.f;
            duration.setInterpolator(d93Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(d93Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(d93Var).start();
            xi5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(d93Var).start();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        int M;
        float f;
        float f2;
        int M2;
        int i3;
        int i4;
        int i5;
        int d;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        pl5 pl5Var = this.h0;
        wj5 wj5Var = pl5Var.y1;
        dj5 dj5Var = pl5Var.F1;
        LinearLayout linearLayout = pl5Var.t3;
        ik5 ik5Var = pl5Var.G1;
        wn5 wn5Var = pl5Var.f4;
        vl5 vl5Var = pl5Var.g4;
        em4 em4Var = pl5Var.Q1;
        ate ateVar = pl5Var.u1;
        i5b i5bVar = pl5Var.M1;
        View view = pl5Var.Y1;
        View view2 = pl5Var.z4;
        View view3 = pl5Var.y4;
        ArrayList arrayList = pl5Var.Q3;
        i5b i5bVar2 = pl5Var.O1;
        uj5 uj5Var = pl5Var.z1;
        ArrayList arrayList2 = pl5Var.R3;
        oo9 oo9Var = pl5Var.e4;
        kj5 kj5Var = pl5Var.S3;
        yk5 yk5Var = pl5Var.I1;
        gj5 gj5Var = pl5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        if (View.MeasureSpec.getSize(i) > size && !an.S1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = pl5Var.a2;
        if (launchActivity != null && an.J1(launchActivity)) {
            z = pl5.t5;
        }
        View.MeasureSpec.getSize(i);
        kj5Var.getClass();
        if (an.S1() && View.MeasureSpec.getSize(i) > size && !pl5Var.e1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (pl5.t5 != z) {
            pl5.t5 = z;
            if (ateVar.getMeasuredWidth() == 0) {
                int i14 = ateVar.getLayoutParams().width;
            }
            pl5Var.Y = false;
            if (pl5.t5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            em4Var.x1(i12);
            yk5Var.e0();
            gj5Var.e0();
            this.d0 = true;
            TextView textView = pl5Var.K1;
            if (textView != null) {
                if (!pl5.t5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (pl5.u5 != z2) {
            pl5.u5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            oo9Var.setVisibility(i11);
            yk5Var.e0();
            gj5Var.e0();
            z3 = true;
            this.d0 = true;
        } else {
            z3 = true;
        }
        if (this.d0) {
            pl5Var.z0(z3);
            pl5Var.H1.f();
            vl5Var.G(oo9Var, false);
            if (pl5.u5) {
                wn5Var.I(oo9Var, false);
            }
            if (pl5.u5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            oo9Var.setVisibility(i7);
            if (pl5.u5 && !kj5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            wn5Var.H(oo9Var, z4, true);
            boolean z7 = pl5.u5;
            if (z7 && !kj5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            pl5Var.E4 = z5;
            if (!z7 && kj5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            vl5Var.F(gj5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            gj5Var.setVisibility(i8);
            if (!pl5.u5 && kj5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            yk5Var.setVisibility(i9);
            if (pl5.t5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            em4Var.x1(i10);
            pl5Var.H1(false, false);
            yk5Var.e0();
            gj5Var.e0();
            an.a4(yk5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            kj5Var.setIsTablet(pl5.u5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((pm5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (pl5Var.e1()) {
            M = an.M(72.0f);
        } else {
            M = an.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kj5Var.getLayoutParams();
        if (pl5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pl5Var.b2[i17].getLayoutParams();
            if (pl5.u5) {
                layoutParams2.rightMargin = an.M(328.0f);
            } else {
                layoutParams2.rightMargin = an.M(8.0f);
            }
        }
        if (oo9Var != null) {
            ((FrameLayout.LayoutParams) oo9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (uj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) uj5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (pl5Var.e1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = an.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) yk5Var.getLayoutParams();
        if (pl5.u5) {
            if (pl5Var.x4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = an.M(320.0f);
            int M4 = an.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = an.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (pl5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = an.M(14.0f);
                layoutParams3.rightMargin = an.M(90.0f);
                layoutParams3.leftMargin = an.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = an.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = an.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = an.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (pl5.t5 && !pl5.u5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (pl5.u5) {
                if (pl5Var.x4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = an.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (pl5.u5) {
                if (pl5Var.x4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = an.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (pl5.t5) {
            gj5Var.setPadding(0, an.M(9.0f), 0, an.M(9.0f));
        } else {
            gj5Var.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) pl5Var.n1.getLayoutParams();
        if (pl5.u5) {
            layoutParams6.width = an.M(320.0f);
            layoutParams6.height = an.M(120.0f);
            if (pl5Var.x4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (pl5.t5) {
            layoutParams6.width = an.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = an.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (pl5.t5 && !pl5.u5) {
            ((FrameLayout.LayoutParams) ik5Var.getLayoutParams()).rightMargin = an.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = an.M(f2);
            ((FrameLayout.LayoutParams) dj5Var.getLayoutParams()).rightMargin = an.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = an.M(f2);
        } else {
            ((FrameLayout.LayoutParams) ik5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) dj5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) gj5Var.getLayoutParams();
        if (pl5.t5) {
            if (!((xh6) gj5Var.getLayoutManager()).o) {
                ((xh6) gj5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = an.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = an.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((xh6) gj5Var.getLayoutManager()).o) {
                ((xh6) gj5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = an.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = an.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        wj5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) wj5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (uj5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) uj5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(an.M(259.0f), (i16 / 5) * 3);
        if (pl5.u5) {
            d = 0;
            i5 = 0;
        } else {
            i5 = 0;
            d = qz6.d(8.0f, i16 - max, 0);
        }
        if (yk5Var.getPaddingTop() != d || yk5Var.getPaddingBottom() != M2) {
            yk5Var.setPadding(i5, d, i5, M2);
        }
        if (i5bVar2 != null) {
            int M6 = ((an.M(60.0f) + (i16 - d)) / 2) + d;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) i5bVar.getLayoutParams();
            layoutParams9.topMargin = M6 - an.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) i5bVar2.getLayoutParams();
            layoutParams10.topMargin = an.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) pl5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (an.M(20.0f) + layoutParams10.topMargin <= size - an.M(231.0f)) {
                    i5bVar.setVisibility(0);
                    i5bVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            i5bVar.setVisibility(4);
            i5bVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - an.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((pm5) arrayList.get(i19)).g(kj5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            pl5Var.P0(false);
        }
        pl5Var.i4.f = getMeasuredWidth();
        pl5Var.K0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.h0.L && super.onTouchEvent(motionEvent)) {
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

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.h0.K1();
    }
}

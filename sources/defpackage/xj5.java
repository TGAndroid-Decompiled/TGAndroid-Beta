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
public final class xj5 extends l4b {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final rk5 h0;

    public xj5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = rk5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rk5 rk5Var = this.h0;
        zh5 zh5Var = rk5Var.n1;
        ii5 ii5Var = rk5Var.d4;
        zj5 zj5Var = rk5Var.I1;
        mi5 mi5Var = rk5Var.S3;
        if (rk5Var.j4) {
            if (view == zj5Var) {
                int childCount = zj5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = zj5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == mi5Var || view == zh5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (rk5.u5 || mi5Var.c != 1.0f || (view != rk5Var.G1 && view != rk5Var.Y1 && view != rk5Var.F1 && view != rk5Var.W2 && view != rk5Var.t3)) {
            if (rk5Var.u4 && view == mi5Var) {
                canvas.save();
                canvas.translate(ii5Var.getX() + mi5Var.getX(), ii5Var.getY() + mi5Var.getY());
                ii5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != rk5Var.r4 && view != rk5Var.W3 && view != rk5Var.L4 && (!rk5Var.c4 || !rk5Var.Y3 || (view != zj5Var && view != zh5Var && view != rk5Var.U1 && view != rk5Var.j3))) {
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
        int M2 = cm.M(74.0f);
        rk5 rk5Var = this.h0;
        ImageReceiver imageReceiver = rk5Var.R1;
        Drawable drawable = rk5Var.X1;
        mi5 mi5Var = rk5Var.S3;
        float f2 = rk5Var.r2 - M2;
        int M3 = cm.M(15.0f) + getMeasuredHeight();
        int i = rk5Var.u0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - rk5Var.u0) / ((M2 - rk5Var.u0) - cm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        rk5Var.J1();
        if (mi5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                j6c.q0.setColor(rk5Var.N3);
                float M4 = rk5Var.u0 + paddingTop + cm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(rk5Var.v0, rk5Var.u0 + paddingTop, getMeasuredWidth() - rk5Var.v0, M4);
                canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
            }
            j6c.q0.setColor(Color.argb((int) (rk5Var.G1.getAlpha() * 255.0f), (int) (Color.red(rk5Var.N3) * 0.8f), (int) (Color.green(rk5Var.N3) * 0.8f), (int) (Color.blue(rk5Var.N3) * 0.8f)));
            canvas.drawRect(rk5Var.v0, 0.0f, getMeasuredWidth() - rk5Var.v0, (int) (rk5Var.i0 * 1.0f), j6c.q0);
            ij5 ij5Var = rk5Var.s2;
            if (ij5Var != null) {
                j6c.q0.setColor(ij5Var.getBackgroundColor());
                canvas.drawRect(rk5Var.v0, 0.0f, getMeasuredWidth() - rk5Var.v0, (int) (rk5Var.i0 * 1.0f), j6c.q0);
            }
        }
        if (mi5Var.c != 0.0f) {
            j6c.q0.setColor(lq2.o(j6c.v0(null, j6c.Pg, false), (int) (mi5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), j6c.q0);
        }
        imageReceiver.h0((getMeasuredWidth() / 2.0f) - cm.M(30.0f), (getMeasuredHeight() / 2.0f) - cm.M(30.0f), cm.M(60.0f), cm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        rk5 rk5Var = this.h0;
        qi5 qi5Var = rk5Var.r4;
        if (rk5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = rk5Var.W3.getX();
            float y2 = rk5Var.W3.getY();
            float x3 = rk5Var.W3.getX() + rk5Var.W3.getMeasuredWidth();
            float y3 = rk5Var.W3.getY() + rk5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(qi5Var.getX(), qi5Var.getY(), qi5Var.getX() + qi5Var.getMeasuredWidth(), qi5Var.getY() + qi5Var.getMeasuredWidth() + rk5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                rk5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && rk5Var.r2 != 0.0f && motionEvent.getY() < rk5Var.r2 - cm.M(37.0f) && rk5Var.G1.getAlpha() == 0.0f && !rk5Var.X3 && rk5Var.s2 == null && !rk5Var.S3.b) {
            rk5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        rk5 rk5Var = this.h0;
        if (rk5Var.L4 != null && i == 4) {
            rk5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        rk5 rk5Var = this.h0;
        View view = rk5Var.z4;
        View view2 = rk5Var.y4;
        zh5 zh5Var = rk5Var.n1;
        mi5 mi5Var = rk5Var.S3;
        zj5 zj5Var = rk5Var.I1;
        if (rk5.u5 && this.e0 != rk5Var.x4 && this.f0) {
            f = zj5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = rk5Var.x4;
        mi5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        mi5Var.s = false;
        rk5Var.A1();
        this.f0 = true;
        if (z2 && zj5Var.getLeft() != f) {
            float left = f - zj5Var.getLeft();
            zj5Var.setTranslationX(left);
            zh5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = zj5Var.animate().translationX(0.0f).setDuration(350L);
            i83 i83Var = i83.f;
            duration.setInterpolator(i83Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(i83Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(i83Var).start();
            zh5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(i83Var).start();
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
        int c;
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
        rk5 rk5Var = this.h0;
        yi5 yi5Var = rk5Var.y1;
        fi5 fi5Var = rk5Var.F1;
        LinearLayout linearLayout = rk5Var.t3;
        kj5 kj5Var = rk5Var.G1;
        ym5 ym5Var = rk5Var.f4;
        xk5 xk5Var = rk5Var.g4;
        hl4 hl4Var = rk5Var.Q1;
        h7d h7dVar = rk5Var.u1;
        t3b t3bVar = rk5Var.M1;
        View view = rk5Var.Y1;
        View view2 = rk5Var.z4;
        View view3 = rk5Var.y4;
        ArrayList arrayList = rk5Var.Q3;
        t3b t3bVar2 = rk5Var.O1;
        wi5 wi5Var = rk5Var.z1;
        ArrayList arrayList2 = rk5Var.R3;
        bn9 bn9Var = rk5Var.e4;
        mi5 mi5Var = rk5Var.S3;
        zj5 zj5Var = rk5Var.I1;
        ii5 ii5Var = rk5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        if (View.MeasureSpec.getSize(i) > size && !cm.R1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = rk5Var.a2;
        if (launchActivity != null && cm.I1(launchActivity)) {
            z = rk5.t5;
        }
        View.MeasureSpec.getSize(i);
        mi5Var.getClass();
        if (cm.R1() && View.MeasureSpec.getSize(i) > size && !rk5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (rk5.t5 != z) {
            rk5.t5 = z;
            if (h7dVar.getMeasuredWidth() == 0) {
                int i14 = h7dVar.getLayoutParams().width;
            }
            rk5Var.Y = false;
            if (rk5.t5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            hl4Var.x1(i12);
            zj5Var.e0();
            ii5Var.e0();
            this.d0 = true;
            TextView textView = rk5Var.K1;
            if (textView != null) {
                if (!rk5.t5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (rk5.u5 != z2) {
            rk5.u5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            bn9Var.setVisibility(i11);
            zj5Var.e0();
            ii5Var.e0();
            z3 = true;
            this.d0 = true;
        } else {
            z3 = true;
        }
        if (this.d0) {
            rk5Var.x0(z3);
            rk5Var.H1.f();
            xk5Var.G(bn9Var, false);
            if (rk5.u5) {
                ym5Var.I(bn9Var, false);
            }
            if (rk5.u5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            bn9Var.setVisibility(i7);
            if (rk5.u5 && !mi5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            ym5Var.H(bn9Var, z4, true);
            boolean z7 = rk5.u5;
            if (z7 && !mi5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            rk5Var.E4 = z5;
            if (!z7 && mi5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            xk5Var.F(ii5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ii5Var.setVisibility(i8);
            if (!rk5.u5 && mi5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            zj5Var.setVisibility(i9);
            if (rk5.t5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            hl4Var.x1(i10);
            rk5Var.G1(false, false);
            zj5Var.e0();
            ii5Var.e0();
            cm.Y3(zj5Var);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            mi5Var.setIsTablet(rk5.u5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((rl5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (rk5Var.d1()) {
            M = cm.M(72.0f);
        } else {
            M = cm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mi5Var.getLayoutParams();
        if (rk5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) rk5Var.b2[i17].getLayoutParams();
            if (rk5.u5) {
                layoutParams2.rightMargin = cm.M(328.0f);
            } else {
                layoutParams2.rightMargin = cm.M(8.0f);
            }
        }
        if (bn9Var != null) {
            ((FrameLayout.LayoutParams) bn9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (wi5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) wi5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (rk5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = cm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) zj5Var.getLayoutParams();
        if (rk5.u5) {
            if (rk5Var.x4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = cm.M(320.0f);
            int M4 = cm.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = cm.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (rk5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = cm.M(14.0f);
                layoutParams3.rightMargin = cm.M(90.0f);
                layoutParams3.leftMargin = cm.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = cm.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = cm.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = cm.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (rk5.t5 && !rk5.u5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (rk5.u5) {
                if (rk5Var.x4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = cm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (rk5.u5) {
                if (rk5Var.x4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = cm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (rk5.t5) {
            ii5Var.setPadding(0, cm.M(9.0f), 0, cm.M(9.0f));
        } else {
            ii5Var.setPadding(cm.M(9.0f), 0, cm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) rk5Var.n1.getLayoutParams();
        if (rk5.u5) {
            layoutParams6.width = cm.M(320.0f);
            layoutParams6.height = cm.M(120.0f);
            if (rk5Var.x4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (rk5.t5) {
            layoutParams6.width = cm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = cm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (rk5.t5 && !rk5.u5) {
            ((FrameLayout.LayoutParams) kj5Var.getLayoutParams()).rightMargin = cm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = cm.M(f2);
            ((FrameLayout.LayoutParams) fi5Var.getLayoutParams()).rightMargin = cm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = cm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) kj5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) fi5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ii5Var.getLayoutParams();
        if (rk5.t5) {
            if (!((ug6) ii5Var.getLayoutManager()).o) {
                ((ug6) ii5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = cm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = cm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((ug6) ii5Var.getLayoutManager()).o) {
                ((ug6) ii5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = cm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = cm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        yi5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) yi5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (wi5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) wi5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(cm.M(259.0f), (i16 / 5) * 3);
        if (rk5.u5) {
            c = 0;
            i5 = 0;
        } else {
            i5 = 0;
            c = ny6.c(8.0f, i16 - max, 0);
        }
        if (zj5Var.getPaddingTop() != c || zj5Var.getPaddingBottom() != M2) {
            zj5Var.setPadding(i5, c, i5, M2);
        }
        if (t3bVar2 != null) {
            int M6 = ((cm.M(60.0f) + (i16 - c)) / 2) + c;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) t3bVar.getLayoutParams();
            layoutParams9.topMargin = M6 - cm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) t3bVar2.getLayoutParams();
            layoutParams10.topMargin = cm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) rk5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (cm.M(20.0f) + layoutParams10.topMargin <= size - cm.M(231.0f)) {
                    t3bVar.setVisibility(0);
                    t3bVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            t3bVar.setVisibility(4);
            t3bVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - cm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((rl5) arrayList.get(i19)).g(mi5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            rk5Var.O0(false);
        }
        rk5Var.i4.f = getMeasuredWidth();
        rk5Var.J0();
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
        this.h0.J1();
    }
}

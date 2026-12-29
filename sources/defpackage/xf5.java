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
public final class xf5 extends uwa {
    public boolean a0;
    public final RectF b0;
    public int c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public final HashMap g0;
    public final og5 h0;

    public xf5(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.h0 = og5Var;
        this.a0 = false;
        this.b0 = new RectF();
        this.g0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        og5 og5Var = this.h0;
        te5 te5Var = og5Var.n1;
        ov ovVar = og5Var.d4;
        qx qxVar = og5Var.I1;
        ye5 ye5Var = og5Var.S3;
        if (og5Var.j4) {
            if (view == qxVar) {
                int childCount = qxVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = qxVar.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ye5Var || view == te5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (og5.u5 || ye5Var.c != 1.0f || (view != og5Var.G1 && view != og5Var.Y1 && view != og5Var.F1 && view != og5Var.W2 && view != og5Var.t3)) {
            if (og5Var.u4 && view == ye5Var) {
                canvas.save();
                canvas.translate(ovVar.getX() + ye5Var.getX(), ovVar.getY() + ye5Var.getY());
                ovVar.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != og5Var.r4 && view != og5Var.W3 && view != og5Var.L4 && (!og5Var.c4 || !og5Var.Y3 || (view != qxVar && view != te5Var && view != og5Var.U1 && view != og5Var.j3))) {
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
        int M2 = nm.M(74.0f);
        og5 og5Var = this.h0;
        ImageReceiver imageReceiver = og5Var.R1;
        Drawable drawable = og5Var.X1;
        ye5 ye5Var = og5Var.S3;
        float f2 = og5Var.r2 - M2;
        int M3 = nm.M(15.0f) + getMeasuredHeight();
        int i = og5Var.u0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - og5Var.u0) / ((M2 - og5Var.u0) - nm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        og5Var.K1();
        if (ye5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                yle.q0.setColor(og5Var.N3);
                float M4 = og5Var.u0 + paddingTop + nm.M(24.0f);
                RectF rectF = this.b0;
                rectF.set(og5Var.v0, og5Var.u0 + paddingTop, getMeasuredWidth() - og5Var.v0, M4);
                canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, yle.q0);
            }
            yle.q0.setColor(Color.argb((int) (og5Var.G1.getAlpha() * 255.0f), (int) (Color.red(og5Var.N3) * 0.8f), (int) (Color.green(og5Var.N3) * 0.8f), (int) (Color.blue(og5Var.N3) * 0.8f)));
            canvas.drawRect(og5Var.v0, 0.0f, getMeasuredWidth() - og5Var.v0, (int) (og5Var.i0 * 1.0f), yle.q0);
            lf5 lf5Var = og5Var.s2;
            if (lf5Var != null) {
                yle.q0.setColor(lf5Var.getBackgroundColor());
                canvas.drawRect(og5Var.v0, 0.0f, getMeasuredWidth() - og5Var.v0, (int) (og5Var.i0 * 1.0f), yle.q0);
            }
        }
        if (ye5Var.c != 0.0f) {
            yle.q0.setColor(so2.p(yle.v0(null, yle.Pg, false), (int) (ye5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), yle.q0);
        }
        imageReceiver.g0((getMeasuredWidth() / 2.0f) - nm.M(30.0f), (getMeasuredHeight() / 2.0f) - nm.M(30.0f), nm.M(60.0f), nm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        og5 og5Var = this.h0;
        cf5 cf5Var = og5Var.r4;
        if (og5Var.L4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = og5Var.W3.getX();
            float y2 = og5Var.W3.getY();
            float x3 = og5Var.W3.getX() + og5Var.W3.getMeasuredWidth();
            float y3 = og5Var.W3.getY() + og5Var.W3.getMeasuredHeight();
            RectF rectF = this.b0;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(cf5Var.getX(), cf5Var.getY(), cf5Var.getX() + cf5Var.getMeasuredWidth(), cf5Var.getY() + cf5Var.getMeasuredWidth() + og5Var.L4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                og5Var.P0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && og5Var.r2 != 0.0f && motionEvent.getY() < og5Var.r2 - nm.M(37.0f) && og5Var.G1.getAlpha() == 0.0f && !og5Var.X3 && og5Var.s2 == null && !og5Var.S3.b) {
            og5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        og5 og5Var = this.h0;
        if (og5Var.L4 != null && i == 4) {
            og5Var.P0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        og5 og5Var = this.h0;
        View view = og5Var.z4;
        View view2 = og5Var.y4;
        te5 te5Var = og5Var.n1;
        ye5 ye5Var = og5Var.S3;
        qx qxVar = og5Var.I1;
        if (og5.u5 && this.e0 != og5Var.x4 && this.f0) {
            f = qxVar.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.e0 = og5Var.x4;
        ye5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ye5Var.s = false;
        og5Var.B1();
        this.f0 = true;
        if (z2 && qxVar.getLeft() != f) {
            float left = f - qxVar.getLeft();
            qxVar.setTranslationX(left);
            te5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = qxVar.animate().translationX(0.0f).setDuration(350L);
            i63 i63Var = i63.f;
            duration.setInterpolator(i63Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(i63Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(i63Var).start();
            te5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(i63Var).start();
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
        int e;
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
        og5 og5Var = this.h0;
        ff5 ff5Var = og5Var.y1;
        h82 h82Var = og5Var.F1;
        LinearLayout linearLayout = og5Var.t3;
        a01 a01Var = og5Var.G1;
        ni5 ni5Var = og5Var.f4;
        tg5 tg5Var = og5Var.g4;
        mi4 mi4Var = og5Var.Q1;
        hnf hnfVar = og5Var.u1;
        bwa bwaVar = og5Var.M1;
        View view = og5Var.Y1;
        View view2 = og5Var.z4;
        View view3 = og5Var.y4;
        ArrayList arrayList = og5Var.Q3;
        bwa bwaVar2 = og5Var.O1;
        ef5 ef5Var = og5Var.z1;
        ArrayList arrayList2 = og5Var.R3;
        ch9 ch9Var = og5Var.e4;
        ye5 ye5Var = og5Var.S3;
        qx qxVar = og5Var.I1;
        ov ovVar = og5Var.d4;
        int size = View.MeasureSpec.getSize(i2);
        this.a0 = true;
        if (View.MeasureSpec.getSize(i) > size && !nm.S1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = og5Var.a2;
        if (launchActivity != null && nm.J1(launchActivity)) {
            z = og5.t5;
        }
        View.MeasureSpec.getSize(i);
        ye5Var.getClass();
        if (nm.S1() && View.MeasureSpec.getSize(i) > size && !og5Var.e1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (og5.t5 != z) {
            og5.t5 = z;
            if (hnfVar.getMeasuredWidth() == 0) {
                int i14 = hnfVar.getLayoutParams().width;
            }
            og5Var.Y = false;
            if (og5.t5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            mi4Var.x1(i12);
            qxVar.e0();
            ovVar.e0();
            this.d0 = true;
            TextView textView = og5Var.K1;
            if (textView != null) {
                if (!og5.t5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (og5.u5 != z2) {
            og5.u5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            ch9Var.setVisibility(i11);
            qxVar.e0();
            ovVar.e0();
            z3 = true;
            this.d0 = true;
        } else {
            z3 = true;
        }
        if (this.d0) {
            og5Var.z0(z3);
            og5Var.H1.f();
            tg5Var.G(ch9Var, false);
            if (og5.u5) {
                ni5Var.I(ch9Var, false);
            }
            if (og5.u5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ch9Var.setVisibility(i7);
            if (og5.u5 && !ye5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            ni5Var.H(ch9Var, z4, true);
            boolean z7 = og5.u5;
            if (z7 && !ye5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            og5Var.E4 = z5;
            if (!z7 && ye5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            tg5Var.F(ovVar, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ovVar.setVisibility(i8);
            if (!og5.u5 && ye5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            qxVar.setVisibility(i9);
            if (og5.t5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            mi4Var.x1(i10);
            og5Var.H1(false, false);
            qxVar.e0();
            ovVar.e0();
            nm.a4(qxVar);
            this.d0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ye5Var.setIsTablet(og5.u5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((nh5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (og5Var.e1()) {
            M = nm.M(72.0f);
        } else {
            M = nm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ye5Var.getLayoutParams();
        if (og5.u5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) og5Var.b2[i17].getLayoutParams();
            if (og5.u5) {
                layoutParams2.rightMargin = nm.M(328.0f);
            } else {
                layoutParams2.rightMargin = nm.M(8.0f);
            }
        }
        if (ch9Var != null) {
            ((FrameLayout.LayoutParams) ch9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (ef5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ef5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (og5Var.e1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = nm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) qxVar.getLayoutParams();
        if (og5.u5) {
            if (og5Var.x4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = nm.M(320.0f);
            int M4 = nm.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = nm.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (og5.t5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = nm.M(14.0f);
                layoutParams3.rightMargin = nm.M(90.0f);
                layoutParams3.leftMargin = nm.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = nm.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = nm.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = nm.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (og5.t5 && !og5.u5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (og5.u5) {
                if (og5Var.x4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = nm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (og5.u5) {
                if (og5Var.x4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = nm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (og5.t5) {
            ovVar.setPadding(0, nm.M(9.0f), 0, nm.M(9.0f));
        } else {
            ovVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) og5Var.n1.getLayoutParams();
        if (og5.u5) {
            layoutParams6.width = nm.M(320.0f);
            layoutParams6.height = nm.M(120.0f);
            if (og5Var.x4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (og5.t5) {
            layoutParams6.width = nm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = nm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (og5.t5 && !og5.u5) {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = nm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = nm.M(f2);
            ((FrameLayout.LayoutParams) h82Var.getLayoutParams()).rightMargin = nm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = nm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) a01Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) h82Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) ovVar.getLayoutParams();
        if (og5.t5) {
            if (!((xb6) ovVar.getLayoutManager()).o) {
                ((xb6) ovVar.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = nm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = nm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((xb6) ovVar.getLayoutManager()).o) {
                ((xb6) ovVar.getLayoutManager()).i1(0);
            }
            layoutParams7.height = nm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = nm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ff5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ff5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (ef5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) ef5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(nm.M(259.0f), (i16 / 5) * 3);
        if (og5.u5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = zt6.e(8.0f, i16 - max, 0);
        }
        if (qxVar.getPaddingTop() != e || qxVar.getPaddingBottom() != M2) {
            qxVar.setPadding(i5, e, i5, M2);
        }
        if (bwaVar2 != null) {
            int M6 = ((nm.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) bwaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - nm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) bwaVar2.getLayoutParams();
            layoutParams10.topMargin = nm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) og5Var.N1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (nm.M(20.0f) + layoutParams10.topMargin <= size - nm.M(231.0f)) {
                    bwaVar.setVisibility(0);
                    bwaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            bwaVar.setVisibility(4);
            bwaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - nm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((nh5) arrayList.get(i19)).g(ye5Var.b, true);
        }
        this.a0 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.c0) {
            this.c0 = measuredHeight;
            og5Var.P0(false);
        }
        og5Var.i4.f = getMeasuredWidth();
        og5Var.K0();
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

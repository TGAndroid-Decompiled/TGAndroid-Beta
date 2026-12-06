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
public final class zc5 extends kua {
    public boolean T;
    public final RectF U;
    public int V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public final HashMap c0;
    public final td5 d0;

    public zc5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.d0 = td5Var;
        this.T = false;
        this.U = new RectF();
        this.c0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        td5 td5Var = this.d0;
        bb5 bb5Var = td5Var.k1;
        kb5 kb5Var = td5Var.a4;
        bd5 bd5Var = td5Var.F1;
        ob5 ob5Var = td5Var.P3;
        if (td5Var.g4) {
            if (view == bd5Var) {
                int childCount = bd5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bd5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == ob5Var || view == bb5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (td5.r5 || ob5Var.c != 1.0f || (view != td5Var.D1 && view != td5Var.V1 && view != td5Var.C1 && view != td5Var.T2 && view != td5Var.q3)) {
            if (td5Var.r4 && view == ob5Var) {
                canvas.save();
                canvas.translate(kb5Var.getX() + ob5Var.getX(), kb5Var.getY() + ob5Var.getY());
                kb5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != td5Var.o4 && view != td5Var.T3 && view != td5Var.I4 && (!td5Var.Z3 || !td5Var.V3 || (view != bd5Var && view != bb5Var && view != td5Var.R1 && view != td5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d0.O1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d0.O1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = ul.M(74.0f);
        td5 td5Var = this.d0;
        ImageReceiver imageReceiver = td5Var.O1;
        Drawable drawable = td5Var.U1;
        ob5 ob5Var = td5Var.P3;
        float f2 = td5Var.o2 - M2;
        int M3 = ul.M(15.0f) + getMeasuredHeight();
        int i = td5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - td5Var.r0) / ((M2 - td5Var.r0) - ul.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        td5Var.J1();
        if (ob5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                svb.s0.setColor(td5Var.K3);
                float M4 = td5Var.r0 + paddingTop + ul.M(24.0f);
                RectF rectF = this.U;
                rectF.set(td5Var.s0, td5Var.r0 + paddingTop, getMeasuredWidth() - td5Var.s0, M4);
                canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
            }
            svb.s0.setColor(Color.argb((int) (td5Var.D1.getAlpha() * 255.0f), (int) (Color.red(td5Var.K3) * 0.8f), (int) (Color.green(td5Var.K3) * 0.8f), (int) (Color.blue(td5Var.K3) * 0.8f)));
            canvas.drawRect(td5Var.s0, 0.0f, getMeasuredWidth() - td5Var.s0, (int) (td5Var.f0 * 1.0f), svb.s0);
            kc5 kc5Var = td5Var.p2;
            if (kc5Var != null) {
                svb.s0.setColor(kc5Var.getBackgroundColor());
                canvas.drawRect(td5Var.s0, 0.0f, getMeasuredWidth() - td5Var.s0, (int) (td5Var.f0 * 1.0f), svb.s0);
            }
        }
        if (ob5Var.c != 0.0f) {
            svb.s0.setColor(qo2.o(svb.x0(null, svb.Vg, false), (int) (ob5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), svb.s0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - ul.M(30.0f), (getMeasuredHeight() / 2.0f) - ul.M(30.0f), ul.M(60.0f), ul.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        td5 td5Var = this.d0;
        sb5 sb5Var = td5Var.o4;
        if (td5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = td5Var.T3.getX();
            float y2 = td5Var.T3.getY();
            float x3 = td5Var.T3.getX() + td5Var.T3.getMeasuredWidth();
            float y3 = td5Var.T3.getY() + td5Var.T3.getMeasuredHeight();
            RectF rectF = this.U;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(sb5Var.getX(), sb5Var.getY(), sb5Var.getX() + sb5Var.getMeasuredWidth(), sb5Var.getY() + sb5Var.getMeasuredWidth() + td5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                td5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && td5Var.o2 != 0.0f && motionEvent.getY() < td5Var.o2 - ul.M(37.0f) && td5Var.D1.getAlpha() == 0.0f && !td5Var.U3 && td5Var.p2 == null && !td5Var.P3.b) {
            td5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        td5 td5Var = this.d0;
        if (td5Var.I4 != null && i == 4) {
            td5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        td5 td5Var = this.d0;
        View view = td5Var.w4;
        View view2 = td5Var.v4;
        bb5 bb5Var = td5Var.k1;
        ob5 ob5Var = td5Var.P3;
        bd5 bd5Var = td5Var.F1;
        if (td5.r5 && this.a0 != td5Var.u4 && this.b0) {
            f = bd5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.a0 = td5Var.u4;
        ob5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        ob5Var.s = false;
        td5Var.A1();
        this.b0 = true;
        if (z2 && bd5Var.getLeft() != f) {
            float left = f - bd5Var.getLeft();
            bd5Var.setTranslationX(left);
            bb5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = bd5Var.animate().translationX(0.0f).setDuration(350L);
            n63 n63Var = n63.f;
            duration.setInterpolator(n63Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(n63Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(n63Var).start();
            bb5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(n63Var).start();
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
        td5 td5Var = this.d0;
        ac5 ac5Var = td5Var.v1;
        hb5 hb5Var = td5Var.C1;
        LinearLayout linearLayout = td5Var.q3;
        mc5 mc5Var = td5Var.D1;
        bg5 bg5Var = td5Var.c4;
        zd5 zd5Var = td5Var.d4;
        zg4 zg4Var = td5Var.N1;
        juc jucVar = td5Var.r1;
        tta ttaVar = td5Var.J1;
        View view = td5Var.V1;
        View view2 = td5Var.w4;
        View view3 = td5Var.v4;
        ArrayList arrayList = td5Var.N3;
        tta ttaVar2 = td5Var.L1;
        yb5 yb5Var = td5Var.w1;
        ArrayList arrayList2 = td5Var.O3;
        ce9 ce9Var = td5Var.b4;
        ob5 ob5Var = td5Var.P3;
        bd5 bd5Var = td5Var.F1;
        kb5 kb5Var = td5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.T = true;
        if (View.MeasureSpec.getSize(i) > size && !ul.Q1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = td5Var.X1;
        if (launchActivity != null && ul.H1(launchActivity)) {
            z = td5.q5;
        }
        View.MeasureSpec.getSize(i);
        ob5Var.getClass();
        if (ul.Q1() && View.MeasureSpec.getSize(i) > size && !td5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (td5.q5 != z) {
            td5.q5 = z;
            if (jucVar.getMeasuredWidth() == 0) {
                int i14 = jucVar.getLayoutParams().width;
            }
            td5Var.V = false;
            if (td5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            zg4Var.x1(i12);
            bd5Var.c0();
            kb5Var.c0();
            this.W = true;
            TextView textView = td5Var.H1;
            if (textView != null) {
                if (!td5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (td5.r5 != z2) {
            td5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            ce9Var.setVisibility(i11);
            bd5Var.c0();
            kb5Var.c0();
            z3 = true;
            this.W = true;
        } else {
            z3 = true;
        }
        if (this.W) {
            td5Var.y0(z3);
            td5Var.E1.f();
            zd5Var.G(ce9Var, false);
            if (td5.r5) {
                bg5Var.I(ce9Var, false);
            }
            if (td5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ce9Var.setVisibility(i7);
            if (td5.r5 && !ob5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            bg5Var.H(ce9Var, z4, true);
            boolean z7 = td5.r5;
            if (z7 && !ob5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            td5Var.B4 = z5;
            if (!z7 && ob5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            zd5Var.F(kb5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            kb5Var.setVisibility(i8);
            if (!td5.r5 && ob5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            bd5Var.setVisibility(i9);
            if (td5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            zg4Var.x1(i10);
            td5Var.G1(false, false);
            bd5Var.c0();
            kb5Var.c0();
            ul.X3(bd5Var);
            this.W = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ob5Var.setIsTablet(td5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((te5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (td5Var.d1()) {
            M = ul.M(72.0f);
        } else {
            M = ul.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ob5Var.getLayoutParams();
        if (td5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) td5Var.Y1[i17].getLayoutParams();
            if (td5.r5) {
                layoutParams2.rightMargin = ul.M(328.0f);
            } else {
                layoutParams2.rightMargin = ul.M(8.0f);
            }
        }
        if (ce9Var != null) {
            ((FrameLayout.LayoutParams) ce9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (yb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yb5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (td5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = ul.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bd5Var.getLayoutParams();
        if (td5.r5) {
            if (td5Var.u4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = ul.M(320.0f);
            int M4 = ul.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = ul.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (td5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = ul.M(14.0f);
                layoutParams3.rightMargin = ul.M(90.0f);
                layoutParams3.leftMargin = ul.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = ul.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = ul.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = ul.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (td5.q5 && !td5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (td5.r5) {
                if (td5Var.u4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = ul.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (td5.r5) {
                if (td5Var.u4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = ul.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (td5.q5) {
            kb5Var.setPadding(0, ul.M(9.0f), 0, ul.M(9.0f));
        } else {
            kb5Var.setPadding(ul.M(9.0f), 0, ul.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) td5Var.k1.getLayoutParams();
        if (td5.r5) {
            layoutParams6.width = ul.M(320.0f);
            layoutParams6.height = ul.M(120.0f);
            if (td5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (td5.q5) {
            layoutParams6.width = ul.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = ul.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (td5.q5 && !td5.r5) {
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = ul.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = ul.M(f2);
            ((FrameLayout.LayoutParams) hb5Var.getLayoutParams()).rightMargin = ul.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = ul.M(f2);
        } else {
            ((FrameLayout.LayoutParams) mc5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) hb5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) kb5Var.getLayoutParams();
        if (td5.q5) {
            if (!((l96) kb5Var.getLayoutManager()).o) {
                ((l96) kb5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = ul.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = ul.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((l96) kb5Var.getLayoutManager()).o) {
                ((l96) kb5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = ul.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = ul.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ac5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ac5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (yb5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yb5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(ul.M(259.0f), (i16 / 5) * 3);
        if (td5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = ez6.e(8.0f, i16 - max, 0);
        }
        if (bd5Var.getPaddingTop() != e || bd5Var.getPaddingBottom() != M2) {
            bd5Var.setPadding(i5, e, i5, M2);
        }
        if (ttaVar2 != null) {
            int M6 = ((ul.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) ttaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - ul.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) ttaVar2.getLayoutParams();
            layoutParams10.topMargin = ul.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) td5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (ul.M(20.0f) + layoutParams10.topMargin <= size - ul.M(231.0f)) {
                    ttaVar.setVisibility(0);
                    ttaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            ttaVar.setVisibility(4);
            ttaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - ul.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((te5) arrayList.get(i19)).g(ob5Var.b, true);
        }
        this.T = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.V) {
            this.V = measuredHeight;
            td5Var.O0(false);
        }
        td5Var.f4.f = getMeasuredWidth();
        td5Var.J0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d0.I && super.onTouchEvent(motionEvent)) {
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

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d0.J1();
    }
}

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
public final class ze5 extends jwa {
    public boolean U;
    public final RectF V;
    public int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final HashMap d0;
    public final sf5 e0;

    public ze5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.e0 = sf5Var;
        this.U = false;
        this.V = new RectF();
        this.d0 = new HashMap();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze5.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sf5 sf5Var = this.e0;
        bd5 bd5Var = sf5Var.k1;
        kd5 kd5Var = sf5Var.a4;
        bf5 bf5Var = sf5Var.F1;
        od5 od5Var = sf5Var.P3;
        if (sf5Var.g4) {
            if (view == bf5Var) {
                int childCount = bf5Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bf5Var.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        childAt.draw(canvas);
                        canvas.restore();
                    }
                }
            }
            if (view == od5Var || view == bd5Var) {
                return super.drawChild(canvas, view, j);
            }
        } else if (sf5.r5 || od5Var.c != 1.0f || (view != sf5Var.D1 && view != sf5Var.V1 && view != sf5Var.C1 && view != sf5Var.T2 && view != sf5Var.q3)) {
            if (sf5Var.r4 && view == od5Var) {
                canvas.save();
                canvas.translate(kd5Var.getX() + od5Var.getX(), kd5Var.getY() + od5Var.getY());
                kd5Var.draw(canvas);
                canvas.restore();
                return true;
            } else if (view != sf5Var.o4 && view != sf5Var.T3 && view != sf5Var.I4 && (!sf5Var.Z3 || !sf5Var.V3 || (view != bf5Var && view != bd5Var && view != sf5Var.R1 && view != sf5Var.g3))) {
                return super.drawChild(canvas, view, j);
            }
        }
        return true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e0.O1.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e0.O1.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int M;
        int M2 = bm.M(74.0f);
        sf5 sf5Var = this.e0;
        ImageReceiver imageReceiver = sf5Var.O1;
        Drawable drawable = sf5Var.U1;
        od5 od5Var = sf5Var.P3;
        float f2 = sf5Var.o2 - M2;
        int M3 = bm.M(15.0f) + getMeasuredHeight();
        int i = sf5Var.r0;
        int i2 = M3 + i;
        if (i + f2 < a.getCurrentActionBarHeight()) {
            float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - f2) - sf5Var.r0) / ((M2 - sf5Var.r0) - bm.M(14.0f)));
            int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M) * min);
            f2 -= currentActionBarHeight;
            i2 += currentActionBarHeight;
            f = 1.0f - min;
        } else {
            f = 1.0f;
        }
        float paddingTop = f2 + getPaddingTop();
        sf5Var.J1();
        if (od5Var.c != 1.0f) {
            drawable.setBounds(0, (int) paddingTop, getMeasuredWidth(), i2);
            drawable.draw(canvas);
            if (f != 1.0f) {
                vxb.q0.setColor(sf5Var.K3);
                float M4 = sf5Var.r0 + paddingTop + bm.M(24.0f);
                RectF rectF = this.V;
                rectF.set(sf5Var.s0, sf5Var.r0 + paddingTop, getMeasuredWidth() - sf5Var.s0, M4);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, vxb.q0);
            }
            vxb.q0.setColor(Color.argb((int) (sf5Var.D1.getAlpha() * 255.0f), (int) (Color.red(sf5Var.K3) * 0.8f), (int) (Color.green(sf5Var.K3) * 0.8f), (int) (Color.blue(sf5Var.K3) * 0.8f)));
            canvas.drawRect(sf5Var.s0, 0.0f, getMeasuredWidth() - sf5Var.s0, (int) (sf5Var.f0 * 1.0f), vxb.q0);
            ke5 ke5Var = sf5Var.p2;
            if (ke5Var != null) {
                vxb.q0.setColor(ke5Var.getBackgroundColor());
                canvas.drawRect(sf5Var.s0, 0.0f, getMeasuredWidth() - sf5Var.s0, (int) (sf5Var.f0 * 1.0f), vxb.q0);
            }
        }
        if (od5Var.c != 0.0f) {
            vxb.q0.setColor(hp2.o(vxb.v0(null, vxb.Pg, false), (int) (od5Var.c * 255.0f)));
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), vxb.q0);
        }
        imageReceiver.i0((getMeasuredWidth() / 2.0f) - bm.M(30.0f), (getMeasuredHeight() / 2.0f) - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        sf5 sf5Var = this.e0;
        sd5 sd5Var = sf5Var.o4;
        if (sf5Var.I4 != null && motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = sf5Var.T3.getX();
            float y2 = sf5Var.T3.getY();
            float x3 = sf5Var.T3.getX() + sf5Var.T3.getMeasuredWidth();
            float y3 = sf5Var.T3.getY() + sf5Var.T3.getMeasuredHeight();
            RectF rectF = this.V;
            rectF.set(x2, y2, x3, y3);
            boolean z = !rectF.contains(x, y);
            rectF.set(sd5Var.getX(), sd5Var.getY(), sd5Var.getX() + sd5Var.getMeasuredWidth(), sd5Var.getY() + sd5Var.getMeasuredWidth() + sf5Var.I4.getMeasuredHeight());
            if (rectF.contains(x, y)) {
                z = false;
            }
            if (z) {
                sf5Var.O0(true);
                return true;
            }
        }
        if (motionEvent.getAction() == 0 && sf5Var.o2 != 0.0f && motionEvent.getY() < sf5Var.o2 - bm.M(37.0f) && sf5Var.D1.getAlpha() == 0.0f && !sf5Var.U3 && sf5Var.p2 == null && !sf5Var.P3.b) {
            sf5Var.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        sf5 sf5Var = this.e0;
        if (sf5Var.I4 != null && i == 4) {
            sf5Var.O0(true);
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        float f;
        sf5 sf5Var = this.e0;
        View view = sf5Var.w4;
        View view2 = sf5Var.v4;
        bd5 bd5Var = sf5Var.k1;
        od5 od5Var = sf5Var.P3;
        bf5 bf5Var = sf5Var.F1;
        if (sf5.r5 && this.b0 != sf5Var.u4 && this.c0) {
            f = bf5Var.getX();
            z2 = true;
        } else {
            z2 = false;
            f = 0.0f;
        }
        this.b0 = sf5Var.u4;
        od5Var.s = true;
        super.onLayout(z, i, i2, i3, i4);
        od5Var.s = false;
        sf5Var.A1();
        this.c0 = true;
        if (z2 && bf5Var.getLeft() != f) {
            float left = f - bf5Var.getLeft();
            bf5Var.setTranslationX(left);
            bd5Var.setTranslationX(left);
            view2.setTranslationX(left);
            view.setTranslationX(left);
            ViewPropertyAnimator duration = bf5Var.animate().translationX(0.0f).setDuration(350L);
            f73 f73Var = f73.f;
            duration.setInterpolator(f73Var).start();
            view2.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            view.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
            bd5Var.animate().translationX(0.0f).setDuration(350L).setInterpolator(f73Var).start();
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
        sf5 sf5Var = this.e0;
        ae5 ae5Var = sf5Var.v1;
        hd5 hd5Var = sf5Var.C1;
        LinearLayout linearLayout = sf5Var.q3;
        me5 me5Var = sf5Var.D1;
        ai5 ai5Var = sf5Var.c4;
        yf5 yf5Var = sf5Var.d4;
        ph4 ph4Var = sf5Var.N1;
        lwc lwcVar = sf5Var.r1;
        sva svaVar = sf5Var.J1;
        View view = sf5Var.V1;
        View view2 = sf5Var.w4;
        View view3 = sf5Var.v4;
        ArrayList arrayList = sf5Var.N3;
        sva svaVar2 = sf5Var.L1;
        yd5 yd5Var = sf5Var.w1;
        ArrayList arrayList2 = sf5Var.O3;
        ag9 ag9Var = sf5Var.b4;
        od5 od5Var = sf5Var.P3;
        bf5 bf5Var = sf5Var.F1;
        kd5 kd5Var = sf5Var.a4;
        int size = View.MeasureSpec.getSize(i2);
        this.U = true;
        if (View.MeasureSpec.getSize(i) > size && !bm.R1()) {
            z = true;
        } else {
            z = false;
        }
        LaunchActivity launchActivity = sf5Var.X1;
        if (launchActivity != null && bm.I1(launchActivity)) {
            z = sf5.q5;
        }
        View.MeasureSpec.getSize(i);
        od5Var.getClass();
        if (bm.R1() && View.MeasureSpec.getSize(i) > size && !sf5Var.d1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (sf5.q5 != z) {
            sf5.q5 = z;
            if (lwcVar.getMeasuredWidth() == 0) {
                int i14 = lwcVar.getLayoutParams().width;
            }
            sf5Var.V = false;
            if (sf5.q5) {
                i12 = 6;
            } else {
                i12 = 2;
            }
            ph4Var.x1(i12);
            bf5Var.d0();
            kd5Var.d0();
            this.a0 = true;
            TextView textView = sf5Var.H1;
            if (textView != null) {
                if (!sf5.q5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                textView.setVisibility(i13);
            }
        }
        if (sf5.r5 != z2) {
            sf5.r5 = z2;
            if (z2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            ag9Var.setVisibility(i11);
            bf5Var.d0();
            kd5Var.d0();
            z3 = true;
            this.a0 = true;
        } else {
            z3 = true;
        }
        if (this.a0) {
            sf5Var.y0(z3);
            sf5Var.E1.f();
            yf5Var.G(ag9Var, false);
            if (sf5.r5) {
                ai5Var.I(ag9Var, false);
            }
            if (sf5.r5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ag9Var.setVisibility(i7);
            if (sf5.r5 && !od5Var.b) {
                z4 = true;
            } else {
                z4 = false;
            }
            ai5Var.H(ag9Var, z4, true);
            boolean z7 = sf5.r5;
            if (z7 && !od5Var.b) {
                z5 = false;
            } else {
                z5 = true;
            }
            sf5Var.B4 = z5;
            if (!z7 && od5Var.b) {
                z6 = true;
            } else {
                z6 = false;
            }
            yf5Var.F(kd5Var, z6);
            if (z6) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            kd5Var.setVisibility(i8);
            if (!sf5.r5 && od5Var.b) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            bf5Var.setVisibility(i9);
            if (sf5.q5) {
                i10 = 6;
            } else {
                i10 = 2;
            }
            ph4Var.x1(i10);
            sf5Var.G1(false, false);
            bf5Var.d0();
            kd5Var.d0();
            bm.Y3(bf5Var);
            this.a0 = false;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            od5Var.setIsTablet(sf5.r5);
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                ((tg5) arrayList2.get(i15)).j(true);
            }
        }
        int paddingTop = size - getPaddingTop();
        if (sf5Var.d1()) {
            M = bm.M(72.0f);
        } else {
            M = bm.M(245.0f);
        }
        int i16 = paddingTop - M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od5Var.getLayoutParams();
        if (sf5.r5) {
            layoutParams.topMargin = a.getCurrentActionBarHeight();
        } else {
            layoutParams.topMargin = 0;
        }
        for (int i17 = 0; i17 < 2; i17++) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) sf5Var.Y1[i17].getLayoutParams();
            if (sf5.r5) {
                layoutParams2.rightMargin = bm.M(328.0f);
            } else {
                layoutParams2.rightMargin = bm.M(8.0f);
            }
        }
        if (ag9Var != null) {
            ((FrameLayout.LayoutParams) ag9Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        }
        if (yd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yd5Var.getEmojiView().getLayoutParams()).gravity = 80;
        }
        if (sf5Var.d1()) {
            f = 40.0f;
        } else {
            f = 90.0f;
        }
        int M3 = bm.M(f);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) bf5Var.getLayoutParams();
        if (sf5.r5) {
            if (sf5Var.u4) {
                i6 = 5;
            } else {
                i6 = 1;
            }
            layoutParams3.gravity = i6;
            layoutParams3.width = bm.M(320.0f);
            int M4 = bm.M(4.0f);
            layoutParams3.leftMargin = M4;
            layoutParams3.rightMargin = M4;
            layoutParams3.bottomMargin = M3;
            layoutParams3.topMargin = a.getCurrentActionBarHeight();
            M2 = bm.M(60.0f);
            f2 = 90.0f;
        } else {
            f2 = 90.0f;
            if (sf5.q5) {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                layoutParams3.topMargin = a.getCurrentActionBarHeight();
                layoutParams3.bottomMargin = bm.M(14.0f);
                layoutParams3.rightMargin = bm.M(90.0f);
                layoutParams3.leftMargin = bm.M(14.0f);
                M2 = 0;
            } else {
                layoutParams3.gravity = 51;
                layoutParams3.width = -1;
                M2 = bm.M(60.0f);
                layoutParams3.bottomMargin = M3;
                layoutParams3.topMargin = bm.M(14.0f) + a.getCurrentActionBarHeight();
                int M5 = bm.M(14.0f);
                layoutParams3.leftMargin = M5;
                layoutParams3.rightMargin = M5;
            }
        }
        int i18 = 81;
        if (sf5.q5 && !sf5.r5) {
            view3.setVisibility(8);
            view2.setVisibility(8);
        } else {
            view3.setVisibility(0);
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view3.getLayoutParams();
            layoutParams4.bottomMargin = M3;
            if (sf5.r5) {
                if (sf5Var.u4) {
                    i4 = 85;
                } else {
                    i4 = 81;
                }
                layoutParams4.gravity = i4;
                layoutParams4.width = bm.M(328.0f);
            } else {
                layoutParams4.width = -1;
            }
            view2.setVisibility(0);
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) view2.getLayoutParams();
            layoutParams5.height = M3;
            if (sf5.r5) {
                if (sf5Var.u4) {
                    i3 = 85;
                } else {
                    i3 = 81;
                }
                layoutParams5.gravity = i3;
                layoutParams5.width = bm.M(328.0f);
            } else {
                layoutParams5.width = -1;
            }
        }
        if (sf5.q5) {
            kd5Var.setPadding(0, bm.M(9.0f), 0, bm.M(9.0f));
        } else {
            kd5Var.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
        }
        FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) sf5Var.k1.getLayoutParams();
        if (sf5.r5) {
            layoutParams6.width = bm.M(320.0f);
            layoutParams6.height = bm.M(120.0f);
            if (sf5Var.u4) {
                i18 = 85;
            }
            layoutParams6.gravity = i18;
            layoutParams6.rightMargin = 0;
        } else if (sf5.q5) {
            layoutParams6.width = bm.M(f2);
            layoutParams6.height = -1;
            layoutParams6.gravity = 53;
        } else {
            layoutParams6.width = -1;
            layoutParams6.height = bm.M(120.0f);
            layoutParams6.gravity = 81;
            layoutParams6.rightMargin = 0;
        }
        if (sf5.q5 && !sf5.r5) {
            ((FrameLayout.LayoutParams) me5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) hd5Var.getLayoutParams()).rightMargin = bm.M(f2);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = bm.M(f2);
        } else {
            ((FrameLayout.LayoutParams) me5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) hd5Var.getLayoutParams()).rightMargin = 0;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) kd5Var.getLayoutParams();
        if (sf5.q5) {
            if (!((lb6) kd5Var.getLayoutManager()).o) {
                ((lb6) kd5Var.getLayoutManager()).i1(1);
            }
            layoutParams7.height = -1;
            layoutParams7.width = bm.M(80.0f);
            layoutParams7.gravity = 53;
            layoutParams7.rightMargin = bm.M(100.0f);
            layoutParams7.bottomMargin = 0;
        } else {
            if (((lb6) kd5Var.getLayoutManager()).o) {
                ((lb6) kd5Var.getLayoutManager()).i1(0);
            }
            layoutParams7.height = bm.M(80.0f);
            layoutParams7.width = -1;
            layoutParams7.gravity = 80;
            layoutParams7.rightMargin = 0;
            layoutParams7.bottomMargin = bm.M(100.0f);
        }
        ((FrameLayout.LayoutParams) view.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        ae5Var.invalidate();
        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ae5Var.getLayoutParams();
        layoutParams8.height = size;
        layoutParams8.topMargin = -getPaddingTop();
        if (yd5Var.getEmojiView() != null) {
            ((FrameLayout.LayoutParams) yd5Var.getEmojiView().getLayoutParams()).bottomMargin = -getPaddingBottom();
        }
        int max = Math.max(bm.M(259.0f), (i16 / 5) * 3);
        if (sf5.r5) {
            e = 0;
            i5 = 0;
        } else {
            i5 = 0;
            e = a37.e(8.0f, i16 - max, 0);
        }
        if (bf5Var.getPaddingTop() != e || bf5Var.getPaddingBottom() != M2) {
            bf5Var.setPadding(i5, e, i5, M2);
        }
        if (svaVar2 != null) {
            int M6 = ((bm.M(60.0f) + (i16 - e)) / 2) + e;
            FrameLayout.LayoutParams layoutParams9 = (FrameLayout.LayoutParams) svaVar.getLayoutParams();
            layoutParams9.topMargin = M6 - bm.M(30.0f);
            FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) svaVar2.getLayoutParams();
            layoutParams10.topMargin = bm.M(80.0f) + M6;
            FrameLayout.LayoutParams layoutParams11 = (FrameLayout.LayoutParams) sf5Var.K1.getLayoutParams();
            if (layoutParams9.topMargin >= a.getCurrentActionBarHeight()) {
                if (bm.M(20.0f) + layoutParams10.topMargin <= size - bm.M(231.0f)) {
                    svaVar.setVisibility(0);
                    svaVar2.setVisibility(0);
                    layoutParams11.topMargin = M6;
                }
            }
            svaVar.setVisibility(4);
            svaVar2.setVisibility(4);
            layoutParams11.topMargin = M6 - bm.M(20.0f);
        }
        for (int i19 = 0; i19 < arrayList.size(); i19++) {
            ((tg5) arrayList.get(i19)).g(od5Var.b, true);
        }
        this.U = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        if (measuredHeight != this.W) {
            this.W = measuredHeight;
            sf5Var.O0(false);
        }
        sf5Var.f4.f = getMeasuredWidth();
        sf5Var.J0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.e0.J1();
    }
}

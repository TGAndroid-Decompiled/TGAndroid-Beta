package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zj3 extends rqa {
    public final Paint m0;
    public int n0;
    public int o0;
    public int p0;
    public VelocityTracker q0;
    public final Rect r0;
    public boolean s0;
    public final mj2 t0;
    public final gk3 u0;

    public zj3(gk3 gk3Var, Context context) {
        super(context, null);
        this.u0 = gk3Var;
        this.m0 = new Paint(1);
        this.r0 = new Rect();
        this.t0 = new mj2(new yj3(this, (byte) 0));
    }

    @Override
    public final void H(android.graphics.Canvas r9, float r10, android.graphics.Rect r11, android.graphics.Paint r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.H(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean):void");
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        mj3 mj3Var;
        ra9 n;
        gk3 gk3Var = this.u0;
        if (gk3Var.s3 && (mj3Var = gk3Var.D0) != null && mj3Var.getVisibility() == 0) {
            mj3 mj3Var2 = gk3Var.D0;
            View[] viewArr = mj3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (n = umc.n(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < n.getChildCount(); i2++) {
                        View childAt = n.getChildAt(i2);
                        if (childAt.getY() < hl.M(100.0f) + hl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + n.getY() + viewArr[i].getY() + mj3Var2.getY());
                            childAt.draw(canvas);
                            canvas.restoreToCount(save);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void L() {
        n05 n05Var;
        super.L();
        n05Var = ((e) this.u0).glassEngine;
        n05Var.g();
    }

    @Override
    public final boolean N() {
        return true;
    }

    public final boolean X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.X():boolean");
    }

    public final int Y() {
        a aVar;
        float f;
        gk3 gk3Var = this.u0;
        aVar = ((e) gk3Var).actionBar;
        float height = aVar.getHeight();
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var != null && xi3Var.c()) {
            f = gk3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (gk3Var.L) {
            height = se4.A(1.0f, gk3Var.w3, (1.0f - f) * (1.0f - gk3Var.z1) * hl.M(81.0f), height);
        }
        return (int) se4.A(1.0f, f, (1.0f - gk3Var.z1) * (1.0f - gk3Var.w3) * hl.M(48.0f), height + gk3Var.U);
    }

    public final int Z() {
        float f;
        gk3 gk3Var = this.u0;
        float f2 = gk3Var.O;
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var != null && xi3Var.c()) {
            f = gk3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) se4.A(1.0f, gk3Var.z1, se4.z(1.0f, f, 1.0f - gk3Var.w3, f2), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        gk3 gk3Var = this.u0;
        tj3 tj3Var = gk3Var.A0;
        SparseIntArray sparseIntArray = tj3Var.l0;
        int i2 = tj3Var.L;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = sparseIntArray.get(i2 + i, -1);
        if (i3 < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        gk3Var.p3 = false;
        gk3Var.o3 = true;
        this.o0 = (int) (motionEvent.getX() + gk3Var.l3);
        aVar = ((e) gk3Var).actionBar;
        aVar.setEnabled(false);
        gk3Var.A0.setEnabled(false);
        fk3 fk3Var = gk3Var.f0[1];
        fk3Var.h = i3;
        fk3Var.setVisibility(0);
        gk3Var.k3 = z;
        gk3Var.i5(false);
        gk3Var.m5(true);
        fk3[] fk3VarArr = gk3Var.f0;
        if (z) {
            fk3VarArr[1].setTranslationX(fk3VarArr[0].getMeasuredWidth());
            return true;
        }
        fk3VarArr[1].setTranslationX(-fk3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.t0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        gk3 gk3Var = this.u0;
        if (view == gk3Var.L0) {
            return true;
        }
        if (rqa.l0) {
            return super.drawChild(canvas, view, j);
        }
        fk3[] fk3VarArr = gk3Var.f0;
        int i = 0;
        if (view != fk3VarArr[0] && ((fk3VarArr.length <= 1 || view != fk3VarArr[1]) && view != gk3Var.L1 && view != gk3Var.A0)) {
            aVar = ((e) gk3Var).actionBar;
            if (view == aVar && gk3Var.d4 != 1.0f) {
                canvas.save();
                if (gk3Var.e4) {
                    canvas.translate((1.0f - gk3Var.d4) * hl.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = uv6.B(1.0f, gk3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - gk3Var.d4) * (-hl.M(4.0f)), 0.0f);
                    aVar2 = ((e) gk3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = hl.m;
                    }
                    canvas.scale(B, B, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + i);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (view != gk3Var.L1 && view != gk3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = gk3Var.d4;
        if (f != 1.0f) {
            if (gk3Var.e4) {
                canvas.translate((1.0f - gk3Var.d4) * hl.M(40.0f) * (-1), 0.0f);
            } else {
                float B2 = uv6.B(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - gk3Var.d4) * (-hl.M(4.0f)), 0.0f);
                canvas.scale(B2, B2, 0.0f, (-getY()) + gk3Var.O + Y());
            }
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ul ulVar = this.u0.F3;
        if (ulVar != null) {
            ulVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul ulVar = this.u0.F3;
        if (ulVar != null) {
            ulVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        tj3 tj3Var;
        int actionMasked = motionEvent.getActionMasked();
        gk3 gk3Var = this.u0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) gk3Var).actionBar;
            if (aVar.y()) {
                gk3Var.a1 = true;
            }
        }
        if (X() || (((tj3Var = gk3Var.A0) != null && tj3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        a aVar;
        a aVar2;
        int i3;
        a aVar3;
        int i4;
        a aVar4;
        a aVar5;
        int i5;
        gk3 gk3Var = this.u0;
        byte b = gk3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        r7 r7Var = gk3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) gk3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = hl.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) gk3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) gk3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof p93) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = hl.M(10.0f);
                        int M2 = hl.M(2.0f) + size3;
                        aVar4 = ((e) gk3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof fk3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = hl.M(2.0f) + size2;
                        if (gk3Var.H3.c()) {
                            if (gk3Var.x) {
                                M3 = hl.M(50.0f) + M3;
                            }
                            if (gk3Var.L) {
                                M3 = hl.M(81.0f) + M3;
                            }
                            M3 = hl.M(48.0f) + M3;
                        }
                        int i7 = M3 + gk3Var.Q;
                        if (gk3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (gk3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(hl.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        mj3 mj3Var = gk3Var.D0;
                        if (childAt == mj3Var) {
                            mj3Var.setTranslationY(gk3Var.J0);
                            gk3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hl.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            gk3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = hl.Q;
                            aVar3 = ((e) gk3Var).actionBar;
                            rect.set(0, (hl.M(b) + aVar3.getMeasuredHeight()) - hl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ni3 ni3Var = gk3Var.D1;
                            if (ni3Var != null && ni3Var.V0(childAt)) {
                                if (hl.E) {
                                    if (hl.P1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(320.0f), getPaddingTop() + (size2 - hl.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - hl.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == gk3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (gk3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                gk3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(hl.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.s0) {
            post(new xj3(this, (byte) 1));
            this.s0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        gk3 gk3Var = this.u0;
        if (gk3Var.p3 && !gk3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}

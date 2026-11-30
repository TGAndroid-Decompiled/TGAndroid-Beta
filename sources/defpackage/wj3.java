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
public final class wj3 extends jpa {
    public final Paint g0;
    public int h0;
    public int i0;
    public int j0;
    public VelocityTracker k0;
    public final Rect l0;
    public boolean m0;
    public final lj2 n0;
    public final dk3 o0;

    public wj3(dk3 dk3Var, Context context) {
        super(context, null);
        this.o0 = dk3Var;
        this.g0 = new Paint(1);
        this.l0 = new Rect();
        this.n0 = new lj2(new jj3(this, (byte) 1));
    }

    @Override
    public final void H(android.graphics.Canvas r9, float r10, android.graphics.Rect r11, android.graphics.Paint r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj3.H(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint, boolean):void");
    }

    @Override
    public final void J(Canvas canvas, ArrayList arrayList) {
        kj3 kj3Var;
        l99 n;
        dk3 dk3Var = this.o0;
        if (dk3Var.s3 && (kj3Var = dk3Var.D0) != null && kj3Var.getVisibility() == 0) {
            kj3 kj3Var2 = dk3Var.D0;
            View[] viewArr = kj3Var2.e;
            for (int i = 0; i < viewArr.length; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0 && (n = mlc.n(viewArr[i])) != null) {
                    for (int i2 = 0; i2 < n.getChildCount(); i2++) {
                        View childAt = n.getChildAt(i2);
                        if (childAt.getY() < gl.M(100.0f) + gl.M(203.0f)) {
                            int save = canvas.save();
                            canvas.translate(viewArr[i].getX(), childAt.getY() + n.getY() + viewArr[i].getY() + kj3Var2.getY());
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
        sz4 sz4Var;
        kha.f();
        sz4Var = ((e) this.o0).glassEngine;
        sz4Var.g();
    }

    @Override
    public final boolean N() {
        return true;
    }

    public final boolean X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj3.X():boolean");
    }

    public final int Y() {
        a aVar;
        float f;
        dk3 dk3Var = this.o0;
        aVar = ((e) dk3Var).actionBar;
        float height = aVar.getHeight();
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var != null && ui3Var.c()) {
            f = dk3Var.H3.e;
        } else {
            f = 0.0f;
        }
        if (dk3Var.L) {
            height = me4.A(1.0f, dk3Var.w3, (1.0f - f) * (1.0f - dk3Var.z1) * gl.M(81.0f), height);
        }
        return (int) me4.A(1.0f, f, (1.0f - dk3Var.z1) * (1.0f - dk3Var.w3) * gl.M(48.0f), height + dk3Var.U);
    }

    public final int Z() {
        float f;
        dk3 dk3Var = this.o0;
        float f2 = dk3Var.O;
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var != null && ui3Var.c()) {
            f = dk3Var.H3.e;
        } else {
            f = 0.0f;
        }
        return (int) me4.A(1.0f, dk3Var.z1, me4.z(1.0f, f, 1.0f - dk3Var.w3, f2), -getY());
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        dk3 dk3Var = this.o0;
        rj3 rj3Var = dk3Var.A0;
        SparseIntArray sparseIntArray = rj3Var.l0;
        int i2 = rj3Var.L;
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
        dk3Var.p3 = false;
        dk3Var.o3 = true;
        this.i0 = (int) (motionEvent.getX() + dk3Var.l3);
        aVar = ((e) dk3Var).actionBar;
        aVar.setEnabled(false);
        dk3Var.A0.setEnabled(false);
        ck3 ck3Var = dk3Var.f0[1];
        ck3Var.h = i3;
        ck3Var.setVisibility(0);
        dk3Var.k3 = z;
        dk3Var.i5(false);
        dk3Var.m5(true);
        ck3[] ck3VarArr = dk3Var.f0;
        if (z) {
            ck3VarArr[1].setTranslationX(ck3VarArr[0].getMeasuredWidth());
            return true;
        }
        ck3VarArr[1].setTranslationX(-ck3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.n0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        dk3 dk3Var = this.o0;
        if (view == dk3Var.L0) {
            return true;
        }
        if (jpa.f0) {
            return super.drawChild(canvas, view, j);
        }
        ck3[] ck3VarArr = dk3Var.f0;
        int i = 0;
        if (view != ck3VarArr[0] && ((ck3VarArr.length <= 1 || view != ck3VarArr[1]) && view != dk3Var.L1 && view != dk3Var.A0)) {
            aVar = ((e) dk3Var).actionBar;
            if (view == aVar && dk3Var.d4 != 1.0f) {
                canvas.save();
                if (dk3Var.e4) {
                    canvas.translate((1.0f - dk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
                } else {
                    float B = uv6.B(1.0f, dk3Var.d4, 0.05f, 1.0f);
                    canvas.translate((1.0f - dk3Var.d4) * (-gl.M(4.0f)), 0.0f);
                    aVar2 = ((e) dk3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = gl.m;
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
        if (view != dk3Var.L1 && view != dk3Var.A0) {
            canvas.clipRect(0.0f, (-getY()) + Z() + Y(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = dk3Var.d4;
        if (f != 1.0f) {
            if (dk3Var.e4) {
                canvas.translate((1.0f - dk3Var.d4) * gl.M(40.0f) * (-1), 0.0f);
            } else {
                float B2 = uv6.B(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - dk3Var.d4) * (-gl.M(4.0f)), 0.0f);
                canvas.scale(B2, B2, 0.0f, (-getY()) + dk3Var.O + Y());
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
        tl tlVar = this.o0.F3;
        if (tlVar != null) {
            tlVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tl tlVar = this.o0.F3;
        if (tlVar != null) {
            tlVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        rj3 rj3Var;
        int actionMasked = motionEvent.getActionMasked();
        dk3 dk3Var = this.o0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) dk3Var).actionBar;
            if (aVar.z()) {
                dk3Var.a1 = true;
            }
        }
        if (X() || (((rj3Var = dk3Var.A0) != null && rj3Var.Q) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj3.onLayout(boolean, int, int, int, int):void");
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
        dk3 dk3Var = this.o0;
        byte b = dk3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        r7 r7Var = dk3Var.n0;
        if (r7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r7Var.getLayoutParams();
            aVar5 = ((e) dk3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = gl.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) dk3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int Q = Q();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) dk3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof m93) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = gl.M(10.0f);
                        int M2 = gl.M(2.0f) + size3;
                        aVar4 = ((e) dk3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof ck3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = gl.M(2.0f) + size2;
                        if (dk3Var.H3.c()) {
                            if (dk3Var.x) {
                                M3 = gl.M(50.0f) + M3;
                            }
                            if (dk3Var.L) {
                                M3 = gl.M(81.0f) + M3;
                            }
                            M3 = gl.M(48.0f) + M3;
                        }
                        int i7 = M3 + dk3Var.Q;
                        if (dk3Var.x3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (dk3Var.f4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        kj3 kj3Var = dk3Var.D0;
                        if (childAt == kj3Var) {
                            kj3Var.setTranslationY(dk3Var.J0);
                            dk3Var.D0.s0.setKeyboardHeight(Q);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(gl.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            dk3Var.b3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = gl.Q;
                            aVar3 = ((e) dk3Var).actionBar;
                            rect.set(0, (gl.M(b) + aVar3.getMeasuredHeight()) - gl.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            ki3 ki3Var = dk3Var.D1;
                            if (ki3Var != null && ki3Var.V0(childAt)) {
                                if (gl.E) {
                                    if (gl.P1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(320.0f), getPaddingTop() + (size2 - gl.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - gl.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == dk3Var.H3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (dk3Var.f4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                dk3Var.H3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.m0) {
            post(new vj3(this, (byte) 1));
            this.m0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        dk3 dk3Var = this.o0;
        if (dk3Var.p3 && !dk3Var.o3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}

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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zp3 extends i6b {
    public final Paint a0;
    public int b0;
    public int c0;
    public int d0;
    public VelocityTracker e0;
    public final Rect f0;
    public boolean g0;
    public final tn2 h0;
    public final gq3 i0;

    public zp3(gq3 gq3Var, Context context) {
        super(context, null);
        this.i0 = gq3Var;
        this.a0 = new Paint(1);
        this.f0 = new Rect();
        this.h0 = new tn2(new ew6(this));
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.R():boolean");
    }

    public final void S(android.graphics.Canvas r10, float r11, android.graphics.Rect r12, android.graphics.Paint r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.S(android.graphics.Canvas, float, android.graphics.Rect, android.graphics.Paint):void");
    }

    public final int T() {
        a aVar;
        float f;
        gq3 gq3Var = this.i0;
        aVar = ((e) gq3Var).actionBar;
        float height = aVar.getHeight();
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var != null && yo3Var.c()) {
            f = gq3Var.K3.e;
        } else {
            f = 0.0f;
        }
        if (gq3Var.O) {
            height = rl4.z(1.0f, gq3Var.z3, (1.0f - f) * (1.0f - gq3Var.C1) * cn.M(81.0f), height);
        }
        return (int) rl4.z(1.0f, f, (1.0f - gq3Var.C1) * (1.0f - gq3Var.z3) * cn.M(48.0f), height + gq3Var.X);
    }

    public final int U() {
        float f;
        gq3 gq3Var = this.i0;
        float f2 = gq3Var.R;
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var != null && yo3Var.c()) {
            f = gq3Var.K3.e;
        } else {
            f = 0.0f;
        }
        return (int) rl4.z(1.0f, gq3Var.C1, rl4.h(1.0f, f, 1.0f - gq3Var.z3, f2), -getY());
    }

    public final boolean V(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        gq3 gq3Var = this.i0;
        up3 up3Var = gq3Var.D0;
        SparseIntArray sparseIntArray = up3Var.o0;
        int i2 = up3Var.O;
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
        gq3Var.s3 = false;
        gq3Var.r3 = true;
        this.c0 = (int) (motionEvent.getX() + gq3Var.o3);
        aVar = ((e) gq3Var).actionBar;
        aVar.setEnabled(false);
        gq3Var.D0.setEnabled(false);
        fq3 fq3Var = gq3Var.i0[1];
        fq3Var.h = i3;
        fq3Var.setVisibility(0);
        gq3Var.n3 = z;
        gq3Var.r5(false);
        gq3Var.v5(true);
        fq3[] fq3VarArr = gq3Var.i0;
        if (z) {
            fq3VarArr[1].setTranslationX(fq3VarArr[0].getMeasuredWidth());
            return true;
        }
        fq3VarArr[1].setTranslationX(-fq3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.h0.a(this, motionEvent) && !super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        gq3 gq3Var = this.i0;
        if (view == gq3Var.O0) {
            return true;
        }
        fq3[] fq3VarArr = gq3Var.i0;
        int i = 0;
        if (view != fq3VarArr[0] && ((fq3VarArr.length <= 1 || view != fq3VarArr[1]) && view != gq3Var.O1 && view != gq3Var.D0)) {
            aVar = ((e) gq3Var).actionBar;
            if (view == aVar && gq3Var.g4 != 1.0f) {
                canvas.save();
                if (gq3Var.h4) {
                    canvas.translate((1.0f - gq3Var.g4) * cn.M(40.0f) * (-1), 0.0f);
                } else {
                    float d = dg9.d(1.0f, gq3Var.g4, 0.05f, 1.0f);
                    canvas.translate((1.0f - gq3Var.g4) * (-cn.M(4.0f)), 0.0f);
                    aVar2 = ((e) gq3Var).actionBar;
                    if (aVar2.getOccupyStatusBar()) {
                        i = cn.m;
                    }
                    canvas.scale(d, d, 0.0f, (a.getCurrentActionBarHeight() / 2.0f) + i);
                }
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (view != gq3Var.O1 && view != gq3Var.D0) {
            canvas.clipRect(0.0f, (-getY()) + U() + T(), getMeasuredWidth(), getMeasuredHeight());
        }
        float f = gq3Var.g4;
        if (f != 1.0f) {
            if (gq3Var.h4) {
                canvas.translate((1.0f - gq3Var.g4) * cn.M(40.0f) * (-1), 0.0f);
            } else {
                float d2 = dg9.d(1.0f, f, 0.05f, 1.0f);
                canvas.translate((1.0f - gq3Var.g4) * (-cn.M(4.0f)), 0.0f);
                canvas.scale(d2, d2, 0.0f, (-getY()) + gq3Var.R + T());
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
        pn pnVar = this.i0.I3;
        if (pnVar != null) {
            pnVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn pnVar = this.i0.I3;
        if (pnVar != null) {
            pnVar.b();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        up3 up3Var;
        int actionMasked = motionEvent.getActionMasked();
        gq3 gq3Var = this.i0;
        if (actionMasked == 1 || actionMasked == 3) {
            aVar = ((e) gq3Var).actionBar;
            if (aVar.D()) {
                gq3Var.d1 = true;
            }
        }
        if (R() || (((up3Var = gq3Var.D0) != null && up3Var.T) || onTouchEvent(motionEvent))) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.onLayout(boolean, int, int, int, int):void");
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
        gq3 gq3Var = this.i0;
        byte b = gq3Var.a;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size2 > size) {
            z = true;
        } else {
            z = false;
        }
        setMeasuredDimension(size, size2);
        t7 t7Var = gq3Var.q0;
        if (t7Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t7Var.getLayoutParams();
            aVar5 = ((e) gq3Var).actionBar;
            if (aVar5.getOccupyStatusBar()) {
                i5 = cn.m;
            } else {
                i5 = 0;
            }
            layoutParams.topMargin = i5;
            layoutParams.height = a.getCurrentActionBarHeight();
        }
        aVar = ((e) gq3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        int J = J();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar2 = ((e) gq3Var).actionBar;
                if (childAt != aVar2) {
                    if (childAt instanceof ie3) {
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int size3 = View.MeasureSpec.getSize(i2);
                        int M = cn.M(10.0f);
                        int M2 = cn.M(2.0f) + size3;
                        aVar4 = ((e) gq3Var).actionBar;
                        childAt.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max(M, M2 - aVar4.getMeasuredHeight()), 1073741824));
                    } else if (childAt instanceof fq3) {
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        int M3 = cn.M(2.0f) + size2;
                        if (gq3Var.K3.c()) {
                            if (gq3Var.x) {
                                M3 = cn.M(50.0f) + M3;
                            }
                            if (gq3Var.O) {
                                M3 = cn.M(81.0f) + M3;
                            }
                            M3 = cn.M(48.0f) + M3;
                        }
                        int i7 = M3 + gq3Var.T;
                        if (gq3Var.A3 == null) {
                            childAt.setTranslationY(0.0f);
                        }
                        if (gq3Var.i4) {
                            i4 = (int) (i7 * 0.05f);
                        } else {
                            i4 = 0;
                        }
                        childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), i4);
                        childAt.measure(makeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), i7 + i4), 1073741824));
                        childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                    } else {
                        np3 np3Var = gq3Var.G0;
                        if (childAt == np3Var) {
                            np3Var.setTranslationY(gq3Var.M0);
                            gq3Var.G0.v0.setKeyboardHeight(J);
                            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                            int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(cn.M(b) + View.MeasureSpec.getSize(i2), 1073741824);
                            gq3Var.j3(true);
                            childAt.measure(makeMeasureSpec3, makeMeasureSpec4);
                            childAt.setPivotX(childAt.getMeasuredWidth() / 2.0f);
                            Rect rect = cn.Q;
                            aVar3 = ((e) gq3Var).actionBar;
                            rect.set(0, (cn.M(b) + aVar3.getMeasuredHeight()) - cn.M(2.0f), childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                        } else {
                            oo3 oo3Var = gq3Var.G1;
                            if (oo3Var != null && oo3Var.a1(childAt)) {
                                if (cn.E) {
                                    if (cn.S1()) {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(320.0f), getPaddingTop() + (size2 - cn.m)), 1073741824));
                                    } else {
                                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size2 - cn.m), 1073741824));
                                    }
                                } else {
                                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, 1073741824));
                                }
                            } else if (childAt == gq3Var.K3) {
                                int size4 = View.MeasureSpec.getSize(i2);
                                if (gq3Var.i4) {
                                    i3 = (int) (size4 * 0.05f);
                                } else {
                                    i3 = 0;
                                }
                                gq3Var.K3.setTransitionPaddingBottom(i3);
                                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(Math.max(cn.M(10.0f), size4 + i3), 1073741824));
                            } else {
                                measureChildWithMargins(childAt, i, 0, i2, 0);
                            }
                        }
                    }
                }
            }
        }
        if (z != this.g0) {
            post(new yp3(this, (byte) 1));
            this.g0 = z;
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp3.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        gq3 gq3Var = this.i0;
        if (gq3Var.s3 && !gq3Var.r3) {
            onTouchEvent(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }
}

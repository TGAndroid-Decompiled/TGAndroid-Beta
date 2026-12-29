package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wd7 extends ch9 {
    public final ArrayList i3;
    public final sn j3;
    public final sn k3;
    public final cl2 l3;
    public final be7 m3;

    public wd7(be7 be7Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.m3 = be7Var;
        this.i3 = new ArrayList(10);
        i63 i63Var = i63.h;
        this.j3 = new sn(this, 0L, 360L, i63Var);
        this.k3 = new sn(this, 0L, 360L, i63Var);
        this.l3 = new cl2((byte) 17);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pd2 pd2Var;
        be7 be7Var = this.m3;
        if (be7Var.w && ((view == (pd2Var = be7Var.T) && pd2Var != null && pd2Var.getCurrentPosition() == null) || view == be7Var.a0)) {
            return false;
        }
        if (!(view instanceof pd2)) {
            return true;
        }
        pd2 pd2Var2 = (pd2) view;
        pd2Var2.setInvalidatesParent(true);
        pd2Var2.T0(canvas);
        canvas.save();
        canvas.translate(pd2Var2.getX(), pd2Var2.getY());
        canvas.scale(pd2Var2.getScaleX(), pd2Var2.getScaleY(), pd2Var2.getPivotX(), pd2Var2.getPivotY());
        if (pd2Var2.M0() && pd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, pd2Var2.getPaddingTop());
            pd2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(pd2Var2.getX(), pd2Var2.getY() + pd2Var2.getPaddingTop());
        canvas.scale(pd2Var2.getScaleX(), pd2Var2.getScaleY(), pd2Var2.getPivotX(), pd2Var2.getPivotY());
        if (pd2Var2.getCurrentPosition() != null && (((pd2Var2.getCurrentPosition().l & pd2Var2.z()) != 0 && (pd2Var2.getCurrentPosition().l & 1) != 0) || (pd2Var2.getCurrentMessagesGroup() != null && pd2Var2.getCurrentMessagesGroup().i))) {
            pd2Var2.R0(pd2Var2.getAlpha(), canvas, false);
        }
        if (pd2Var2.getCurrentPosition() != null && (((pd2Var2.getCurrentPosition().l & 8) != 0 && (pd2Var2.getCurrentPosition().l & 1) != 0) || (pd2Var2.getCurrentMessagesGroup() != null && pd2Var2.getCurrentMessagesGroup().i))) {
            pd2Var2.s1(canvas, pd2Var2.getAlpha(), null);
            pd2Var2.W0(canvas, pd2Var2.getAlpha());
        }
        if (pd2Var2.getCurrentPosition() != null) {
            pd2Var2.j1(canvas, pd2Var2.getAlpha());
        }
        if (pd2Var2.getCurrentPosition() == null || pd2Var2.getCurrentPosition().h) {
            pd2Var2.D1(pd2Var2.getAlpha(), canvas, true);
        }
        pd2Var2.k1(canvas);
        pd2Var2.getTransitionParams().d();
        canvas.restore();
        pd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ae7)) {
                ae7 ae7Var = (ae7) childAt;
                ae7Var.Ye = childAt.getTop();
                ae7Var.Ze = childAt.getBottom();
                ae7Var.af = ae7Var.getMessageObject().j1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int measuredHeight;
        int l;
        int i3;
        be7 be7Var = this.m3;
        if (be7Var.Q.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = nm.M(f);
        ViewGroup viewGroup = be7Var.c0;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((nm.q.y - (M + measuredHeight)) - nm.M(8.0f)) - be7Var.d.b), Integer.MIN_VALUE));
        if (be7Var.s0) {
            l = be7Var.b0;
        } else {
            l = be7Var.Z.l();
        }
        int max = Math.max(nm.M(12.0f) + l, -((nm.M(7.0f) + be7Var.u0[0]) - getMeasuredWidth()));
        int i4 = be7Var.R;
        int measuredWidth = getMeasuredWidth() - max;
        if (be7Var.S.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - nm.M(8.0f)) + Math.max(0, i4 - (measuredWidth - nm.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yc7 extends eg9 {
    public final ArrayList g3;
    public final gn h3;
    public final gn i3;
    public final lp3 j3;
    public final cd7 k3;

    public yc7(cd7 cd7Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.k3 = cd7Var;
        this.g3 = new ArrayList(10);
        f73 f73Var = f73.h;
        this.h3 = new gn(this, 0L, 360L, f73Var);
        this.i3 = new gn(this, 0L, 360L, f73Var);
        this.j3 = new lp3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 yd2Var;
        cd7 cd7Var = this.k3;
        if (cd7Var.w && ((view == (yd2Var = cd7Var.Q) && yd2Var != null && yd2Var.getCurrentPosition() == null) || view == cd7Var.X)) {
            return false;
        }
        if (!(view instanceof yd2)) {
            return true;
        }
        yd2 yd2Var2 = (yd2) view;
        yd2Var2.setInvalidatesParent(true);
        yd2Var2.R0(canvas);
        canvas.save();
        canvas.translate(yd2Var2.getX(), yd2Var2.getY());
        canvas.scale(yd2Var2.getScaleX(), yd2Var2.getScaleY(), yd2Var2.getPivotX(), yd2Var2.getPivotY());
        if (yd2Var2.K0() && yd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, yd2Var2.getPaddingTop());
            yd2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(yd2Var2.getX(), yd2Var2.getY() + yd2Var2.getPaddingTop());
        canvas.scale(yd2Var2.getScaleX(), yd2Var2.getScaleY(), yd2Var2.getPivotX(), yd2Var2.getPivotY());
        if (yd2Var2.getCurrentPosition() != null && (((yd2Var2.getCurrentPosition().l & yd2Var2.B()) != 0 && (yd2Var2.getCurrentPosition().l & 1) != 0) || (yd2Var2.getCurrentMessagesGroup() != null && yd2Var2.getCurrentMessagesGroup().i))) {
            yd2Var2.P0(yd2Var2.getAlpha(), canvas, false);
        }
        if (yd2Var2.getCurrentPosition() != null && (((yd2Var2.getCurrentPosition().l & 8) != 0 && (yd2Var2.getCurrentPosition().l & 1) != 0) || (yd2Var2.getCurrentMessagesGroup() != null && yd2Var2.getCurrentMessagesGroup().i))) {
            yd2Var2.p1(canvas, yd2Var2.getAlpha(), null);
            yd2Var2.U0(canvas, yd2Var2.getAlpha());
        }
        if (yd2Var2.getCurrentPosition() != null) {
            yd2Var2.g1(canvas, yd2Var2.getAlpha());
        }
        if (yd2Var2.getCurrentPosition() == null || yd2Var2.getCurrentPosition().h) {
            yd2Var2.y1(yd2Var2.getAlpha(), canvas, true);
        }
        yd2Var2.h1(canvas);
        yd2Var2.getTransitionParams().d();
        canvas.restore();
        yd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof bd7)) {
                bd7 bd7Var = (bd7) childAt;
                bd7Var.je = childAt.getTop();
                bd7Var.ke = childAt.getBottom();
                bd7Var.le = bd7Var.getMessageObject().f1();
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
        cd7 cd7Var = this.k3;
        if (cd7Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = bm.M(f);
        ViewGroup viewGroup = cd7Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((bm.q.y - (M + measuredHeight)) - bm.M(8.0f)) - cd7Var.d.b), Integer.MIN_VALUE));
        if (cd7Var.p0) {
            l = cd7Var.Y;
        } else {
            l = cd7Var.W.l();
        }
        int max = Math.max(bm.M(12.0f) + l, -((bm.M(7.0f) + cd7Var.r0[0]) - getMeasuredWidth()));
        int i4 = cd7Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (cd7Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - bm.M(8.0f)) + Math.max(0, i4 - (measuredWidth - bm.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}

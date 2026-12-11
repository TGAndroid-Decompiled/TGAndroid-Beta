package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class zb7 extends ye9 {
    public final ArrayList g3;
    public final fn h3;
    public final fn i3;
    public final wo3 j3;
    public final dc7 k3;

    public zb7(dc7 dc7Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.k3 = dc7Var;
        this.g3 = new ArrayList(10);
        r63 r63Var = r63.h;
        this.h3 = new fn(this, 0L, 360L, r63Var);
        this.i3 = new fn(this, 0L, 360L, r63Var);
        this.j3 = new wo3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        td2 td2Var;
        dc7 dc7Var = this.k3;
        if (dc7Var.w && ((view == (td2Var = dc7Var.Q) && td2Var != null && td2Var.getCurrentPosition() == null) || view == dc7Var.X)) {
            return false;
        }
        if (!(view instanceof td2)) {
            return true;
        }
        td2 td2Var2 = (td2) view;
        td2Var2.setInvalidatesParent(true);
        td2Var2.T0(canvas);
        canvas.save();
        canvas.translate(td2Var2.getX(), td2Var2.getY());
        canvas.scale(td2Var2.getScaleX(), td2Var2.getScaleY(), td2Var2.getPivotX(), td2Var2.getPivotY());
        if (td2Var2.M0() && td2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, td2Var2.getPaddingTop());
            td2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(td2Var2.getX(), td2Var2.getY() + td2Var2.getPaddingTop());
        canvas.scale(td2Var2.getScaleX(), td2Var2.getScaleY(), td2Var2.getPivotX(), td2Var2.getPivotY());
        if (td2Var2.getCurrentPosition() != null && (((td2Var2.getCurrentPosition().l & td2Var2.B()) != 0 && (td2Var2.getCurrentPosition().l & 1) != 0) || (td2Var2.getCurrentMessagesGroup() != null && td2Var2.getCurrentMessagesGroup().i))) {
            td2Var2.R0(td2Var2.getAlpha(), canvas, false);
        }
        if (td2Var2.getCurrentPosition() != null && (((td2Var2.getCurrentPosition().l & 8) != 0 && (td2Var2.getCurrentPosition().l & 1) != 0) || (td2Var2.getCurrentMessagesGroup() != null && td2Var2.getCurrentMessagesGroup().i))) {
            td2Var2.r1(canvas, td2Var2.getAlpha(), null);
            td2Var2.W0(canvas, td2Var2.getAlpha());
        }
        if (td2Var2.getCurrentPosition() != null) {
            td2Var2.i1(canvas, td2Var2.getAlpha());
        }
        if (td2Var2.getCurrentPosition() == null || td2Var2.getCurrentPosition().h) {
            td2Var2.B1(td2Var2.getAlpha(), canvas, true);
        }
        td2Var2.j1(canvas);
        td2Var2.getTransitionParams().d();
        canvas.restore();
        td2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof cc7)) {
                cc7 cc7Var = (cc7) childAt;
                cc7Var.Yd = childAt.getTop();
                cc7Var.Zd = childAt.getBottom();
                cc7Var.ae = cc7Var.getMessageObject().f1();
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
        dc7 dc7Var = this.k3;
        if (dc7Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = am.M(f);
        ViewGroup viewGroup = dc7Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((am.q.y - (M + measuredHeight)) - am.M(8.0f)) - dc7Var.d.b), Integer.MIN_VALUE));
        if (dc7Var.p0) {
            l = dc7Var.Y;
        } else {
            l = dc7Var.W.l();
        }
        int max = Math.max(am.M(12.0f) + l, -((am.M(7.0f) + dc7Var.r0[0]) - getMeasuredWidth()));
        int i4 = dc7Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (dc7Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - am.M(8.0f)) + Math.max(0, i4 - (measuredWidth - am.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}

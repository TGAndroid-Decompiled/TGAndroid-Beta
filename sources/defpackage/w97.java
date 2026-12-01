package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class w97 extends tb9 {
    public final ArrayList f3;
    public final lm g3;
    public final lm h3;
    public final vn3 i3;
    public final aa7 j3;

    public w97(aa7 aa7Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.j3 = aa7Var;
        this.f3 = new ArrayList(10);
        q53 q53Var = q53.h;
        this.g3 = new lm(this, 0L, 360L, q53Var);
        this.h3 = new lm(this, 0L, 360L, q53Var);
        this.i3 = new vn3((byte) 8);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w97.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yc2 yc2Var;
        aa7 aa7Var = this.j3;
        if (aa7Var.w && ((view == (yc2Var = aa7Var.Q) && yc2Var != null && yc2Var.getCurrentPosition() == null) || view == aa7Var.X)) {
            return false;
        }
        if (!(view instanceof yc2)) {
            return true;
        }
        yc2 yc2Var2 = (yc2) view;
        yc2Var2.setInvalidatesParent(true);
        yc2Var2.S0(canvas);
        canvas.save();
        canvas.translate(yc2Var2.getX(), yc2Var2.getY());
        canvas.scale(yc2Var2.getScaleX(), yc2Var2.getScaleY(), yc2Var2.getPivotX(), yc2Var2.getPivotY());
        if (yc2Var2.L0() && yc2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, yc2Var2.getPaddingTop());
            yc2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(yc2Var2.getX(), yc2Var2.getY() + yc2Var2.getPaddingTop());
        canvas.scale(yc2Var2.getScaleX(), yc2Var2.getScaleY(), yc2Var2.getPivotX(), yc2Var2.getPivotY());
        if (yc2Var2.getCurrentPosition() != null && (((yc2Var2.getCurrentPosition().l & yc2Var2.E()) != 0 && (yc2Var2.getCurrentPosition().l & 1) != 0) || (yc2Var2.getCurrentMessagesGroup() != null && yc2Var2.getCurrentMessagesGroup().i))) {
            yc2Var2.Q0(yc2Var2.getAlpha(), canvas, false);
        }
        if (yc2Var2.getCurrentPosition() != null && (((yc2Var2.getCurrentPosition().l & 8) != 0 && (yc2Var2.getCurrentPosition().l & 1) != 0) || (yc2Var2.getCurrentMessagesGroup() != null && yc2Var2.getCurrentMessagesGroup().i))) {
            yc2Var2.q1(canvas, yc2Var2.getAlpha(), null);
            yc2Var2.V0(canvas, yc2Var2.getAlpha());
        }
        if (yc2Var2.getCurrentPosition() != null) {
            yc2Var2.h1(canvas, yc2Var2.getAlpha());
        }
        if (yc2Var2.getCurrentPosition() == null || yc2Var2.getCurrentPosition().h) {
            yc2Var2.A1(yc2Var2.getAlpha(), canvas, true);
        }
        yc2Var2.i1(canvas);
        yc2Var2.getTransitionParams().d();
        canvas.restore();
        yc2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof z97)) {
                z97 z97Var = (z97) childAt;
                z97Var.Md = childAt.getTop();
                z97Var.Nd = childAt.getBottom();
                z97Var.Od = z97Var.getMessageObject().e1();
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
        aa7 aa7Var = this.j3;
        if (aa7Var.N.isEmpty()) {
            f = -6.0f;
        } else {
            f = 48.0f;
        }
        int M = gl.M(f);
        ViewGroup viewGroup = aa7Var.Z;
        if (viewGroup == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = viewGroup.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((gl.q.y - (M + measuredHeight)) - gl.M(8.0f)) - aa7Var.d.b), Integer.MIN_VALUE));
        if (aa7Var.p0) {
            l = aa7Var.Y;
        } else {
            l = aa7Var.W.l();
        }
        int max = Math.max(gl.M(12.0f) + l, -((gl.M(7.0f) + aa7Var.r0[0]) - getMeasuredWidth()));
        int i4 = aa7Var.O;
        int measuredWidth = getMeasuredWidth() - max;
        if (aa7Var.P.i()) {
            i3 = 0;
        } else {
            i3 = 40;
        }
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - gl.M(8.0f)) + Math.max(0, i4 - (measuredWidth - gl.M(i3 + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}

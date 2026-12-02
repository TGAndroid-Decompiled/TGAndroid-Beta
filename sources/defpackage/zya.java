package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class zya extends woc {
    public final q0b W;

    public zya(q0b q0bVar, Context context) {
        super(context, null);
        this.W = q0bVar;
    }

    @Override
    public final void E(View view, float f) {
        View view2;
        v05 v05Var;
        v05 v05Var2;
        bza bzaVar;
        bza bzaVar2;
        bza bzaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        q0b q0bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * q0bVar.s0) + f);
        float f2 = 0.0f;
        if (i <= 0.0f) {
            f2 = view.getMeasuredWidth();
        }
        view.setPivotX(f2);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                v05Var = q0bVar.T1;
                if (v05Var != null && view2 == v05Var.P1 && (bzaVar3 = v05Var.V1) != null) {
                    bzaVar3.invalidate();
                }
                if (view2 == q0bVar.P1 && (bzaVar2 = q0bVar.V1) != null) {
                    bzaVar2.invalidate();
                }
                v05Var2 = q0bVar.U1;
                if (v05Var2 == null && view2 == v05Var2.P1 && (bzaVar = v05Var2.V1) != null) {
                    bzaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        v05Var = q0bVar.T1;
        if (v05Var != null) {
            bzaVar3.invalidate();
        }
        if (view2 == q0bVar.P1) {
            bzaVar2.invalidate();
        }
        v05Var2 = q0bVar.U1;
        if (v05Var2 == null) {
        }
    }

    @Override
    public final void F() {
        super.F();
        int i = this.b;
        q0b q0bVar = this.W;
        boolean z = false;
        if (i != q0bVar.w1(false)) {
            if (this.b > q0bVar.w1(false)) {
                z = true;
            }
            ol.d3(new r88((byte) 19, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        sza szaVar = this.W.S2;
        if (szaVar != null && !szaVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        q0b q0bVar = this.W;
        canvas.clipRect(q0bVar.s0, -getHeight(), getWidth() - q0bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}

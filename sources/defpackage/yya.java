package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class yya extends voc {
    public final p0b W;

    public yya(p0b p0bVar, Context context) {
        super(context, null);
        this.W = p0bVar;
    }

    @Override
    public final void E(View view, float f) {
        View view2;
        u05 u05Var;
        u05 u05Var2;
        aza azaVar;
        aza azaVar2;
        aza azaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        p0b p0bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * p0bVar.s0) + f);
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
                u05Var = p0bVar.T1;
                if (u05Var != null && view2 == u05Var.P1 && (azaVar3 = u05Var.V1) != null) {
                    azaVar3.invalidate();
                }
                if (view2 == p0bVar.P1 && (azaVar2 = p0bVar.V1) != null) {
                    azaVar2.invalidate();
                }
                u05Var2 = p0bVar.U1;
                if (u05Var2 == null && view2 == u05Var2.P1 && (azaVar = u05Var2.V1) != null) {
                    azaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        u05Var = p0bVar.T1;
        if (u05Var != null) {
            azaVar3.invalidate();
        }
        if (view2 == p0bVar.P1) {
            azaVar2.invalidate();
        }
        u05Var2 = p0bVar.U1;
        if (u05Var2 == null) {
        }
    }

    @Override
    public final void F() {
        super.F();
        int i = this.b;
        p0b p0bVar = this.W;
        boolean z = false;
        if (i != p0bVar.w1(false)) {
            if (this.b > p0bVar.w1(false)) {
                z = true;
            }
            ol.d3(new q88((byte) 19, this, z));
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        rza rzaVar = this.W.S2;
        if (rzaVar != null && !rzaVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        p0b p0bVar = this.W;
        canvas.clipRect(p0bVar.s0, -getHeight(), getWidth() - p0bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}

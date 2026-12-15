package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class z2b extends dtc {
    public final s4b W;

    public z2b(s4b s4bVar, Context context) {
        super(context, null);
        this.W = s4bVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        d35 d35Var;
        d35 d35Var2;
        b3b b3bVar;
        b3b b3bVar2;
        b3b b3bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        s4b s4bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * s4bVar.s0) + f);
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
                d35Var = s4bVar.T1;
                if (d35Var != null && view2 == d35Var.P1 && (b3bVar3 = d35Var.V1) != null) {
                    b3bVar3.invalidate();
                }
                if (view2 == s4bVar.P1 && (b3bVar2 = s4bVar.V1) != null) {
                    b3bVar2.invalidate();
                }
                d35Var2 = s4bVar.U1;
                if (d35Var2 == null && view2 == d35Var2.P1 && (b3bVar = d35Var2.V1) != null) {
                    b3bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        d35Var = s4bVar.T1;
        if (d35Var != null) {
            b3bVar3.invalidate();
        }
        if (view2 == s4bVar.P1) {
            b3bVar2.invalidate();
        }
        d35Var2 = s4bVar.U1;
        if (d35Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        s4b s4bVar = this.W;
        boolean z = false;
        if (i != s4bVar.y1(false)) {
            if (this.b > s4bVar.y1(false)) {
                z = true;
            }
            bm.f3(new hc8((byte) 16, this, z));
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        t3b t3bVar = this.W.W2;
        if (t3bVar != null && !t3bVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        s4b s4bVar = this.W;
        canvas.clipRect(s4bVar.s0, -getHeight(), getWidth() - s4bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}

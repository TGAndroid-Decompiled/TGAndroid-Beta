package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class y99 extends af0 {
    public boolean H;
    public dm I;
    public fm J;
    public boolean K;
    public final aa9 L;

    public y99(aa9 aa9Var, Context context) {
        super(context);
        this.L = aa9Var;
        getImageReceiver().T(3);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        dm dmVar = this.I;
        if (dmVar != null) {
            dmVar.b(this);
        }
        fm fmVar = this.J;
        if (fmVar != null) {
            fmVar.f(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        dm dmVar = this.I;
        if (dmVar != null) {
            dmVar.o(this);
        }
        fm fmVar = this.J;
        if (fmVar != null) {
            fmVar.d(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        dm dmVar = this.I;
        if (dmVar != null) {
            dmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(255);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        fm fmVar = this.J;
        if (fmVar != null) {
            fmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            aa9 aa9Var = this.L;
            if (aa9Var.a == 2 && !aa9Var.z) {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            } else {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            }
        }
        super.onDraw(canvas);
    }
}

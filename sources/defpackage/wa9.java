package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class wa9 extends bf0 {
    public final byte H;
    public final xa9 I;

    public wa9(xa9 xa9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = xa9Var;
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new va9(this, (byte) 0);
            case 1:
                return new va9(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                xa9 xa9Var = this.I;
                wa9 wa9Var = xa9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !xa9Var.F) {
                    this.a.y().start();
                }
                if (xa9Var.s && !xa9Var.w && this.a.y() != null && this.a.y().w() && wa9Var.a.y() != null && wa9Var.a.y().q()) {
                    xa9Var.w = true;
                    wa9Var.a.y().J(0, false, true);
                    wa9Var.setVisibility(0);
                    Runnable runnable = xa9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pl.e3(new l79(this, (byte) 4));
                }
                invalidate();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        byte b = this.H;
        xa9 xa9Var = this.I;
        switch (b) {
            case 0:
                za9 za9Var = xa9Var.Q;
                if (!um5.c(this, za9Var)) {
                    super.invalidate();
                    za9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!um5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                xa9Var.Q.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                return;
            case 2:
                em emVar = this.e;
                if (emVar != null) {
                    imageReceiver = emVar.k;
                } else {
                    imageReceiver = this.a;
                }
                if (imageReceiver != null && imageReceiver.y() != null) {
                    imageReceiver.y().start();
                }
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.H) {
            case 0:
                if (um5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (um5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            default:
                super.invalidate(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                za9 za9Var = this.I.Q;
                if (um5.c(this, za9Var)) {
                    return;
                }
                super.invalidate(rect);
                za9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}

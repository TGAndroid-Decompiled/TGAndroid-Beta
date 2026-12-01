package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class x89 extends ne0 {
    public final byte H;
    public final y89 I;

    public x89(y89 y89Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = y89Var;
    }

    @Override
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new w89(this, (byte) 0);
            case 1:
                return new w89(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                y89 y89Var = this.I;
                x89 x89Var = y89Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !y89Var.F) {
                    this.a.y().start();
                }
                if (y89Var.s && !y89Var.w && this.a.y() != null && this.a.y().v() && x89Var.a.y() != null && x89Var.a.y().p()) {
                    y89Var.w = true;
                    x89Var.a.y().I(0, false, true);
                    x89Var.setVisibility(0);
                    Runnable runnable = y89Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    gl.d3(new v89(this, (byte) 0));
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
        y89 y89Var = this.I;
        switch (b) {
            case 0:
                a99 a99Var = y89Var.Q;
                if (!rl5.c(this, a99Var)) {
                    super.invalidate();
                    a99Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!rl5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                y89Var.Q.invalidate();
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
                vl vlVar = this.e;
                if (vlVar != null) {
                    imageReceiver = vlVar.k;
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
                if (rl5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (rl5.c(this)) {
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
                a99 a99Var = this.I.Q;
                if (rl5.c(this, a99Var)) {
                    return;
                }
                super.invalidate(rect);
                a99Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}

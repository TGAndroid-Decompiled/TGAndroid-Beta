package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class yl9 extends yg0 {
    public final byte K;
    public final zl9 L;

    public yl9(zl9 zl9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = zl9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new xl9(this, (byte) 0);
            case 1:
                return new xl9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                zl9 zl9Var = this.L;
                yl9 yl9Var = zl9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !zl9Var.I) {
                    this.a.x().start();
                }
                if (zl9Var.s && !zl9Var.w && this.a.x() != null && this.a.x().w() && yl9Var.a.x() != null && yl9Var.a.x().q()) {
                    zl9Var.w = true;
                    yl9Var.a.x().J(0, false, true);
                    yl9Var.setVisibility(0);
                    Runnable runnable = zl9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cn.g3(new h99(this, (byte) 15));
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
        byte b = this.K;
        zl9 zl9Var = this.L;
        switch (b) {
            case 0:
                bm9 bm9Var = zl9Var.T;
                if (!cv5.c(this, bm9Var)) {
                    super.invalidate();
                    bm9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!cv5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                zl9Var.T.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                return;
            case 2:
                rn rnVar = this.e;
                if (rnVar != null) {
                    imageReceiver = rnVar.k;
                } else {
                    imageReceiver = this.a;
                }
                if (imageReceiver != null && imageReceiver.x() != null) {
                    imageReceiver.x().start();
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
        switch (this.K) {
            case 0:
                if (cv5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (cv5.c(this)) {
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
        switch (this.K) {
            case 0:
                bm9 bm9Var = this.L.T;
                if (cv5.c(this, bm9Var)) {
                    return;
                }
                super.invalidate(rect);
                bm9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}

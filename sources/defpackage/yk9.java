package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;
public final class yk9 extends yg0 {
    public final byte K;
    public final zk9 L;

    public yk9(zk9 zk9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = zk9Var;
    }

    @Override
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new xk9(this, (byte) 0);
            case 1:
                return new xk9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                zk9 zk9Var = this.L;
                yk9 yk9Var = zk9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !zk9Var.I) {
                    this.a.x().start();
                }
                if (zk9Var.s && !zk9Var.w && this.a.x() != null && this.a.x().w() && yk9Var.a.x() != null && yk9Var.a.x().q()) {
                    zk9Var.w = true;
                    yk9Var.a.x().J(0, false, true);
                    yk9Var.setVisibility(0);
                    Runnable runnable = zk9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cn.g3(new s69(this, (byte) 17));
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
        zk9 zk9Var = this.L;
        switch (b) {
            case 0:
                bl9 bl9Var = zk9Var.T;
                if (!yu5.c(this, bl9Var)) {
                    super.invalidate();
                    bl9Var.invalidate();
                    return;
                }
                return;
            case 1:
                if (!yu5.c(this)) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                zk9Var.T.invalidate();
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
                if (yu5.c(this)) {
                    return;
                }
                super.invalidate(i, i2, i3, i4);
                return;
            case 1:
                if (yu5.c(this)) {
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
                bl9 bl9Var = this.L.T;
                if (yu5.c(this, bl9Var)) {
                    return;
                }
                super.invalidate(rect);
                bl9Var.invalidate();
                return;
            default:
                super.invalidate(rect);
                return;
        }
    }
}

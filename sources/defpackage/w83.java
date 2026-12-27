package defpackage;

import android.graphics.drawable.Drawable;
public final class w83 implements Drawable.Callback {
    public final byte a;
    public final x83 b;

    public w83(x83 x83Var, byte b) {
        this.a = b;
        this.b = x83Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        x83 x83Var = this.b;
        switch (b) {
            case 0:
                if (x83Var.c < 1.0f) {
                    x83Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (x83Var.c > 0.0f) {
                    x83Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        x83 x83Var = this.b;
        switch (b) {
            case 0:
                if (x83Var.c < 1.0f) {
                    x83Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (x83Var.c > 0.0f) {
                    x83Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        x83 x83Var = this.b;
        switch (b) {
            case 0:
                if (x83Var.c < 1.0f) {
                    x83Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (x83Var.c > 0.0f) {
                    x83Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}

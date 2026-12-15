package defpackage;

import android.graphics.drawable.Drawable;
public final class y63 implements Drawable.Callback {
    public final byte a;
    public final z63 b;

    public y63(z63 z63Var, byte b) {
        this.a = b;
        this.b = z63Var;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                if (z63Var.c < 1.0f) {
                    z63Var.invalidateSelf();
                    return;
                }
                return;
            default:
                if (z63Var.c > 0.0f) {
                    z63Var.invalidateSelf();
                    return;
                }
                return;
        }
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                if (z63Var.c < 1.0f) {
                    z63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
            default:
                if (z63Var.c > 0.0f) {
                    z63Var.scheduleSelf(runnable, j);
                    return;
                }
                return;
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        byte b = this.a;
        z63 z63Var = this.b;
        switch (b) {
            case 0:
                if (z63Var.c < 1.0f) {
                    z63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
            default:
                if (z63Var.c > 0.0f) {
                    z63Var.unscheduleSelf(runnable);
                    return;
                }
                return;
        }
    }
}

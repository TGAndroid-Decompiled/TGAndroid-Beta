package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class zia extends mc9 {
    public final byte f3;
    public final zja g3;

    public zia(zja zjaVar, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.f3 = b;
        this.g3 = zjaVar;
    }

    @Override
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        zja zjaVar = this.g3;
        switch (b) {
            case 0:
                if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < pl.M(f2) + zjaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < pl.M(f2) + zjaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        zja zjaVar = this.g3;
        switch (b) {
            case 0:
                mc9 mc9Var = zjaVar.v1;
                if (mc9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = zjaVar.g2;
                    if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (mc9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                mc9 mc9Var2 = zjaVar.v1;
                if (mc9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = zjaVar.g2;
                    if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, pl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (mc9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}

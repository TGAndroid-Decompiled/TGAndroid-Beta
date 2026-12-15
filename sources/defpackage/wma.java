package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class wma extends gg9 {
    public final byte g3;
    public final wna h3;

    public wma(wna wnaVar, Context context, cyb cybVar, byte b) {
        super(context, cybVar);
        this.g3 = b;
        this.h3 = wnaVar;
    }

    @Override
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        wna wnaVar = this.h3;
        switch (b) {
            case 0:
                if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + wnaVar.x2.b) {
                    return false;
                }
                return true;
            default:
                if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f < bm.M(f2) + wnaVar.x2.b) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        wna wnaVar = this.h3;
        switch (b) {
            case 0:
                gg9 gg9Var = wnaVar.v1;
                if (gg9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = wnaVar.g2;
                    if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (gg9Var.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
            default:
                gg9 gg9Var2 = wnaVar.v1;
                if (gg9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = wnaVar.g2;
                    if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (gg9Var2.getVisibility() != 8) {
                    canvas.restore();
                    return;
                }
                return;
        }
    }
}

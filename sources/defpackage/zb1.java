package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class zb1 extends f57 {
    public final byte W;
    public final KeyEvent.Callback a0;

    public zb1(KeyEvent.Callback callback, Context context, long j, e eVar, atb atbVar, byte b) {
        super(context, j, 0L, eVar, atbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                dc1 dc1Var = (dc1) this.a0;
                Paint paint = dc1Var.e;
                RectF rectF = dc1Var.z0;
                rectF.set(rect);
                boolean g = dc1Var.g();
                im0 im0Var = dc1Var.U;
                if (g) {
                    dc1Var.h(im0Var, canvas, dc1Var.z0, f, false, -dc1Var.N.getX(), -dc1Var.N.getY(), false);
                    return;
                }
                Paint c = im0Var.c(1.0f);
                if (c == null) {
                    paint.setAlpha(128);
                    canvas.drawRoundRect(rectF, f, f, paint);
                    return;
                }
                canvas.drawRoundRect(rectF, f, f, c);
                paint.setAlpha(80);
                canvas.drawRoundRect(rectF, f, f, paint);
                return;
            default:
                super.f(canvas, rect, f);
                return;
        }
    }

    @Override
    public final boolean h() {
        switch (this.W) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override
    public final void i() {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((j22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void n(boolean z) {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((j22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    return;
                }
                return;
            default:
                return;
        }
    }
}

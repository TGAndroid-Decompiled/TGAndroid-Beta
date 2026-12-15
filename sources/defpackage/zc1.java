package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class zc1 extends g87 {
    public final byte W;
    public final KeyEvent.Callback a0;

    public zc1(KeyEvent.Callback callback, Context context, long j, e eVar, yxb yxbVar, byte b) {
        super(context, j, 0L, eVar, yxbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                dd1 dd1Var = (dd1) this.a0;
                Paint paint = dd1Var.e;
                RectF rectF = dd1Var.z0;
                rectF.set(rect);
                boolean g = dd1Var.g();
                gn0 gn0Var = dd1Var.U;
                if (g) {
                    dd1Var.h(gn0Var, canvas, dd1Var.z0, f, false, -dd1Var.N.getX(), -dd1Var.N.getY(), false);
                    return;
                }
                Paint c = gn0Var.c(1.0f);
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    return;
                }
                return;
            default:
                return;
        }
    }
}

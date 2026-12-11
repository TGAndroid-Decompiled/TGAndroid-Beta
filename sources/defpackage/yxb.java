package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class yxb extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final zyb c;

    public yxb(zyb zybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = zybVar;
                super(context);
                this.b = new RectF();
                return;
            default:
                this.c = zybVar;
                this.b = new RectF();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        zyb zybVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yxb yxbVar = zybVar.F0;
                pyb pybVar = zybVar.z0;
                ayb aybVar = zybVar.a;
                jwb.s(yxbVar, pybVar, aybVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar.e("paintChatActionBackground"));
                if (jwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yxb yxbVar2 = zybVar.G0;
                pyb pybVar2 = zybVar.z0;
                ayb aybVar2 = zybVar.a;
                jwb.s(yxbVar2, pybVar2, aybVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar2.e("paintChatActionBackground"));
                if (jwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar2.e("paintChatActionBackgroundDarken"));
                    return;
                }
                return;
        }
    }
}

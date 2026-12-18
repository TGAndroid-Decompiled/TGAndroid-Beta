package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class y75 extends wtc {
    public final y13 f0;
    public TL_stories.PrepaidGiveaway g0;

    public y75(Context context) {
        super(context, 0, 0, false);
        this.f0 = new y13(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.g0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        y13 y13Var = this.f0;
        ld0 ld0Var = this.I;
        if (z) {
            ld0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            y13Var.c = valueOf;
            y13Var.e = y13Var.b.measureText(valueOf);
            y13Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            ld0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                ld0Var.h(-31392, -2796986);
            } else if (i == 6) {
                ld0Var.h(-10703110, -12481584);
            } else {
                ld0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(np0.h() * prepaidGiveaway.quantity);
            y13Var.c = valueOf2;
            y13Var.e = y13Var.b.measureText(valueOf2);
            y13Var.invalidateSelf();
        }
        this.b.i(y13Var);
    }
}

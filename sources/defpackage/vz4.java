package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;
public final class vz4 extends xdc {
    public final iz2 c0;
    public TL_stories.PrepaidGiveaway d0;

    public vz4(Context context) {
        super(context, 0, 0, false);
        this.c0 = new iz2(context);
    }

    public TL_stories.PrepaidGiveaway getPrepaidGiveaway() {
        return this.d0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float L;
        int i;
        if (this.T) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(70.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
    }

    public void setImage(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        this.d0 = prepaidGiveaway;
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        iz2 iz2Var = this.c0;
        rc0 rc0Var = this.F;
        if (z) {
            rc0Var.f(26);
            String valueOf = String.valueOf(((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars / 500);
            iz2Var.c = valueOf;
            iz2Var.e = iz2Var.b.measureText(valueOf);
            iz2Var.invalidateSelf();
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            rc0Var.f(16);
            int i = ((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months;
            if (i == 12) {
                rc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                rc0Var.h(-10703110, -12481584);
            } else {
                rc0Var.h(-6631068, -11945404);
            }
            String valueOf2 = String.valueOf(oo0.h() * prepaidGiveaway.quantity);
            iz2Var.c = valueOf2;
            iz2Var.e = iz2Var.b.measureText(valueOf2);
            iz2Var.invalidateSelf();
        }
        this.b.i(iz2Var);
    }
}

package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vx1 extends n02 {
    public final ChatActivityEnterView J;

    public vx1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.J = chatActivityEnterView;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ChatActivityEnterView chatActivityEnterView = this.J;
        Paint paint = chatActivityEnterView.I2;
        float[] fArr = chatActivityEnterView.f7;
        float[] fArr2 = chatActivityEnterView.e7;
        float f2 = ChatActivityEnterView.s9;
        if (chatActivityEnterView.t0()) {
            if (chatActivityEnterView.d7 == null) {
                ic9 ic9Var = new ic9(2131623977, nm.M(28.0f), nm.M(28.0f), false, null);
                chatActivityEnterView.d7 = ic9Var;
                ic9Var.F(true);
                chatActivityEnterView.d7.q0 = false;
                int M0 = chatActivityEnterView.M0(yle.Pf);
                ic9 ic9Var2 = chatActivityEnterView.d7;
                ic9Var2.d0 = true;
                ic9Var2.M(M0, "Cup Grey");
                chatActivityEnterView.d7.M(M0, "Box_Grey 2");
                chatActivityEnterView.d7.M(M0, "Box Grey");
                chatActivityEnterView.d7.j();
                chatActivityEnterView.d7.N(this);
                chatActivityEnterView.d7.P(true, 0.0f);
            }
            ic9 ic9Var3 = chatActivityEnterView.d7;
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float f3 = 1.0f;
            if (getScaleX() != 0.0f) {
                f = getScaleX();
            } else {
                f = 1.0f;
            }
            if (getScaleY() != 0.0f) {
                f3 = getScaleY();
            }
            if (chatActivityEnterView.n0(chatActivityEnterView.d2, fArr2) && chatActivityEnterView.n0(this, fArr)) {
                width = oq1.x(fArr2[0], fArr[0], f, width);
            }
            float M = nm.M(14.0f) / f;
            float M2 = nm.M(14.0f) / f3;
            ic9Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
            ic9Var3.draw(canvas);
            return;
        }
        super.onDraw(canvas);
        if (getTag() != null && chatActivityEnterView.h2 != null && !chatActivityEnterView.a1 && !this.x && !zz6.e0(chatActivityEnterView.U).y0[0].isEmpty() && paint != null) {
            canvas.drawCircle(nm.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - nm.M(8.0f), nm.M(5.0f), paint);
        }
    }
}

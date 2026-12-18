package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xy1 extends r12 {
    public final ChatActivityEnterView J;

    public xy1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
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
        float f2 = ChatActivityEnterView.j9;
        if (chatActivityEnterView.r0()) {
            if (chatActivityEnterView.d7 == null) {
                bi9 bi9Var = new bi9(2131623977, cm.M(28.0f), cm.M(28.0f), false, null);
                chatActivityEnterView.d7 = bi9Var;
                bi9Var.F(true);
                chatActivityEnterView.d7.q0 = false;
                int L0 = chatActivityEnterView.L0(j6c.Pf);
                bi9 bi9Var2 = chatActivityEnterView.d7;
                bi9Var2.d0 = true;
                bi9Var2.M(L0, "Cup Grey");
                chatActivityEnterView.d7.M(L0, "Box_Grey 2");
                chatActivityEnterView.d7.M(L0, "Box Grey");
                chatActivityEnterView.d7.j();
                chatActivityEnterView.d7.N(this);
                chatActivityEnterView.d7.P(true, 0.0f);
            }
            bi9 bi9Var3 = chatActivityEnterView.d7;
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
            if (chatActivityEnterView.l0(chatActivityEnterView.d2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
                width = fr1.x(fArr2[0], fArr[0], f, width);
            }
            float M = cm.M(14.0f) / f;
            float M2 = cm.M(14.0f) / f3;
            bi9Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
            bi9Var3.draw(canvas);
            return;
        }
        super.onDraw(canvas);
        if (getTag() != null && chatActivityEnterView.h2 != null && !chatActivityEnterView.a1 && !this.x && !l47.d0(chatActivityEnterView.U).y0[0].isEmpty() && paint != null) {
            canvas.drawCircle(cm.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - cm.M(8.0f), cm.M(5.0f), paint);
        }
    }
}

package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wx1 extends k02 {
    public final ChatActivityEnterView G;

    public wx1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.g7;
        float[] fArr2 = chatActivityEnterView.f7;
        int i = ChatActivityEnterView.Y7;
        if (chatActivityEnterView.r0()) {
            if (chatActivityEnterView.e7 == null) {
                l79 l79Var = new l79(2131623977, pl.M(28.0f), pl.M(28.0f), false, null);
                chatActivityEnterView.e7 = l79Var;
                l79Var.F(true);
                chatActivityEnterView.e7.p0 = false;
                int I0 = chatActivityEnterView.I0(wtb.Vf);
                l79 l79Var2 = chatActivityEnterView.e7;
                l79Var2.a0 = true;
                l79Var2.M(I0, "Cup Grey");
                chatActivityEnterView.e7.M(I0, "Box_Grey 2");
                chatActivityEnterView.e7.M(I0, "Box Grey");
                chatActivityEnterView.e7.j();
                chatActivityEnterView.e7.N(this);
                chatActivityEnterView.e7.P(true, 0.0f);
            }
            l79 l79Var3 = chatActivityEnterView.e7;
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float f2 = 1.0f;
            if (getScaleX() != 0.0f) {
                f = getScaleX();
            } else {
                f = 1.0f;
            }
            if (getScaleY() != 0.0f) {
                f2 = getScaleY();
            }
            if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
                width = dq1.z(fArr2[0], fArr[0], f, width);
            }
            float M = pl.M(14.0f) / f;
            float M2 = pl.M(14.0f) / f2;
            l79Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
            l79Var3.draw(canvas);
            return;
        }
        super.onDraw(canvas);
        if (getTag() != null && chatActivityEnterView.e2 != null && !chatActivityEnterView.X0 && !this.x && !iw6.d0(chatActivityEnterView.R).v0[0].isEmpty() && paint != null) {
            canvas.drawCircle(pl.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - pl.M(8.0f), pl.M(5.0f), paint);
        }
    }
}

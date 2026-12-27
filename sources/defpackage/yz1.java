package defpackage;

import android.content.Context;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yz1 extends ImageView {
    public float a;
    public final ChatActivityEnterView b;

    public yz1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.b = chatActivityEnterView;
    }

    @Override
    public final float getTranslationX() {
        return this.a;
    }

    @Override
    public final void setTranslationX(float f) {
        float f2;
        float alpha;
        this.a = f;
        float f3 = -44.0f;
        float M = an.M(-44.0f) + this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f4 = M + chatActivityEnterView.H + chatActivityEnterView.y;
        qz1 qz1Var = chatActivityEnterView.C2;
        float f5 = 0.0f;
        if (qz1Var != null && qz1Var.getVisibility() == 0) {
            f2 = -44.0f;
        } else {
            f2 = 0.0f;
        }
        float M2 = an.M(f2);
        qz1 qz1Var2 = chatActivityEnterView.C2;
        if (qz1Var2 == null) {
            alpha = 0.0f;
        } else {
            alpha = qz1Var2.getAlpha();
        }
        float f6 = (M2 * alpha) + f4;
        qz1 qz1Var3 = chatActivityEnterView.p2;
        if (qz1Var3 == null || qz1Var3.getVisibility() != 0) {
            f3 = 0.0f;
        }
        float M3 = an.M(f3);
        qz1 qz1Var4 = chatActivityEnterView.p2;
        if (qz1Var4 != null) {
            f5 = qz1Var4.getAlpha();
        }
        super.setTranslationX((M3 * f5) + f6);
    }
}

package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class x89 extends ViewOutlineProvider {
    public final byte a;
    public final y89 b;

    public x89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(y89Var.n - translationX), Math.round(y89Var.r - translationY), Math.round(y89Var.s - translationX), Math.round(y89Var.w - translationY), y89Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = y89Var.c0;
                outline.setRoundRect(y89Var.b0, i, view.getWidth() - y89Var.b0, view.getHeight() - y89Var.d0, ((height - i) - y89Var.d0) / 2.0f);
                return;
        }
    }
}

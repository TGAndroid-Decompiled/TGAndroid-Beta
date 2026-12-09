package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class z79 extends ViewOutlineProvider {
    public final byte a;
    public final a89 b;

    public z79(a89 a89Var, byte b) {
        this.a = b;
        this.b = a89Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        a89 a89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(a89Var.n - translationX), Math.round(a89Var.r - translationY), Math.round(a89Var.s - translationX), Math.round(a89Var.w - translationY), a89Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = a89Var.c0;
                outline.setRoundRect(a89Var.b0, i, view.getWidth() - a89Var.b0, view.getHeight() - a89Var.d0, ((height - i) - a89Var.d0) / 2.0f);
                return;
        }
    }
}

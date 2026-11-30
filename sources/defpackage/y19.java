package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class y19 extends ViewOutlineProvider {
    public final byte a;
    public final z19 b;

    public y19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(z19Var.n - translationX), Math.round(z19Var.r - translationY), Math.round(z19Var.s - translationX), Math.round(z19Var.w - translationY), z19Var.x);
                return;
            default:
                int height = view.getHeight();
                int i = z19Var.c0;
                outline.setRoundRect(z19Var.b0, i, view.getWidth() - z19Var.b0, view.getHeight() - z19Var.d0, ((height - i) - z19Var.d0) / 2.0f);
                return;
        }
    }
}

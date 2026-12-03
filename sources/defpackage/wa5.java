package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class wa5 extends mc9 {
    public final fd5 f3;

    public wa5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = fd5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kd5 kd5Var = (kd5) view;
        fd5 fd5Var = this.f3;
        nc5 nc5Var = fd5Var.F1;
        ab5 ab5Var = fd5Var.P3;
        if (ab5Var.r == null && !fd5Var.z4.k()) {
            kd5Var.setAlpha(1.0f);
            kd5Var.setTranslationX(0.0f);
            kd5Var.setTranslationY(0.0f);
        }
        wa5 wa5Var = fd5Var.a4;
        kd5Var.getClass();
        wa5Var.getClass();
        if (RecyclerView.S(kd5Var) == -1 && kd5Var.getRenderer() != null) {
            return true;
        }
        if (kd5Var.getTranslationY() != 0.0f && kd5Var.getRenderer() != null && kd5Var.getRenderer().c != null) {
            float top = nc5Var.getTop() - getTop();
            float measuredHeight = nc5Var.getMeasuredHeight() + top;
            float f = ab5Var.c;
            canvas.save();
            float f2 = 1.0f - f;
            canvas.clipRect(0.0f, top * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight * f2));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }
}

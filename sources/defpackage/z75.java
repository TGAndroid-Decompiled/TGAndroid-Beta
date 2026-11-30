package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class z75 extends l99 {
    public final ha5 f3;

    public z75(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = ha5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ma5 ma5Var = (ma5) view;
        ha5 ha5Var = this.f3;
        q95 q95Var = ha5Var.J1;
        d85 d85Var = ha5Var.T3;
        if (d85Var.r == null && !ha5Var.D4.k()) {
            ma5Var.setAlpha(1.0f);
            ma5Var.setTranslationX(0.0f);
            ma5Var.setTranslationY(0.0f);
        }
        z75 z75Var = ha5Var.e4;
        ma5Var.getClass();
        z75Var.getClass();
        if (RecyclerView.S(ma5Var) == -1 && ma5Var.getRenderer() != null) {
            return true;
        }
        if (ma5Var.getTranslationY() != 0.0f && ma5Var.getRenderer() != null && ma5Var.getRenderer().c != null) {
            float top = q95Var.getTop() - getTop();
            float measuredHeight = q95Var.getMeasuredHeight() + top;
            float f = d85Var.c;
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

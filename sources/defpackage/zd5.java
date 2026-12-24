package defpackage;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.LaunchActivity;
public final class zd5 extends bi9 {
    public final jg5 f3;

    public zd5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.f3 = jg5Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        og5 og5Var = (og5) view;
        jg5 jg5Var = this.f3;
        rf5 rf5Var = jg5Var.F1;
        de5 de5Var = jg5Var.P3;
        if (de5Var.r == null && !jg5Var.z4.k()) {
            og5Var.setAlpha(1.0f);
            og5Var.setTranslationX(0.0f);
            og5Var.setTranslationY(0.0f);
        }
        zd5 zd5Var = jg5Var.a4;
        og5Var.getClass();
        zd5Var.getClass();
        if (RecyclerView.U(og5Var) == -1 && og5Var.getRenderer() != null) {
            return true;
        }
        if (og5Var.getTranslationY() != 0.0f && og5Var.getRenderer() != null && og5Var.getRenderer().c != null) {
            float top = rf5Var.getTop() - getTop();
            float measuredHeight = rf5Var.getMeasuredHeight() + top;
            float f = de5Var.c;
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

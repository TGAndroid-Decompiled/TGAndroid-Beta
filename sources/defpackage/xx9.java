package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class xx9 extends ViewOutlineProvider {
    public final hy9 a;

    public xx9(hy9 hy9Var) {
        this.a = hy9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * ul.M(12.0f));
    }
}

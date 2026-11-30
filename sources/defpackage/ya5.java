package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class ya5 extends ua5 {
    public final bb5 h;

    public ya5(bb5 bb5Var) {
        this.h = bb5Var;
        this.e = -1;
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ta5 ta5Var = new ta5(viewGroup.getContext());
        ta5Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        sa5 sa5Var = new sa5(ta5Var);
        bb5 bb5Var = this.h;
        View view = bb5Var.X0;
        RenderNode renderNode = bb5Var.V0;
        float f = bb5Var.W0;
        ta5 ta5Var2 = sa5Var.v;
        ta5Var2.H = view;
        ta5Var2.F = renderNode;
        ta5Var2.G = f;
        ta5Var2.setDelegate(bb5Var.Z0);
        return sa5Var;
    }
}

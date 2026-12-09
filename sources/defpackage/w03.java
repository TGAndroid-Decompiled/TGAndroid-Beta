package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class w03 extends sf9 {
    public final q65 a = new q65(2);
    public final iwb b;
    public final y03 c;

    public w03(y03 y03Var, iwb iwbVar) {
        this.c = y03Var;
        this.b = iwbVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        y03 y03Var = this.c;
        int max = Math.max(0, bm.M(80.0f) + ((int) y03Var.X1.getTranslationY()) + ((int) y03Var.O1.f));
        int w0 = nwb.w0(nwb.h5, this.b);
        q65 q65Var = this.a;
        q65Var.b(w0);
        q65Var.setBounds(0, max, recyclerView.getWidth(), bm.M(8.0f) + max);
        q65Var.draw(canvas);
        y03Var.T0();
        y03Var.U0();
    }
}

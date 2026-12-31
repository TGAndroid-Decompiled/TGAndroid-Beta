package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class xy2 extends bc9 {
    public final f65 a = new f65(2);
    public final wue b;
    public final zy2 c;

    public xy2(zy2 zy2Var, wue wueVar) {
        this.c = zy2Var;
        this.b = wueVar;
    }

    @Override
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        zy2 zy2Var = this.c;
        int max = Math.max(0, pm.M(80.0f) + ((int) zy2Var.a2.getTranslationY()) + ((int) zy2Var.R1.f));
        int u0 = ave.u0(ave.b5, this.b);
        f65 f65Var = this.a;
        f65Var.b(u0);
        f65Var.setBounds(0, max, recyclerView.getWidth(), pm.M(8.0f) + max);
        f65Var.draw(canvas);
        zy2Var.U0();
        zy2Var.V0();
    }
}

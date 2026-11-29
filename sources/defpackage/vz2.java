package defpackage;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
public final class vz2 extends ga9 {
    public final f35 a = new f35(2);
    public final wqb b;
    public final xz2 c;

    public vz2(xz2 xz2Var, wqb wqbVar) {
        this.c = xz2Var;
        this.b = wqbVar;
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        xz2 xz2Var = this.c;
        int max = Math.max(0, hm.L(80.0f) + ((int) xz2Var.b2.getTranslationY()) + ((int) xz2Var.S1.f));
        int v0 = brb.v0(brb.h5, this.b);
        f35 f35Var = this.a;
        f35Var.b(v0);
        f35Var.setBounds(0, max, recyclerView.getWidth(), hm.L(8.0f) + max);
        f35Var.draw(canvas);
        xz2Var.Z0();
        xz2Var.a1();
    }
}

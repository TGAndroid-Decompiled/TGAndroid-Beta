package defpackage;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class vw8 extends nw8 {
    public final ug7 b;
    public final RadialProgress2 c;

    public vw8(ug7 ug7Var) {
        this.b = ug7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document F0 = ug7Var.F0();
        if (ug7.b3(F0)) {
            TLRPC.PhotoSize x = kj4.x(F0.thumbs, cm.M(22.0f), true, null, false);
            radialProgress2.i(kj4.x(F0.thumbs, cm.M(44.0f), true, x, true), x, F0, ug7Var);
        } else {
            String t0 = ug7.t0(F0, true);
            if (!TextUtils.isEmpty(t0)) {
                radialProgress2.g(t0);
            } else {
                radialProgress2.h(null, null, null);
            }
        }
        radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.l(view);
        radialProgress2.d();
        radialProgress2.setIcon(0, false, false);
    }

    @Override
    public final void b() {
        super.b();
        this.c.e();
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.o(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}

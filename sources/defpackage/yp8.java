package defpackage;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class yp8 extends qp8 {
    public final xa7 b;
    public final RadialProgress2 c;

    public yp8(xa7 xa7Var) {
        this.b = xa7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document F0 = xa7Var.F0();
        if (xa7.Y2(F0)) {
            TLRPC.PhotoSize x = uf4.x(F0.thumbs, bm.M(22.0f), true, null, false);
            radialProgress2.i(uf4.x(F0.thumbs, bm.M(44.0f), true, x, true), x, F0, xa7Var);
        } else {
            String t0 = xa7.t0(F0, true);
            if (!TextUtils.isEmpty(t0)) {
                radialProgress2.g(t0);
            } else {
                radialProgress2.h(null, null, null);
            }
        }
        radialProgress2.f(vxb.Te, vxb.Ue, vxb.fd, vxb.gd);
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

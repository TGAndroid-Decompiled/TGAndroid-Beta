package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class wx9 implements mz9 {
    public final nc7 a;
    public final mm0 b;
    public final ky9 c;

    public wx9(ky9 ky9Var, nc7 nc7Var, mm0 mm0Var) {
        this.c = ky9Var;
        this.a = nc7Var;
        this.b = mm0Var;
    }

    @Override
    public final void a() {
        nc7 nc7Var = this.a;
        nc7Var.a = (byte) 3;
        ky9 ky9Var = this.c;
        ky9Var.l4.remove(nc7Var);
        ky9Var.y4(this.b, nc7Var);
        ky9Var.t3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            nc7 nc7Var = this.a;
            nc7Var.j = i;
            nc7Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof hz9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        nc7 nc7Var = this.a;
        nc7Var.g = photo;
        nc7Var.a = (byte) 2;
        TLRPC.PhotoSize x = kj4.x(photo.sizes, cm.a1(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            nc7Var.j = i;
            nc7Var.k = i2;
        }
        mm0 mm0Var = this.b;
        TL_iv.PageBlock Q3 = ky9.Q3(mm0Var, nc7Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        ky9 ky9Var = this.c;
        ky9Var.l4.remove(nc7Var);
        ky9Var.v4(mm0Var);
        ky9Var.t3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        nc7 nc7Var = this.a;
        nc7Var.h = document;
        nc7Var.a = (byte) 2;
        mm0 mm0Var = this.b;
        TL_iv.PageBlock Q3 = ky9.Q3(mm0Var, nc7Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        ky9 ky9Var = this.c;
        ky9Var.l4.remove(nc7Var);
        ky9Var.v4(mm0Var);
        ky9Var.t3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mm0 mm0Var = this.b;
        ky9 ky9Var = this.c;
        View J1 = ky9Var.J1(mm0Var);
        if (J1 instanceof hz9) {
            J1.requestLayout();
            J1.invalidate();
        }
        ky9Var.t3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}

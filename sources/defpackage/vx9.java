package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class vx9 implements mz9 {
    public final nc7 a;
    public final mm0 b;
    public final ky9 c;

    public vx9(ky9 ky9Var, nc7 nc7Var, mm0 mm0Var) {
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
        ArrayList arrayList = ky9Var.x3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            ky9Var.k3.O(true);
        }
        ky9Var.t3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        nc7 nc7Var = this.a;
        nc7Var.h = document;
        nc7Var.i = document;
        nc7Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        ky9 ky9Var = this.c;
        ky9Var.l4.remove(nc7Var);
        ky9Var.k3.O(false);
        ky9Var.t3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        mm0 mm0Var = this.b;
        ky9 ky9Var = this.c;
        View J1 = ky9Var.J1(mm0Var);
        if (J1 instanceof tu9) {
            ((tu9) J1).o(false);
            J1.invalidate();
        }
        ky9Var.t3.onContentChanged();
    }

    @Override
    public final void c(TLRPC.Photo photo) {
    }

    @Override
    public final void d(TLRPC.Document document) {
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void b(int i, int i2) {
    }
}

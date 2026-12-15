package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class yq9 implements os9 {
    public final x67 a;
    public final wl0 b;
    public final mr9 c;

    public yq9(mr9 mr9Var, x67 x67Var, wl0 wl0Var) {
        this.c = mr9Var;
        this.a = x67Var;
        this.b = wl0Var;
    }

    @Override
    public final void a() {
        x67 x67Var = this.a;
        x67Var.a = (byte) 3;
        mr9 mr9Var = this.c;
        mr9Var.i4.remove(x67Var);
        ArrayList arrayList = mr9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            mr9Var.h3.O(true);
        }
        mr9Var.q3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        x67 x67Var = this.a;
        x67Var.h = document;
        x67Var.i = document;
        x67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        mr9 mr9Var = this.c;
        mr9Var.i4.remove(x67Var);
        mr9Var.h3.O(false);
        mr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        mr9 mr9Var = this.c;
        View J1 = mr9Var.J1(wl0Var);
        if (J1 instanceof vn9) {
            ((vn9) J1).o(false);
            J1.invalidate();
        }
        mr9Var.q3.onContentChanged();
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

package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class wq9 implements ms9 {
    public final v67 a;
    public final wl0 b;
    public final kr9 c;

    public wq9(kr9 kr9Var, v67 v67Var, wl0 wl0Var) {
        this.c = kr9Var;
        this.a = v67Var;
        this.b = wl0Var;
    }

    @Override
    public final void a() {
        v67 v67Var = this.a;
        v67Var.a = (byte) 3;
        kr9 kr9Var = this.c;
        kr9Var.i4.remove(v67Var);
        ArrayList arrayList = kr9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            kr9Var.h3.O(true);
        }
        kr9Var.q3.onContentChanged();
    }

    @Override
    public final void f(TLRPC.Document document) {
        v67 v67Var = this.a;
        v67Var.h = document;
        v67Var.i = document;
        v67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        kr9 kr9Var = this.c;
        kr9Var.i4.remove(v67Var);
        kr9Var.h3.O(false);
        kr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        kr9 kr9Var = this.c;
        View J1 = kr9Var.J1(wl0Var);
        if (J1 instanceof tn9) {
            ((tn9) J1).o(false);
            J1.invalidate();
        }
        kr9Var.q3.onContentChanged();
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

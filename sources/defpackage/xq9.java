package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class xq9 implements os9 {
    public final x67 a;
    public final wl0 b;
    public final String c;
    public final mr9 d;

    public xq9(mr9 mr9Var, x67 x67Var, wl0 wl0Var, String str) {
        this.d = mr9Var;
        this.a = x67Var;
        this.b = wl0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        x67 x67Var = this.a;
        x67Var.a = (byte) 3;
        mr9 mr9Var = this.d;
        mr9Var.i4.remove(x67Var);
        mr9Var.u3.remove(this.b);
        mr9Var.h3.O(true);
        mr9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        mr9 mr9Var = this.d;
        xf4.H(mr9Var.o3).g0(str, document);
        x67 x67Var = this.a;
        x67Var.h = document;
        x67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        mr9Var.i4.remove(x67Var);
        mr9Var.h3.O(false);
        mr9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        mr9 mr9Var = this.d;
        View J1 = mr9Var.J1(wl0Var);
        if (J1 instanceof uo9) {
            uo9 uo9Var = (uo9) J1;
            uo9Var.g(uo9Var.h());
            uo9Var.l();
            uo9Var.n(false);
            uo9Var.requestLayout();
            uo9Var.invalidate();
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
    public final void f(TLRPC.Document document) {
    }

    @Override
    public final void b(int i, int i2) {
    }
}

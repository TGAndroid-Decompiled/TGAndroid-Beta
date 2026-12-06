package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class zo9 implements qq9 {
    public final e57 a;
    public final ql0 b;
    public final String c;
    public final op9 d;

    public zo9(op9 op9Var, e57 e57Var, ql0 ql0Var, String str) {
        this.d = op9Var;
        this.a = e57Var;
        this.b = ql0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        e57 e57Var = this.a;
        e57Var.a = (byte) 3;
        op9 op9Var = this.d;
        op9Var.i4.remove(e57Var);
        op9Var.u3.remove(this.b);
        op9Var.h3.O(true);
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        op9 op9Var = this.d;
        df4.H(op9Var.o3).g0(str, document);
        e57 e57Var = this.a;
        e57Var.h = document;
        e57Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        op9Var.i4.remove(e57Var);
        op9Var.h3.O(false);
        op9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        ql0 ql0Var = this.b;
        op9 op9Var = this.d;
        View J1 = op9Var.J1(ql0Var);
        if (J1 instanceof ym9) {
            ym9 ym9Var = (ym9) J1;
            ym9Var.g(ym9Var.i());
            ym9Var.l();
            ym9Var.n(false);
            ym9Var.requestLayout();
            ym9Var.invalidate();
        }
        op9Var.q3.onContentChanged();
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

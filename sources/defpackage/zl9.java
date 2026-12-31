package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class zl9 implements qn9 {
    public final f47 a;
    public final hm0 b;
    public final String c;
    public final om9 d;

    public zl9(om9 om9Var, f47 f47Var, hm0 hm0Var, String str) {
        this.d = om9Var;
        this.a = f47Var;
        this.b = hm0Var;
        this.c = str;
    }

    @Override
    public final void a() {
        f47 f47Var = this.a;
        f47Var.a = (byte) 3;
        om9 om9Var = this.d;
        om9Var.k4.remove(f47Var);
        om9Var.w3.remove(this.b);
        om9Var.j3.O(true);
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        om9 om9Var = this.d;
        le4.I(om9Var.q3).h0(str, document);
        f47 f47Var = this.a;
        f47Var.h = document;
        f47Var.a = (byte) 2;
        wjc wjcVar = this.b.b;
        if (wjcVar instanceof okc) {
            ((okc) wjcVar).document_id = document.id;
        }
        om9Var.k4.remove(f47Var);
        om9Var.j3.O(false);
        om9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        hm0 hm0Var = this.b;
        om9 om9Var = this.d;
        View L1 = om9Var.L1(hm0Var);
        if (L1 instanceof bk9) {
            bk9 bk9Var = (bk9) L1;
            bk9Var.h(bk9Var.j());
            bk9Var.l();
            bk9Var.n(false);
            bk9Var.requestLayout();
            bk9Var.invalidate();
        }
        om9Var.s3.onContentChanged();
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

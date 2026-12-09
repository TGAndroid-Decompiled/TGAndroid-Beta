package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class wp9 implements lr9 {
    public final i67 a;
    public final vl0 b;
    public final jq9 c;

    public wp9(jq9 jq9Var, i67 i67Var, vl0 vl0Var) {
        this.c = jq9Var;
        this.a = i67Var;
        this.b = vl0Var;
    }

    @Override
    public final void a() {
        i67 i67Var = this.a;
        i67Var.a = (byte) 3;
        jq9 jq9Var = this.c;
        jq9Var.i4.remove(i67Var);
        jq9Var.y4(this.b, i67Var);
        jq9Var.q3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            i67 i67Var = this.a;
            i67Var.j = i;
            i67Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof gr9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        i67 i67Var = this.a;
        i67Var.g = photo;
        i67Var.a = (byte) 2;
        TLRPC.PhotoSize x = hf4.x(photo.sizes, bm.a1(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            i67Var.j = i;
            i67Var.k = i2;
        }
        vl0 vl0Var = this.b;
        TL_iv.PageBlock Q3 = jq9.Q3(vl0Var, i67Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        jq9 jq9Var = this.c;
        jq9Var.i4.remove(i67Var);
        jq9Var.v4(vl0Var);
        jq9Var.q3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        i67 i67Var = this.a;
        i67Var.h = document;
        i67Var.a = (byte) 2;
        vl0 vl0Var = this.b;
        TL_iv.PageBlock Q3 = jq9.Q3(vl0Var, i67Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        jq9 jq9Var = this.c;
        jq9Var.i4.remove(i67Var);
        jq9Var.v4(vl0Var);
        jq9Var.q3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        vl0 vl0Var = this.b;
        jq9 jq9Var = this.c;
        View J1 = jq9Var.J1(vl0Var);
        if (J1 instanceof gr9) {
            J1.requestLayout();
            J1.invalidate();
        }
        jq9Var.q3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}

package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class zp9 implements pr9 {
    public final v67 a;
    public final nm0 b;
    public final mq9 c;

    public zp9(mq9 mq9Var, v67 v67Var, nm0 nm0Var) {
        this.c = mq9Var;
        this.a = v67Var;
        this.b = nm0Var;
    }

    @Override
    public final void a() {
        v67 v67Var = this.a;
        v67Var.a = (byte) 3;
        mq9 mq9Var = this.c;
        mq9Var.k4.remove(v67Var);
        mq9Var.A4(this.b, v67Var);
        mq9Var.s3.onContentChanged();
    }

    @Override
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            v67 v67Var = this.a;
            v67Var.j = i;
            v67Var.k = i2;
        }
        View L1 = this.c.L1(this.b);
        if (L1 instanceof jr9) {
            L1.requestLayout();
            L1.invalidate();
        }
    }

    @Override
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        v67 v67Var = this.a;
        v67Var.g = photo;
        v67Var.a = (byte) 2;
        TLRPC.PhotoSize y = og4.y(photo.sizes, nm.b1(false), false, null, false);
        if (y != null && (i = y.w) > 0 && (i2 = y.h) > 0) {
            v67Var.j = i;
            v67Var.k = i2;
        }
        nm0 nm0Var = this.b;
        TL_iv.PageBlock S3 = mq9.S3(nm0Var, v67Var);
        if (S3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) S3).photo_id = photo.id;
        }
        mq9 mq9Var = this.c;
        mq9Var.k4.remove(v67Var);
        mq9Var.x4(nm0Var);
        mq9Var.s3.onContentChanged();
    }

    @Override
    public final void d(TLRPC.Document document) {
        v67 v67Var = this.a;
        v67Var.h = document;
        v67Var.a = (byte) 2;
        nm0 nm0Var = this.b;
        TL_iv.PageBlock S3 = mq9.S3(nm0Var, v67Var);
        if (S3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) S3).video_id = document.id;
        }
        mq9 mq9Var = this.c;
        mq9Var.k4.remove(v67Var);
        mq9Var.x4(nm0Var);
        mq9Var.s3.onContentChanged();
    }

    @Override
    public final void g(float f) {
        this.a.f = f;
        nm0 nm0Var = this.b;
        mq9 mq9Var = this.c;
        View L1 = mq9Var.L1(nm0Var);
        if (L1 instanceof jr9) {
            L1.requestLayout();
            L1.invalidate();
        }
        mq9Var.s3.onContentChanged();
    }

    @Override
    public final void e(TLRPC.Document document) {
    }

    @Override
    public final void f(TLRPC.Document document) {
    }
}

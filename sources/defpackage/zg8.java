package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class zg8 implements xw2 {
    public final String a;
    public final bmf b;
    public final ds6 c;
    public final boolean d;
    public final int e;
    public final int f;
    public final boolean h;
    public final PhotoViewer n;

    public zg8(PhotoViewer photoViewer, String str, bmf bmfVar, ds6 ds6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = bmfVar;
        this.c = ds6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override
    public final void B1(CharSequence charSequence, String str, mw1 mw1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.s0(), this.c.c, mw1Var, null);
    }

    @Override
    public final boolean D0() {
        return false;
    }

    @Override
    public final void E(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.s0(), this.c.c, null, photoViewer.L7);
    }

    @Override
    public final boolean H0(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean I() {
        return true;
    }

    @Override
    public final void J0(rzc rzcVar, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, false, 0L, rzcVar, photoViewer.H7, photoViewer.s0(), this.c.c, null, null);
    }

    @Override
    public final String V0(boolean z) {
        return null;
    }

    @Override
    public final boolean V1(TLRPC.Document document) {
        return false;
    }

    @Override
    public final void W1(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.K7 = true;
        c();
        photoViewer.r5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.s0(), this.c.c, null, null);
    }

    @Override
    public final long a() {
        return this.n.G5;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final Boolean b2(TLRPC.Document document) {
        return null;
    }

    public final void c() {
        zw2 e = zw2.e();
        ImageReceiver imageReceiver = e.A;
        ds6 ds6Var = this.c;
        if (ds6Var.c != null) {
            try {
                new File(ds6Var.c).delete();
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
            ds6Var.c = null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        imageReceiver.setAlpha(1.0f);
        imageReceiver.g0(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        imageReceiver.g(canvas);
        if (e.C != null) {
            canvas.save();
            canvas.scale(createBitmap.getWidth() / e.C.getWidth(), createBitmap.getHeight() / e.C.getHeight());
            e.C.setAlpha(1.0f);
            Path path = new Path();
            path.rewind();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = sq5.W(createBitmap, photoViewer.d0(), 512.0f, 512.0f, 83);
        le4.I(photoViewer.X);
        ds6Var.c = le4.M(W, null, true, true).toString();
    }

    @Override
    public final boolean c1() {
        return false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean e2() {
        return true;
    }

    @Override
    public final hgc f() {
        return null;
    }

    @Override
    public final wx5 f1(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public final boolean h0() {
        ki8 ki8Var;
        iqb iqbVar;
        PhotoViewer photoViewer = this.n;
        wu1 wu1Var = photoViewer.n4;
        if ((wu1Var == null || (iqbVar = wu1Var.e) == null || gd2.t(iqbVar)) && (ki8Var = photoViewer.d) != null) {
            if (!ki8Var.Q() || photoViewer.n4 != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean j(TLRPC.Document document) {
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final toc n() {
        return null;
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final boolean p1() {
        if (this.n.H7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final void t0(String str) {
        PhotoViewer photoViewer = this.n;
        ki8 ki8Var = photoViewer.d;
        if (ki8Var != null) {
            boolean Q = ki8Var.Q();
            ds6 ds6Var = this.c;
            if (Q) {
                if (photoViewer.n4 == null) {
                    return;
                }
                photoViewer.K7 = true;
                c();
                photoViewer.r5.p(this.a, this.b, str, null, false, photoViewer.n4.a(), null, null, photoViewer.s0(), ds6Var.c, null, null);
                return;
            }
            photoViewer.K7 = true;
            c();
            ds6Var.h = this.a;
            photoViewer.d.L(photoViewer.R4, this.b, this.d, this.e, this.f, this.h);
            ws7.f(zhf.w0).m(ws7.y3, Boolean.TRUE);
        }
    }

    @Override
    public final boolean v(int i) {
        return false;
    }

    @Override
    public final z77 y0() {
        return null;
    }

    @Override
    public final boolean z0() {
        if (this.n.L7 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void O1() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void C0(TLRPC.Document document) {
    }

    @Override
    public final void F(TLRPC.Document document) {
    }

    @Override
    public final void L(TLRPC.Document document) {
    }

    @Override
    public final void T0(TLRPC.Document document) {
    }

    @Override
    public final void b1(TLRPC.Document document) {
    }

    @Override
    public final void g0(TLRPC.Document document) {
    }

    @Override
    public final void k1(bba bbaVar) {
    }

    @Override
    public final void o1(Object obj, Object obj2) {
    }

    @Override
    public final void z(q6c q6cVar, boolean z) {
    }

    @Override
    public final void o0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void y(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}

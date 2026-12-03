package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class z05 extends Drawable {
    public static g15 F = new g15();
    public Integer A;
    public long B;
    public Bitmap C;
    public Paint D;
    public int E;
    public final ViewGroup a;
    public final stb b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final y05 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final um s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public z05(ViewGroup viewGroup, stb stbVar, boolean z) {
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new RectF();
        this.f = new Path();
        this.k = new Matrix();
        this.o = new Path();
        this.p = new Matrix();
        Paint paint3 = new Paint(1);
        this.r = paint3;
        this.s = new um(new vl4(this, (byte) 19), 320L, k63.h);
        this.t = pl.M(11.0f);
        this.w = true;
        this.x = false;
        int i = wtb.d6;
        this.z = i;
        this.a = viewGroup;
        this.b = stbVar;
        y05 y05Var = new y05(this, viewGroup, pl.M(28.0f));
        this.l = y05Var;
        viewGroup.addOnAttachStateChangeListener(new fd(this, (byte) 10));
        if (viewGroup.isAttachedToWindow()) {
            y05Var.a();
        }
        this.g = z;
        int v0 = wtb.v0(i, stbVar);
        this.y = v0;
        paint.setColor(v0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int i;
        if (z) {
            i = wtb.v0(wtb.a6, this.b);
        } else {
            i = 0;
        }
        if (this.u == z && (!z || this.v == i)) {
            return;
        }
        this.u = z;
        Paint paint = this.c;
        if (z) {
            this.v = i;
            paint.setShadowLayer(pl.M(1.66f), 0.0f, pl.M(0.33f), i);
            return;
        }
        paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public final void b(android.graphics.Canvas r33, float r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z05.b(android.graphics.Canvas, float):void");
    }

    public final void c() {
        this.a.invalidate();
        if (getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final void d(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (this.h != stargiftattributebackdrop) {
            this.j = null;
        }
        this.h = stargiftattributebackdrop;
        c();
    }

    @Override
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.B = 0L;
        y05 y05Var = this.l;
        if (stargiftattributepattern == null) {
            y05Var.g(null, false);
            return;
        }
        y05Var.i(stargiftattributepattern.document, false);
        TLRPC.Document document = stargiftattributepattern.document;
        if (document != null) {
            this.B = document.id;
        }
    }

    public final void f(boolean z, boolean z2) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (!z2) {
            this.s.a(z);
        }
        c();
    }

    public final void g(int[] iArr) {
        if (this.m == iArr) {
            return;
        }
        this.m = iArr;
        this.n = null;
        c();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final boolean getPadding(Rect rect) {
        rect.set(pl.M(3.33f), pl.M(4.0f), pl.M(3.33f), pl.M(4.0f));
        return true;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

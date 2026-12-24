package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wib {
    public static CharSequence[] y;
    public int a;
    public Long b;
    public Integer c;
    public Integer d;
    public boolean e;
    public TLRPC.Document g;
    public SpannableStringBuilder k;
    public String l;
    public boolean m;
    public dxb n;
    public dxb o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final gn h = new gn(0, 350, a73.h);
    public final b61 i = new b61((View) null);
    public final tx9 j = p0c.W(553648127, 0, 0);
    public final Paint t = new Paint(1);
    public final Paint u = new Paint(1);
    private final Path v = new Path();
    public final RectF w = new RectF();

    public static CharSequence d() {
        CharSequence[] charSequenceArr = y;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            y = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            gp2 gp2Var = new gp2(2131231196, 0);
            gp2Var.c(bm.M(16.0f));
            gp2Var.H = 1.0f;
            gp2Var.r = -bm.M(1.0f);
            gp2Var.s = bm.M(1.0f);
            ((SpannableStringBuilder) y[0]).setSpan(gp2Var, 0, 1, 33);
        }
        return y[0];
    }

    public final void a(Canvas canvas, float f) {
        Typeface o;
        float f2;
        String str = "";
        if (this.n == null) {
            SpannableStringBuilder spannableStringBuilder = this.k;
            if (spannableStringBuilder == null) {
                spannableStringBuilder = "";
            }
            if (this.g != null) {
                o = null;
                f2 = 12.0f;
            } else {
                o = bm.o();
                f2 = 14.0f;
            }
            this.n = new dxb(spannableStringBuilder, f2, o);
        }
        if (this.o == null || this.m) {
            String str2 = this.l;
            if (str2 != null) {
                str = str2;
            }
            this.o = new dxb(str, 14.0f, null);
        }
        float e = this.h.e(this.f);
        Paint paint = this.t;
        paint.setColor(1073741824);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + bm.Y1(e, bm.M(20.0f), bm.M(18.0f)));
        this.x = min;
        int Y1 = bm.Y1(e, bm.M(42.0f), bm.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, Y1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float Y12 = bm.Y1(e, bm.M(5.0f), bm.M(11.0f));
        canvas.drawRoundRect(rectF, Y12, Y12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, Y12, Y12, Path.Direction.CW);
        canvas.clipPath(this.v);
        tx9 tx9Var = this.j;
        tx9Var.setBounds(0, 0, min, Y1);
        tx9Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, bm.M(3.0f), bm.M(42.0f));
        RectF rectF2 = bm.P;
        rectF2.set(0.0f, 0.0f, bm.M(10.0f), bm.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - e;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, bm.M(5.0f), bm.M(5.0f), paint2);
        canvas.restore();
        int M = min - bm.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(bm.M(12.0f) + M, f - bm.M(20.0f));
        }
        dxb dxbVar = this.n;
        float f5 = M;
        dxbVar.p = f5;
        dxbVar.c(bm.Y1(e, bm.M(10.0f), bm.M(7.0f)), bm.Y1(e, bm.M(12.0f), bm.M(11.0f)), 1.0f, -1, canvas);
        dxb dxbVar2 = this.o;
        dxbVar2.p = f5;
        dxbVar2.c(bm.M(10.0f), bm.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        float f;
        if (this.f) {
            f = 22.0f;
        } else {
            f = 42.0f;
        }
        return bm.M(f);
    }

    public final void c() {
        if (!this.p && !this.q && this.b != null && this.c != null && this.r != null) {
            this.q = true;
            pk7.u1(this.a).Q1().f0(this.c.intValue(), this.b.longValue(), new gr9(this, (byte) 19));
        }
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{16842919, 16842910} : new int[0];
        tx9 tx9Var = this.j;
        tx9Var.setState(iArr);
        if (z) {
            tx9Var.setHotspot(f, f2);
        }
    }
}

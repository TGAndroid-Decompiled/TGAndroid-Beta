package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wcb {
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
    public nqb n;
    public nqb o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final um h = new um(0, 350, k63.h);
    public final u51 i = new u51((View) null);
    public final fg0 j = wtb.Y(553648127, 0, 0);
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
            no2 no2Var = new no2(2131231194, 0);
            no2Var.c(pl.M(16.0f));
            no2Var.H = 1.0f;
            no2Var.r = -pl.M(1.0f);
            no2Var.s = pl.M(1.0f);
            ((SpannableStringBuilder) y[0]).setSpan(no2Var, 0, 1, 33);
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
                o = pl.o();
                f2 = 14.0f;
            }
            this.n = new nqb(spannableStringBuilder, f2, o);
        }
        if (this.o == null || this.m) {
            String str2 = this.l;
            if (str2 != null) {
                str = str2;
            }
            this.o = new nqb(str, 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(1073741824);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + pl.W1(d, pl.M(20.0f), pl.M(18.0f)));
        this.x = min;
        int W1 = pl.W1(d, pl.M(42.0f), pl.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, W1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float W12 = pl.W1(d, pl.M(5.0f), pl.M(11.0f));
        canvas.drawRoundRect(rectF, W12, W12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, W12, W12, Path.Direction.CW);
        canvas.clipPath(this.v);
        fg0 fg0Var = this.j;
        fg0Var.setBounds(0, 0, min, W1);
        fg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, pl.M(3.0f), pl.M(42.0f));
        RectF rectF2 = pl.P;
        rectF2.set(0.0f, 0.0f, pl.M(10.0f), pl.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, pl.M(5.0f), pl.M(5.0f), paint2);
        canvas.restore();
        int M = min - pl.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(pl.M(12.0f) + M, f - pl.M(20.0f));
        }
        nqb nqbVar = this.n;
        float f5 = M;
        nqbVar.p = f5;
        nqbVar.c(pl.W1(d, pl.M(10.0f), pl.M(7.0f)), pl.W1(d, pl.M(12.0f), pl.M(11.0f)), 1.0f, -1, canvas);
        nqb nqbVar2 = this.o;
        nqbVar2.p = f5;
        nqbVar2.c(pl.M(10.0f), pl.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        float f;
        if (this.f) {
            f = 22.0f;
        } else {
            f = 42.0f;
        }
        return pl.M(f);
    }

    public final void c() {
        if (!this.p && !this.q && this.b != null && this.c != null && this.r != null) {
            this.q = true;
            ah7.s1(this.a).O1().f0(this.c.intValue(), this.b.longValue(), new bn9(this, (byte) 14));
        }
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{16842919, 16842910} : new int[0];
        fg0 fg0Var = this.j;
        fg0Var.setState(iArr);
        if (z) {
            fg0Var.setHotspot(f, f2);
        }
    }
}

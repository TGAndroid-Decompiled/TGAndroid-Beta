package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x4b implements o8 {
    public float A;
    public float B;
    public mie C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final w9b G;
    public final m61 H;
    public final m61 I;
    public final m61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public ygc Q;
    public dc7 R;
    public boolean S;
    public final mc4 T;
    public y25 U;
    public y25 V;
    public final int a;
    public final View b;
    public final ule c;
    public final ImageReceiver d;
    public final an e;
    public int g;
    public RadialGradient h;
    public final u45 j;
    public jsc k;
    public psc l;
    public lsc m;
    public boolean p;
    public float q;
    public mie r;
    public float s;
    public mie t;
    public float u;
    public float v;
    public float x;
    public final h35 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public x4b(int i, ule uleVar, View view) {
        h35 h35Var = new h35();
        this.y = h35Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new w9b(1, 25);
        this.K = new RectF();
        this.T = new mc4(0, new w6a(this, (byte) 15), i63.h, 320L);
        this.a = i;
        this.b = view;
        this.c = uleVar;
        this.j = new u45(view, 1.0f);
        this.H = new m61(view);
        this.I = new m61(view);
        this.J = new m61(view);
        this.d = new ImageReceiver(view);
        this.e = new an(nm.M(28.0f), view);
        h35Var.r = view;
        h35Var.d.n0(view);
    }

    public final void a(defpackage.dc7 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4b.a(dc7, boolean):void");
    }

    @Override
    public final void b(Canvas canvas) {
        boolean z = this.L;
        u45 u45Var = this.j;
        if (z && u45Var != null) {
            int i = this.M;
            int i2 = ane.b;
            if (i != i2) {
                this.M = i2;
                try {
                    u45Var.f(yle.u0(yle.k7, this.c));
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        mc4 mc4Var = this.T;
        float f = mc4Var.f;
        float f2 = f / 2.0f;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, this.P);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            jsc jscVar = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        RadialGradient radialGradient = this.h;
        Paint paint = this.f;
        if (radialGradient != null) {
            Matrix matrix = this.i;
            matrix.reset();
            matrix.postTranslate(f2, f2);
            this.h.setLocalMatrix(matrix);
            paint.setShader(this.h);
        }
        this.o.rewind();
        this.o.addRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, nm.M(65.0f));
        jsc jscVar2 = this.k;
        an anVar = this.e;
        if (jscVar2 != null) {
            anVar.k(Integer.valueOf(jscVar2.pattern_color | (-16777216)));
        }
        s0b.a(canvas, 1, anVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(f2 - (nm.M(110.0f) / 2.0f), nm.M(10.0f), nm.M(110.0f), nm.M(110.0f));
        imageReceiver.g(canvas);
        int q1 = yle.q1(0.6f, -1);
        jsc jscVar3 = this.k;
        if (jscVar3 != null) {
            q1 = jscVar3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = mc4Var.f - nm.M(12.0f);
        mie mieVar = this.r;
        mieVar.c(f2 - (mieVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = mc4Var.f - nm.M(12.0f);
        mie mieVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        mieVar2.c(f2 - (mieVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            h35 h35Var = this.y;
            int i5 = h35Var.t;
            int i6 = h35Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            h35Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            h35Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + nm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                w4b w4bVar = (w4b) arrayList.get(i10);
                mie mieVar3 = w4bVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                mieVar3.c((f5 + this.u) - mieVar3.c, w4bVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                w4bVar.c.c(f5 + this.u + nm.M(f6), w4bVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = eu2.B(this.C.c, nm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float x = sh4.x(this.C.c, nm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, x, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = yle.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            u45Var.setBounds(((int) rectF.right) - nm.M(46.67f), ((int) rectF.top) - nm.M(1.33f), nm.M(1.33f) + ((int) rectF.right), nm.M(46.67f) + ((int) rectF.top));
            u45Var.y = i12;
            u45Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        h35 h35Var = this.y;
        h35Var.d.J();
        nn.release((View) null, h35Var.q);
        h35Var.q = null;
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(-nm.M(4.0f), -nm.M(4.0f), this.T.f + nm.M(4.0f), this.P + nm.M(4.0f));
    }

    @Override
    public final void e(Canvas canvas) {
        if (this.p) {
            return;
        }
        canvas.save();
        float a = this.I.a(0.0125f);
        RectF rectF = this.n;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float a2 = this.H.a(0.075f);
        RectF rectF2 = this.D;
        canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
        canvas.clipPath(this.E);
        w9b w9bVar = this.G;
        w9bVar.g(rectF2);
        w9bVar.d();
        w9bVar.a(canvas, yle.q1(0.7f, -1));
        this.C.c(rectF2.left + nm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof pm1) {
            ((pm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final float f(int i) {
        int M;
        if (this.p) {
            M = nm.M(4.0f);
        } else {
            M = nm.M(16.0f) + i;
        }
        return M;
    }

    @Override
    public final boolean g(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4b.g(float, float, android.view.MotionEvent):boolean");
    }

    @Override
    public final float getHeight() {
        return this.P;
    }

    @Override
    public final float getWidth() {
        return this.T.f;
    }

    @Override
    public final void h() {
        this.S = true;
        if (this.Q != null) {
            this.d.H();
            this.e.a();
            this.y.d.H();
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int j() {
        float f;
        if (this.p) {
            f = 4.0f;
        } else {
            f = 8.0f;
        }
        return nm.M(f);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), paint);
    }

    public final void l(dc7 dc7Var, ygc ygcVar, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long E0;
        mie mieVar;
        float f;
        mie mieVar2;
        int i;
        float f2;
        int M;
        TLObject f22;
        int i2;
        float f3 = this.O;
        boolean c4 = dc7Var.c4();
        boolean z = !ygcVar.upgrade;
        int i3 = this.a;
        if (z == c4) {
            E0 = t9f.h(i3).e();
        } else {
            E0 = dc7.E0(dc7Var.k);
        }
        ukc ukcVar = ygcVar.from_id;
        if (ukcVar != null) {
            E0 = gj3.n(ukcVar);
        }
        String s = gj3.s(E0);
        float M2 = nm.M(10.0f) + 0.0f + nm.M(110.0f) + nm.M(9.33f);
        int i4 = 0;
        if (this.p) {
            mieVar = new mie(tL_starGiftUnique.title, 14.0f, nm.o());
            this.r = mieVar;
        } else if (ygcVar.peer == null && !faf.C(dc7.E0(dc7Var.k))) {
            if (dc7.E0(dc7Var.k) == t9f.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    mieVar = new mie(fj6.M0(2131750341, null), 14.0f, nm.o());
                    this.r = mieVar;
                } else if (ygcVar.resale_amount != null) {
                    mieVar = new mie(fj6.M0(2131750328, null), 14.0f, nm.o());
                    this.r = mieVar;
                } else {
                    mieVar = new mie(fj6.M0(2131750306, null), 14.0f, nm.o());
                    this.r = mieVar;
                }
            } else {
                mie mieVar3 = new mie(fj6.a0(null, null, 2131749758, s), 14.0f, nm.o());
                this.r = mieVar3;
                mieVar = mieVar3;
            }
        } else {
            mieVar = new mie(fj6.M0(2131749757, null), 14.0f, nm.o());
            this.r = mieVar;
        }
        this.q = (mieVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + nm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            mieVar2 = new mie(fj6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, nm.o());
            this.t = mieVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            mieVar2 = new mie(zt6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = mieVar2;
        }
        this.s = (mieVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + nm.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = ygcVar.message;
        h35 h35Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = h35Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            dc7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable Q5 = dc7.Q5(oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (ygcVar.name_hidden) {
                f22 = null;
            } else if (ygcVar.from_id != null) {
                f22 = mk7.w1(i).f2(gj3.n(ygcVar.from_id));
            } else {
                f22 = mk7.w1(i).f2(dc7Var.d1());
            }
            this.z = true;
            h35Var.c(f22);
            h35Var.m = Q5;
            h35Var.s = -1;
            h35Var.b(((int) f3) - nm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = h35Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = h35Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    l(dc7Var, ygcVar, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + nm.M(4.0f);
            this.x = M4;
            M3 = M4 + h35Var.u + nm.M(3.0f);
        } else {
            this.z = false;
            h35Var.c(null);
            h35Var.m = null;
            h35Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += nm.M(6.0f);
                }
                w4b w4bVar = new w4b(M3, fj6.M0(2131750267, null), this.m.name);
                arrayList.add(w4bVar);
                float f4 = f3 * 0.5f;
                mie mieVar4 = w4bVar.b;
                mieVar4.p = f4;
                this.u = Math.max(this.u, mieVar4.c);
                mie mieVar5 = w4bVar.c;
                mieVar5.p = f4;
                this.v = Math.max(this.v, mieVar5.c);
                M3 += w4bVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += nm.M(6.0f);
                }
                w4b w4bVar2 = new w4b(M3, fj6.M0(2131750268, null), this.k.name);
                arrayList.add(w4bVar2);
                float f5 = f3 * 0.5f;
                mie mieVar6 = w4bVar2.b;
                mieVar6.p = f5;
                this.u = Math.max(this.u, mieVar6.c);
                mie mieVar7 = w4bVar2.c;
                mieVar7.p = f5;
                this.v = Math.max(this.v, mieVar7.c);
                M3 = w4bVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += nm.M(6.0f);
                }
                w4b w4bVar3 = new w4b(M3, fj6.M0(2131750260, null), this.l.name);
                arrayList.add(w4bVar3);
                float f6 = f3 * 0.5f;
                mie mieVar8 = w4bVar3.b;
                mieVar8.p = f6;
                this.u = Math.max(this.u, mieVar8.c);
                mie mieVar9 = w4bVar3.c;
                mieVar9.p = f6;
                this.v = Math.max(this.v, mieVar9.c);
                M3 += w4bVar3.a();
            }
        }
        float M5 = M3 + nm.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new mie(fj6.M0(2131749754, null), 14.0f, nm.o());
            float M6 = nm.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = nm.M(11.0f);
        } else {
            M = nm.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void m(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = nm.M(10.0f) + 0.0f + nm.M(110.0f) + nm.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        mie mieVar = new mie(fj6.a0(null, null, 2131749758, gj3.s(j)), 14.0f, nm.o());
        this.r = mieVar;
        this.q = (mieVar.h() / 2.0f) + M;
        float h = this.r.h() + M + nm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        mie mieVar2 = new mie(zt6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = mieVar2;
        this.s = (mieVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + nm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        h35 h35Var = this.y;
        TextPaint textPaint = h35Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            dc7.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = dc7.Q5(oz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fj6.M0(2131749596, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = mk7.w1(this.a).f2(j);
        }
        this.z = true;
        h35Var.c(tLObject);
        h35Var.m = spanned;
        h35Var.s = -1;
        h35Var.b(((int) f) - nm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = h35Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = h35Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                m(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + nm.M(4.0f);
        this.x = M2;
        float M3 = M2 + h35Var.u + nm.M(3.0f) + nm.M(11.66f);
        this.A = M3;
        this.C = new mie(str, 14.0f, nm.o());
        float M4 = nm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + nm.M(11.0f));
    }
}

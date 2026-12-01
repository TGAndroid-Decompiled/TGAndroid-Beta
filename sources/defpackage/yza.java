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
public final class yza {
    public float A;
    public float B;
    public spb C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final w4b G;
    public final h51 H;
    public final h51 I;
    public final h51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public TLRPC.TL_messageActionStarGiftUnique Q;
    public a87 R;
    public boolean S;
    public final aa4 T;
    public py4 U;
    public py4 V;
    public final int a;
    public final View b;
    public final ysb c;
    public final ImageReceiver d;
    public final tl e;
    public int g;
    public RadialGradient h;
    public final k05 j;
    public TL_stars.starGiftAttributeBackdrop k;
    public TL_stars.starGiftAttributePattern l;
    public TL_stars.starGiftAttributeModel m;
    public boolean p;
    public float q;
    public spb r;
    public float s;
    public spb t;
    public float u;
    public float v;
    public float x;
    public final xy4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public yza(int i, ysb ysbVar, View view) {
        xy4 xy4Var = new xy4();
        this.y = xy4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new w4b(1, 25);
        this.K = new RectF();
        this.T = new aa4(0, new cla(this, (byte) 6), q53.h, 320L);
        this.a = i;
        this.b = view;
        this.c = ysbVar;
        this.j = new k05(view, 1.0f);
        this.H = new h51(view);
        this.I = new h51(view);
        this.J = new h51(view);
        this.d = new ImageReceiver(view);
        this.e = new tl(gl.M(28.0f), view);
        xy4Var.r = view;
        xy4Var.d.p0(view);
    }

    public final void a() {
        this.S = true;
        if (this.Q != null) {
            this.d.I();
            this.e.a();
            this.y.d.I();
        }
    }

    public final void b(Canvas canvas) {
        boolean z = this.L;
        k05 k05Var = this.j;
        if (z && k05Var != null) {
            int i = this.M;
            int i2 = aub.b;
            if (i != i2) {
                this.M = i2;
                try {
                    k05Var.f(ctb.v0(ctb.q7, this.c));
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        }
        aa4 aa4Var = this.T;
        float f = aa4Var.f;
        float f2 = f / 2.0f;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, this.P);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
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
        this.o.addRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, gl.M(65.0f));
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = this.k;
        tl tlVar = this.e;
        if (stargiftattributebackdrop2 != null) {
            tlVar.k(Integer.valueOf(stargiftattributebackdrop2.pattern_color | (-16777216)));
        }
        vva.a(canvas, 1, tlVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        ImageReceiver imageReceiver = this.d;
        imageReceiver.i0(f2 - (gl.M(110.0f) / 2.0f), gl.M(10.0f), gl.M(110.0f), gl.M(110.0f));
        imageReceiver.h(canvas, null);
        int p1 = ctb.p1(0.6f, -1);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = this.k;
        if (stargiftattributebackdrop3 != null) {
            p1 = stargiftattributebackdrop3.text_color | (-16777216);
        }
        int i3 = p1;
        this.r.p = aa4Var.f - gl.M(12.0f);
        spb spbVar = this.r;
        spbVar.c(f2 - (spbVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = aa4Var.f - gl.M(12.0f);
        spb spbVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        spbVar2.c(f2 - (spbVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            xy4 xy4Var = this.y;
            int i5 = xy4Var.t;
            int i6 = xy4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            xy4Var.setBounds(i7, i8, i9, i8 + i6);
            float f3 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f3, i9, i6 + f3);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            xy4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f4 = 9.0f;
            float M = this.u + gl.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                xza xzaVar = (xza) arrayList.get(i10);
                spb spbVar3 = xzaVar.b;
                float f5 = f2 - (M / 2.0f);
                float f6 = f4;
                spbVar3.c((f5 + this.u) - spbVar3.c, xzaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                xzaVar.c.c(f5 + this.u + gl.M(f6), xzaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f4 = f6;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = et2.B(this.C.c, gl.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float e2 = of4.e(this.C.c, gl.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, e2, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int p12 = ctb.p1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(p12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            k05Var.setBounds(((int) rectF.right) - gl.M(46.67f), ((int) rectF.top) - gl.M(1.33f), gl.M(1.33f) + ((int) rectF.right), gl.M(46.67f) + ((int) rectF.top));
            k05Var.y = i12;
            k05Var.draw(canvas2);
        }
        canvas2.restore();
    }

    public final void c(Canvas canvas) {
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
        w4b w4bVar = this.G;
        w4bVar.g(rectF2);
        w4bVar.d();
        w4bVar.a(canvas, ctb.p1(0.7f, -1));
        this.C.c(rectF2.left + gl.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof rl1) {
            ((rl1) view).U();
        } else {
            view.invalidate();
        }
    }

    public final float d() {
        return this.T.f;
    }

    public final boolean e(float r18, float r19, android.view.MotionEvent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yza.e(float, float, android.view.MotionEvent):boolean");
    }

    public final void f(defpackage.a87 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yza.f(a87, boolean):void");
    }

    public final void g(a87 a87Var, TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        long B0;
        spb spbVar;
        float f;
        spb spbVar2;
        int i;
        float f2;
        int M;
        TLObject b2;
        int i2;
        float f3 = this.O;
        boolean O3 = a87Var.O3();
        boolean z = !tL_messageActionStarGiftUnique.upgrade;
        int i3 = this.a;
        if (z == O3) {
            B0 = bgc.h(i3).e();
        } else {
            B0 = a87.B0(a87Var.k);
        }
        TLRPC.Peer peer = tL_messageActionStarGiftUnique.from_id;
        if (peer != null) {
            B0 = bh3.n(peer);
        }
        String s = bh3.s(B0);
        float M2 = gl.M(10.0f) + 0.0f + gl.M(110.0f) + gl.M(9.33f);
        int i4 = 0;
        if (this.p) {
            spbVar = new spb(tL_starGiftUnique.title, 14.0f, gl.o());
            this.r = spbVar;
        } else if (tL_messageActionStarGiftUnique.peer == null && !ogc.C(a87.B0(a87Var.k))) {
            if (a87.B0(a87Var.k) == bgc.h(i3).e()) {
                if (tL_starGiftUnique.crafted) {
                    spbVar = new spb(ve6.M0(2131750414, null), 14.0f, gl.o());
                    this.r = spbVar;
                } else if (tL_messageActionStarGiftUnique.resale_amount != null) {
                    spbVar = new spb(ve6.M0(2131750401, null), 14.0f, gl.o());
                    this.r = spbVar;
                } else {
                    spbVar = new spb(ve6.M0(2131750379, null), 14.0f, gl.o());
                    this.r = spbVar;
                }
            } else {
                spb spbVar3 = new spb(ve6.a0(null, null, 2131749830, s), 14.0f, gl.o());
                this.r = spbVar3;
                spbVar = spbVar3;
            }
        } else {
            spbVar = new spb(ve6.M0(2131749829, null), 14.0f, gl.o());
            this.r = spbVar;
        }
        this.q = (spbVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + gl.M(3.0f);
        if (this.p) {
            f = 2.0f;
            spbVar2 = new spb(ve6.H(',', "Gift2CollectionNumber", tL_starGiftUnique.num), 12.0f, gl.o());
            this.t = spbVar2;
            i = i3;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            i = i3;
            spbVar2 = new spb(sw6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
            this.t = spbVar2;
        }
        this.s = (spbVar2.h() / f) + h;
        float h2 = this.t.h() + h;
        if (this.p) {
            f2 = 14.0f;
        } else {
            f2 = 11.0f;
        }
        float M3 = h2 + gl.M(f2);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGiftUnique.message;
        xy4 xy4Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = xy4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            a87.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable A5 = a87.A5(zw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            if (tL_messageActionStarGiftUnique.name_hidden) {
                b2 = null;
            } else if (tL_messageActionStarGiftUnique.from_id != null) {
                b2 = fg7.s1(i).b2(bh3.n(tL_messageActionStarGiftUnique.from_id));
            } else {
                b2 = fg7.s1(i).b2(a87Var.Z0());
            }
            this.z = true;
            xy4Var.c(b2);
            xy4Var.m = A5;
            xy4Var.s = -1;
            xy4Var.b(((int) f3) - gl.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = xy4Var.n;
                if (staticLayout != null) {
                    i2 = staticLayout.getLineCount();
                } else {
                    i2 = 0;
                }
                if (i2 > 3) {
                    this.N = true;
                    StaticLayout staticLayout2 = xy4Var.n;
                    if (staticLayout2 != null) {
                        i4 = staticLayout2.getLineCount();
                    }
                    this.O = (int) ((Math.min(0.4f, (i4 - 3) * 0.1f) + 1.0f) * this.O);
                    g(a87Var, tL_messageActionStarGiftUnique, tL_starGiftUnique);
                    return;
                }
            }
            float M4 = M3 + gl.M(4.0f);
            this.x = M4;
            M3 = M4 + xy4Var.u + gl.M(3.0f);
        } else {
            this.z = false;
            xy4Var.c(null);
            xy4Var.m = null;
            xy4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    M3 += gl.M(6.0f);
                }
                xza xzaVar = new xza(M3, ve6.M0(2131750340, null), this.m.name);
                arrayList.add(xzaVar);
                float f4 = f3 * 0.5f;
                spb spbVar4 = xzaVar.b;
                spbVar4.p = f4;
                this.u = Math.max(this.u, spbVar4.c);
                spb spbVar5 = xzaVar.c;
                spbVar5.p = f4;
                this.v = Math.max(this.v, spbVar5.c);
                M3 += xzaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    M3 += gl.M(6.0f);
                }
                xza xzaVar2 = new xza(M3, ve6.M0(2131750341, null), this.k.name);
                arrayList.add(xzaVar2);
                float f5 = f3 * 0.5f;
                spb spbVar6 = xzaVar2.b;
                spbVar6.p = f5;
                this.u = Math.max(this.u, spbVar6.c);
                spb spbVar7 = xzaVar2.c;
                spbVar7.p = f5;
                this.v = Math.max(this.v, spbVar7.c);
                M3 = xzaVar2.a() + M3;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    M3 += gl.M(6.0f);
                }
                xza xzaVar3 = new xza(M3, ve6.M0(2131750333, null), this.l.name);
                arrayList.add(xzaVar3);
                float f6 = f3 * 0.5f;
                spb spbVar8 = xzaVar3.b;
                spbVar8.p = f6;
                this.u = Math.max(this.u, spbVar8.c);
                spb spbVar9 = xzaVar3.c;
                spbVar9.p = f6;
                this.v = Math.max(this.v, spbVar9.c);
                M3 += xzaVar3.a();
            }
        }
        float M5 = M3 + gl.M(11.66f);
        if (!this.p) {
            this.A = M5;
            this.C = new spb(ve6.M0(2131749826, null), 14.0f, gl.o());
            float M6 = gl.M(30.0f);
            this.B = M6;
            M5 += M6;
            M = gl.M(11.0f);
        } else {
            M = gl.M(10.0f);
        }
        this.P = (int) (M5 + M);
    }

    public final void h(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        int i;
        float f = this.O;
        float M = gl.M(10.0f) + 0.0f + gl.M(110.0f) + gl.M(9.33f);
        int i2 = 0;
        TLObject tLObject = null;
        spb spbVar = new spb(ve6.a0(null, null, 2131749830, bh3.s(j)), 14.0f, gl.o());
        this.r = spbVar;
        this.q = (spbVar.h() / 2.0f) + M;
        float h = this.r.h() + M + gl.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        spb spbVar2 = new spb(sw6.m(tL_starGiftUnique.num, ',', sb), 12.0f, null);
        this.t = spbVar2;
        this.s = (spbVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + gl.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        xy4 xy4Var = this.y;
        TextPaint textPaint = xy4Var.c;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            a87.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = a87.A5(zw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ve6.M0(2131749685, null));
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder2.length(), 33);
            spanned = spannableStringBuilder2;
        }
        if (j != 0) {
            tLObject = fg7.s1(this.a).b2(j);
        }
        this.z = true;
        xy4Var.c(tLObject);
        xy4Var.m = spanned;
        xy4Var.s = -1;
        xy4Var.b(((int) f) - gl.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = xy4Var.n;
            if (staticLayout != null) {
                i = staticLayout.getLineCount();
            } else {
                i = 0;
            }
            if (i > 3) {
                this.N = true;
                StaticLayout staticLayout2 = xy4Var.n;
                if (staticLayout2 != null) {
                    i2 = staticLayout2.getLineCount();
                }
                this.O = (int) ((Math.min(0.4f, (i2 - 3) * 0.1f) + 1.0f) * this.O);
                h(tL_starGiftUnique, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + gl.M(4.0f);
        this.x = M2;
        float M3 = M2 + xy4Var.u + gl.M(3.0f) + gl.M(11.66f);
        this.A = M3;
        this.C = new spb(str, 14.0f, gl.o());
        float M4 = gl.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + gl.M(11.0f));
    }
}

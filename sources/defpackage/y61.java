package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadialProgressView;
public abstract class y61 implements q8 {
    public y2c A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final hn F;
    public re3 G;
    public x61 H;
    public int I;
    public int J;
    public int K;
    public y2c L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public l75 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public y2c U;
    private final Path V;
    public vcb W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final hb2 a;
    public um6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final f6c d;
    public boolean d0;
    public final ImageReceiver e;
    public b7b e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public ug7 i;
    public boolean j;
    public float k;
    public float l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public final RectF s;
    public final RectF t;
    public float u;
    public float v;
    public float w;
    public float x;
    public StaticLayout y;
    public Paint z;

    public y61(hb2 hb2Var, int i, f6c f6cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.h = textPaint3;
        this.s = new RectF();
        this.t = new RectF();
        this.C = false;
        this.D = false;
        this.O = true;
        this.V = new Path();
        this.a = hb2Var;
        this.c = i;
        this.d = f6cVar;
        this.e = hb2Var.getPhotoImage();
        this.F = new hn(hb2Var, 0L, 320L, i83.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, hb2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, hb2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, hb2Var.getResources().getDisplayMetrics()));
    }

    public static float H(StaticLayout staticLayout) {
        float f = 0.0f;
        for (int i = 0; i < staticLayout.getLineCount(); i++) {
            float ceil = (int) Math.ceil(staticLayout.getLineWidth(i));
            if (ceil > f) {
                f = ceil;
            }
        }
        return f;
    }

    public boolean A() {
        return this.j;
    }

    public boolean B() {
        return !this.j;
    }

    public boolean C() {
        return this instanceof r58;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(ug7 ug7Var) {
        if (ug7Var.D == 31) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(ug7 ug7Var, en1 en1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(ug7 ug7Var, en1 en1Var) {
        fz5 fz5Var;
        if (en1Var == null) {
            return;
        }
        if (ug7Var.D == 21 && (fz5Var = (fz5) ep7.s1(this.c).s4.get(ug7Var.k.local_id)) != null && fz5Var.a0 != 1.0f) {
            fz5Var.a();
            return;
        }
        hb2 hb2Var = this.a;
        en1Var.q(hb2Var);
        hb2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof r58);
    }

    public final void M(boolean z) {
        hb2 hb2Var = this.a;
        View view = hb2Var.H0;
        this.d0 = z;
        view.setPressed(z);
        hb2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        l75 l75Var = this.P;
        if (l75Var == null) {
            l75Var = new l75(this.d, this.a, false);
            this.P = l75Var;
        }
        l75Var.e((TL_stars.starGiftAttributeBackdrop) afb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.f((TL_stars.starGiftAttributePattern) afb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(ug7 ug7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        oyb f = av3.f(document, j6c.U6, 0.3f, null);
        imageReceiver.L(0);
        qy5 b = qy5.b(document);
        Locale locale = Locale.US;
        this.e.c0(b, le9.l(ug7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(ug7 ug7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.h0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        vcb vcbVar = this.W;
        if (vcbVar != null && z != vcbVar.g) {
            vcbVar.g = z;
            if (z) {
                vcbVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                ucb ucbVar = (ucb) this.W.n.get(i);
                ucbVar.a = (System.currentTimeMillis() - this.W.Q) + ucbVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(ug7 ug7Var) {
        if (ug7Var.D == 31) {
            this.n = Math.min(this.n, cm.M(192.0f));
            this.o = cm.M(78.0f);
        }
    }

    public boolean U(Drawable drawable) {
        if (drawable == this.a0) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y61.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        x61 x61Var = this.H;
        if (x61Var != null) {
            cn.release(x61Var.i.a, x61Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        x61 x61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        ug7 ug7Var = this.i;
        if (ug7Var != null && ug7Var.D == 18 && !this.D && (x61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.d(!this.D)) * (x61Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override
    public final float f(int i) {
        float f;
        if (this.j) {
            f = 4.0f;
        } else {
            f = 12.0f;
        }
        return i + cm.M(f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        x61 x61Var;
        x61 x61Var2;
        x61 x61Var3;
        ug7 ug7Var = this.i;
        boolean z2 = false;
        if (ug7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        hb2 hb2Var = this.a;
        en1 delegate = hb2Var.getDelegate();
        int action = motionEvent.getAction();
        ImageReceiver imageReceiver = this.e;
        RectF rectF = this.t;
        RectF rectF2 = this.s;
        if (action == 0) {
            if (delegate != null) {
                if (imageReceiver.G(this.k + x, this.l + y)) {
                    this.b0 = true;
                    z = true;
                } else {
                    z = false;
                }
                if (E(x, y)) {
                    this.b0 = true;
                    z = true;
                }
                x61 x61Var4 = this.H;
                if (x61Var4 != null && this.D) {
                    RectF rectF3 = cm.P;
                    float f3 = x61Var4.a;
                    rectF3.set(f3, x61Var4.b, x61Var4.d.getWidth() + f3, this.H.b + x61Var3.d.getHeight());
                    if (rectF3.contains(x, y)) {
                        this.c0 = true;
                        z = true;
                    }
                }
                if (this.M != null && !D() && (rectF.contains(x, y) || (this.O && rectF2.contains(x, y)))) {
                    M(true);
                    z = true;
                }
                if (!z && m()) {
                    this.c0 = true;
                    z = true;
                }
                if (z) {
                    hb2Var.t();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                hb2Var.o();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            hb2Var.getBounce().c(false);
                        }
                    } else {
                        x61 x61Var5 = this.H;
                        if (x61Var5 != null && this.D) {
                            RectF rectF4 = cm.P;
                            float f4 = x61Var5.a;
                            rectF4.set(f4, x61Var5.b, x61Var5.d.getWidth() + f4, this.H.b + x61Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = hb2Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    hb2Var.getBounce().c(false);
                    if (delegate != null && ug7Var.C != null && m()) {
                        delegate.L(hb2Var, ug7Var.O1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(cm.M(24.0f));
                        return true;
                    }
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 != 1) {
                    if (action3 != 2) {
                        if (action3 == 3) {
                            this.b0 = false;
                            M(false);
                        }
                    } else if (!rectF.contains(x, y) && !rectF2.contains(x, y)) {
                        M(false);
                    }
                } else {
                    this.b0 = false;
                    M(false);
                    I(ug7Var, delegate);
                }
            } else if (this.b0) {
                int action4 = motionEvent.getAction();
                if (action4 != 1) {
                    if (action4 != 2) {
                        if (action4 == 3) {
                            this.b0 = false;
                        }
                    } else if (this.j) {
                        if (!rectF2.contains(x, y)) {
                            this.b0 = false;
                        }
                    } else if (!imageReceiver.G(this.k + x, this.l + y)) {
                        this.b0 = false;
                    }
                } else {
                    this.b0 = false;
                    if (this.D && !this.C && this.H != null) {
                        s(cm.M(16.0f));
                        return true;
                    }
                    K(ug7Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            x61 x61Var6 = this.H;
            if (x61Var6 != null && !x61Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    b7b b7bVar = (b7b) obj;
                    Rect bounds = b7bVar.getBounds();
                    x61 x61Var7 = this.H;
                    if (bounds.contains((int) (x - x61Var7.a), (int) (y - x61Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = b7bVar;
                        } else {
                            b7b b7bVar2 = this.e0;
                            if (b7bVar == b7bVar2) {
                                this.f0 = true;
                                b7bVar2.q = new w61(this, this.H, (byte) 0);
                                this.e0.j((int) (x - x61Var2.a), (int) (y - x61Var2.b), (float) Math.sqrt(Math.pow(x61Var2.d.getHeight(), 2.0d) + Math.pow(x61Var2.d.getWidth(), 2.0d)), false);
                                hb2Var.invalidate();
                            }
                        }
                        z2 = true;
                    }
                }
            }
            z = z2;
        }
        if (!z) {
            return J(x, y, motionEvent);
        }
        return z;
    }

    @Override
    public final float getHeight() {
        if (this.j) {
            return this.p;
        }
        return this.n + this.r;
    }

    @Override
    public final float getWidth() {
        return this.n;
    }

    @Override
    public final void h() {
        x61 x61Var = this.H;
        if (x61Var != null) {
            x61Var.h = cn.update(0, (View) x61Var.i.a, false, x61Var.h, x61Var.d);
        }
        R(false);
    }

    @Override
    public boolean i() {
        return true;
    }

    @Override
    public int j() {
        if (this.j) {
            return cm.M(6.0f);
        }
        return cm.M(14.0f) - this.m;
    }

    @Override
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, cm.M(20.0f), cm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + cm.M(16.0f));
        if (charSequence != null) {
            TextPaint textPaint = this.f;
            textPaint.setTextSize(cm.M(z()));
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new wqc(cm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            y2c y2cVar = new y2c(spannableStringBuilder, 10.0f, null);
            this.A = y2cVar;
            y2cVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - cm.M(12.0f), charSequence4);
        x61 x61Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (x61Var != null) {
                cn.release(x61Var.i.a, x61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (x61Var == null) {
                this.H = new x61(this);
            }
            try {
                charSequence4 = m14.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new y2c(on6.M0(2131750190, null), textPaint2.getTextSize() / cm.p, cm.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            } else {
                this.D = false;
                this.F.f(true, true);
                this.E = 0;
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                x61 x61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                x61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new wqc(cm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.T("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.M = staticLayout;
            if (!z2 || this.D) {
                z3 = false;
            }
            this.O = z3;
            this.N = H(staticLayout);
        } else {
            this.M = null;
            this.O = false;
            this.N = 0.0f;
        }
        if (str != null) {
            if (this.S == null) {
                this.S = new CornerPathEffect(cm.M(5.0f));
            }
            if (this.T == null) {
                Path path = new Path();
                this.T = path;
                r75.d(path, 1.35f, false);
            }
            y2c y2cVar2 = new y2c(str, i, cm.o());
            this.U = y2cVar2;
            y2cVar2.p = cm.M(62.0f);
            return;
        }
        this.T = null;
        this.U = null;
    }

    public boolean p(Canvas canvas, ug7 ug7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, ug7 ug7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        hn1 hn1Var = this.a;
        en1 delegate = hn1Var.getDelegate();
        if (delegate != null) {
            delegate.l(hn1Var);
            if (hn1Var.getParent() instanceof bn9) {
                ((bn9) hn1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(ug7 ug7Var) {
        if (this.j) {
            return cm.M(78.0f);
        }
        return this.o;
    }

    public int u() {
        if (this.j) {
            return this.o / 2;
        }
        return 0;
    }

    public float v() {
        return 0.0f;
    }

    public float w(ug7 ug7Var) {
        if (!cm.R1()) {
            int i = ug7Var.D;
            if (i == 18 || i == 30) {
                return 1.2f;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return cm.M(13.0f);
    }

    public int z() {
        return 16;
    }

    @Override
    public final void e(Canvas canvas) {
    }

    public void o(Canvas canvas) {
    }

    public int a(int i, CharSequence charSequence) {
        return i;
    }

    public void r(Canvas canvas, ug7 ug7Var) {
    }
}

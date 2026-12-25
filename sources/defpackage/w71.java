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
public abstract class w71 implements q8 {
    public t3c A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final io F;
    public z63 G;
    public v71 H;
    public int I;
    public int J;
    public int K;
    public t3c L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public r85 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public t3c U;
    private final Path V;
    public tdb W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final gc2 a;
    public ao6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final z6c d;
    public boolean d0;
    public final ImageReceiver e;
    public z7b e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public qh7 i;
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

    public w71(gc2 gc2Var, int i, z6c z6cVar) {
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
        this.a = gc2Var;
        this.c = i;
        this.d = z6cVar;
        this.e = gc2Var.getPhotoImage();
        this.F = new io(gc2Var, 0L, 320L, k93.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, gc2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, gc2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, gc2Var.getResources().getDisplayMetrics()));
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
        return this instanceof s68;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(qh7 qh7Var) {
        if (qh7Var.D == 31) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(qh7 qh7Var, ao1 ao1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(qh7 qh7Var, ao1 ao1Var) {
        i06 i06Var;
        if (ao1Var == null) {
            return;
        }
        if (qh7Var.D == 21 && (i06Var = (i06) cq7.w1(this.c).t4.get(qh7Var.k.local_id)) != null && i06Var.a0 != 1.0f) {
            i06Var.a();
            return;
        }
        gc2 gc2Var = this.a;
        ao1Var.r(gc2Var);
        gc2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof s68);
    }

    public final void M(boolean z) {
        gc2 gc2Var = this.a;
        View view = gc2Var.H0;
        this.d0 = z;
        view.setPressed(z);
        gc2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        r85 r85Var = this.P;
        if (r85Var == null) {
            r85Var = new r85(this.d, this.a, false);
            this.P = r85Var;
        }
        r85Var.d((TL_stars.starGiftAttributeBackdrop) zfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.e((TL_stars.starGiftAttributePattern) zfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(qh7 qh7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        jzb f = fw3.f(document, d7c.U6, 0.3f, null);
        imageReceiver.L(0);
        tz5 b = tz5.b(document);
        Locale locale = Locale.US;
        this.e.c0(b, bxb.i(qh7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(qh7 qh7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.h0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        tdb tdbVar = this.W;
        if (tdbVar != null && z != tdbVar.g) {
            tdbVar.g = z;
            if (z) {
                tdbVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                sdb sdbVar = (sdb) this.W.n.get(i);
                sdbVar.a = (System.currentTimeMillis() - this.W.Q) + sdbVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(qh7 qh7Var) {
        if (qh7Var.D == 31) {
            this.n = Math.min(this.n, cn.M(192.0f));
            this.o = cn.M(78.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w71.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        v71 v71Var = this.H;
        if (v71Var != null) {
            co.release(v71Var.i.a, v71Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        v71 v71Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        qh7 qh7Var = this.i;
        if (qh7Var != null && qh7Var.D == 18 && !this.D && (v71Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (v71Var.d.getHeight() - this.E);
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
        return i + cn.M(f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        v71 v71Var;
        v71 v71Var2;
        v71 v71Var3;
        qh7 qh7Var = this.i;
        boolean z2 = false;
        if (qh7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        gc2 gc2Var = this.a;
        ao1 delegate = gc2Var.getDelegate();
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
                v71 v71Var4 = this.H;
                if (v71Var4 != null && this.D) {
                    RectF rectF3 = cn.P;
                    float f3 = v71Var4.a;
                    rectF3.set(f3, v71Var4.b, v71Var4.d.getWidth() + f3, this.H.b + v71Var3.d.getHeight());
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
                    gc2Var.q();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                gc2Var.k();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            gc2Var.getBounce().c(false);
                        }
                    } else {
                        v71 v71Var5 = this.H;
                        if (v71Var5 != null && this.D) {
                            RectF rectF4 = cn.P;
                            float f4 = v71Var5.a;
                            rectF4.set(f4, v71Var5.b, v71Var5.d.getWidth() + f4, this.H.b + v71Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = gc2Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    gc2Var.getBounce().c(false);
                    if (delegate != null && qh7Var.C != null && m()) {
                        delegate.L(gc2Var, qh7Var.R1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(cn.M(24.0f));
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
                    I(qh7Var, delegate);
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
                        s(cn.M(16.0f));
                        return true;
                    }
                    K(qh7Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            v71 v71Var6 = this.H;
            if (v71Var6 != null && !v71Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    z7b z7bVar = (z7b) obj;
                    Rect bounds = z7bVar.getBounds();
                    v71 v71Var7 = this.H;
                    if (bounds.contains((int) (x - v71Var7.a), (int) (y - v71Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = z7bVar;
                        } else {
                            z7b z7bVar2 = this.e0;
                            if (z7bVar == z7bVar2) {
                                this.f0 = true;
                                z7bVar2.q = new u71(this, this.H, (byte) 0);
                                this.e0.j((int) (x - v71Var2.a), (int) (y - v71Var2.b), (float) Math.sqrt(Math.pow(v71Var2.d.getHeight(), 2.0d) + Math.pow(v71Var2.d.getWidth(), 2.0d)), false);
                                gc2Var.invalidate();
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
        v71 v71Var = this.H;
        if (v71Var != null) {
            v71Var.h = co.update(0, (View) v71Var.i.a, false, v71Var.h, v71Var.d);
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
            return cn.M(6.0f);
        }
        return cn.M(14.0f) - this.m;
    }

    @Override
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, cn.M(20.0f), cn.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + cn.M(16.0f));
        if (charSequence != null) {
            TextPaint textPaint = this.f;
            textPaint.setTextSize(cn.M(z()));
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new vrc(cn.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            t3c t3cVar = new t3c(spannableStringBuilder, 10.0f, null);
            this.A = t3cVar;
            t3cVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - cn.M(12.0f), charSequence4);
        v71 v71Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (v71Var != null) {
                co.release(v71Var.i.a, v71Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (v71Var == null) {
                this.H = new v71(this);
            }
            try {
                charSequence4 = s24.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new t3c(uo6.M0(2131750143, null), textPaint2.getTextSize() / cn.p, cn.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            } else {
                this.D = false;
                this.F.g(true, true);
                this.E = 0;
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                v71 v71Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                v71Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new vrc(cn.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.Q("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                this.S = new CornerPathEffect(cn.M(5.0f));
            }
            if (this.T == null) {
                Path path = new Path();
                this.T = path;
                y85.d(path, 1.35f, false);
            }
            t3c t3cVar2 = new t3c(str, i, cn.o());
            this.U = t3cVar2;
            t3cVar2.p = cn.M(62.0f);
            return;
        }
        this.T = null;
        this.U = null;
    }

    public boolean p(Canvas canvas, qh7 qh7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, qh7 qh7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        do1 do1Var = this.a;
        ao1 delegate = do1Var.getDelegate();
        if (delegate != null) {
            delegate.l(do1Var);
            if (do1Var.getParent() instanceof un9) {
                ((un9) do1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(qh7 qh7Var) {
        if (this.j) {
            return cn.M(78.0f);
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

    public float w(qh7 qh7Var) {
        if (!cn.S1()) {
            int i = qh7Var.D;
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
        return cn.M(13.0f);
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

    public void r(Canvas canvas, qh7 qh7Var) {
    }
}

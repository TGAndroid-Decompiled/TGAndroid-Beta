package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class xn9 extends an9 implements tie, bhe, kn9, yt3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final jn9 J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public byte T;
    public StaticLayout U;
    public StaticLayout V;
    public hq9 W;
    public xa7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final wie r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public xn9(int i, wie wieVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = nm.M(10.0f);
        this.L = M;
        int M2 = nm.M(44.0f);
        this.M = M2;
        this.N = nm.M(16.0f);
        this.O = nm.M(16.0f);
        this.c0 = -1;
        this.e0 = cke.b;
        this.n = i;
        this.r = wieVar;
        setWillNotDraw(false);
        setMinimumHeight(nm.M(66.0f));
        this.K = au3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wieVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(6.0f));
        jn9 jn9Var = new jn9(context, wieVar, new ph8(this, (byte) 9));
        this.J = jn9Var;
        addView(jn9Var.a, nqh.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void H(boolean z) {
        m(true);
    }

    @Override
    public final void T(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.fg));
    }

    @Override
    public final void b() {
        this.J.i();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.c(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = cke.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                wie wieVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = aje.u0(i, wieVar);
                }
                if (this.d0 && (getBackground() instanceof uo9)) {
                    ((uo9) getBackground()).a(aje.u0(aje.X5, wieVar));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = nm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += nm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = nm.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        File file;
        String str2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        xa7 xa7Var;
        String str3;
        v67 v67Var;
        nm0 nm0Var = this.a;
        yt5 yt5Var = null;
        if (nm0Var != null && (v67Var = nm0Var.g) != null) {
            str = v67Var.e;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            file = null;
        } else {
            file = new File(str);
        }
        if (document != null && (str3 = document.mime_type) != null) {
            str2 = str3.toLowerCase();
        } else {
            str2 = "";
        }
        if (k() && file != null && file.exists() && (str2.startsWith("image/") || str2.equals("video/mp4"))) {
            z = true;
        } else {
            z = false;
        }
        boolean j3 = xa7.j3(document);
        if (!z && !j3) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.P = z2;
        int M = nm.M(16.0f);
        if (this.Q) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.O = i3;
        if (this.P) {
            i3 += nm.M(21.0f);
        }
        this.N = i3;
        if (this.P) {
            i2 = nm.M(31.0f);
        } else {
            i2 = this.L;
        }
        int i4 = this.N;
        int i5 = this.M;
        this.H.o(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
            imageReceiver.b0(yt5.g(str), "86_86", null, null, document, 1);
        } else if (j3) {
            TLRPC.PhotoSize y = og4.y(document.thumbs, 320, false, null, true);
            hq9 hq9Var = this.W;
            if (hq9Var == null) {
                xa7Var = null;
            } else {
                xa7Var = hq9Var.a.t3;
            }
            imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
            if (y != null) {
                yt5Var = yt5.c(y, document);
            }
            yt5 yt5Var2 = yt5Var;
            BitmapDrawable i6 = xt5.i(document.thumbs);
            if (xa7Var == null) {
                xa7Var = this.a0;
            }
            imageReceiver.b0(yt5Var2, "86_86", i6, null, xa7Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public do9 getCaptionEditText() {
        return this.J.a;
    }

    @Override
    public int getObserverTag() {
        return this.K;
    }

    @Override
    public nm0 getRow() {
        return this.a;
    }

    @Override
    public final void h(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    public final TLRPC.Document i() {
        v67 v67Var;
        nm0 nm0Var = this.a;
        if (nm0Var != null && (v67Var = nm0Var.g) != null) {
            return v67Var.h;
        }
        return null;
    }

    @Override
    public final void j(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.H.n(true, min);
    }

    public final boolean k() {
        v67 v67Var;
        nm0 nm0Var = this.a;
        if (nm0Var != null && (v67Var = nm0Var.g) != null && v67Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        v67 v67Var;
        TLRPC.Document i4 = i();
        if (i4 == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int M = nm.M(f) + i;
        int M2 = nm.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = nm.q.x;
        }
        int M3 = (i2 - M) - nm.M(16.0f);
        if (this.Q) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(nm.M(15.0f));
        textPaint.setTypeface(nm.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(nm.M(13.0f));
        String D = og4.D(i4);
        if (TextUtils.isEmpty(D) && (v67Var = this.a.g) != null && !TextUtils.isEmpty(v67Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i4.size;
        if (j <= 0) {
            v67 v67Var2 = this.a.g;
            if (v67Var2 != null && !TextUtils.isEmpty(v67Var2.e)) {
                j = new File(this.a.g.e).length();
            } else {
                j = 0;
            }
        }
        this.V = new StaticLayout(nm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void m(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.m(boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
        this.H.l(this);
        this.I.H();
        m(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R = false;
        this.I.J();
        au3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        che textSelectionHelper;
        int i2;
        float f2;
        if (i() != null) {
            boolean z = this.P;
            wie wieVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = aje.u0(aje.re, wieVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, nm.M(10.0f), nm.M(86.0f) + this.O, nm.M(96.0f), nm.M(6.0f), nm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = nm.M(f) + i;
            this.x.setColor(aje.u0(aje.oe, wieVar));
            int M2 = nm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(aje.u0(aje.Yd, wieVar));
            StaticLayout staticLayout = this.U;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = nm.M(2.0f) + M2 + height;
            if (this.V != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.V.draw(canvas);
                canvas.restore();
            }
            if (this.W != null && (getParent() instanceof RecyclerView) && (textSelectionHelper = this.W.a.getTextSelectionHelper()) != null && textSelectionHelper.w()) {
                ((RecyclerView) getParent()).getClass();
                int U = RecyclerView.U(this);
                if (U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                    if (this.Q) {
                        i2 = 0;
                    } else {
                        i2 = this.c;
                    }
                    float M4 = nm.M(8.0f) + i2;
                    float M5 = nm.M(2.0f);
                    int width = getWidth();
                    if (this.Q) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - nm.M(8.0f);
                    if (this.P) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, nm.M(f2), nm.M(8.0f), nm.M(8.0f), this.s);
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2 = this.Q;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        int i7 = i3 - i;
        if (this.P) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        this.J.g(i6, i5, i7, nm.M(f));
        l();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.Q;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        int h = this.J.h(i4, i3, size);
        if (this.P) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        setMeasuredDimension(size, nm.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(aje.u0(aje.fg, this.r));
        jn9 jn9Var = this.J;
        if (jn9Var != null) {
            jn9Var.a();
        }
    }

    @Override
    public final void n(long j, long j2) {
    }
}

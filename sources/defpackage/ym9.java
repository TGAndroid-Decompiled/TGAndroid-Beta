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
public final class ym9 extends bm9 implements kvb, stb, lm9, qs3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final km9 G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public byte Q;
    public StaticLayout R;
    public StaticLayout S;
    public jp9 T;
    public k97 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final nvb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public ym9(int i, nvb nvbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = ul.M(10.0f);
        this.I = M;
        int M2 = ul.M(44.0f);
        this.J = M2;
        this.K = ul.M(16.0f);
        this.L = ul.M(16.0f);
        this.W = -1;
        this.b0 = qwb.b;
        this.n = i;
        this.r = nvbVar;
        setWillNotDraw(false);
        setMinimumHeight(ul.M(66.0f));
        this.H = ss3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, nvbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(ul.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(ul.M(6.0f));
        km9 km9Var = new km9(context, nvbVar, new he9(this, (byte) 2));
        this.G = km9Var;
        addView(km9Var.a, n0f.e(-2, -2, 51));
        updateColors();
    }

    @Override
    public final void C(boolean z) {
        n(true);
    }

    @Override
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.lg));
    }

    @Override
    public final void b() {
        this.G.i();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.G.c(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.b0;
        int i3 = qwb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                nvb nvbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = svb.w0(i, nvbVar);
                }
                if (this.a0 && (getBackground() instanceof vn9)) {
                    ((vn9) getBackground()).a(svb.w0(svb.d6, nvbVar));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override
    public final void e(int i) {
        int i2;
        int M = ul.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += ul.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = ul.M(31.0f);
        } else {
            i2 = this.I;
        }
        int i4 = this.K;
        int i5 = this.J;
        this.E.p(i4, i2, i4 + i5, i5 + i2);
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
        k97 k97Var;
        String str3;
        e57 e57Var;
        ql0 ql0Var = this.a;
        sr5 sr5Var = null;
        if (ql0Var != null && (e57Var = ql0Var.g) != null) {
            str = e57Var.e;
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
        boolean X2 = k97.X2(document);
        if (!z && !X2) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.M = z2;
        int M = ul.M(16.0f);
        if (this.N) {
            i = 0;
        } else {
            i = this.c;
        }
        int i3 = M + i;
        this.L = i3;
        if (this.M) {
            i3 += ul.M(21.0f);
        }
        this.K = i3;
        if (this.M) {
            i2 = ul.M(31.0f);
        } else {
            i2 = this.I;
        }
        int i4 = this.K;
        int i5 = this.J;
        this.E.p(i4, i2, i4 + i5, i5 + i2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, ul.M(10.0f), ul.M(86.0f), ul.M(86.0f));
            imageReceiver.d0(sr5.g(str), "86_86", null, null, document, 1);
        } else if (X2) {
            TLRPC.PhotoSize x = df4.x(document.thumbs, 320, false, null, true);
            jp9 jp9Var = this.T;
            if (jp9Var == null) {
                k97Var = null;
            } else {
                k97Var = jp9Var.a.r3;
            }
            imageReceiver.i0(this.L, ul.M(10.0f), ul.M(86.0f), ul.M(86.0f));
            if (x != null) {
                sr5Var = sr5.c(x, document);
            }
            sr5 sr5Var2 = sr5Var;
            BitmapDrawable i6 = rr5.i(document.thumbs);
            if (k97Var == null) {
                k97Var = this.U;
            }
            imageReceiver.d0(sr5Var2, "86_86", i6, null, k97Var, 1);
        } else {
            imageReceiver.f();
        }
    }

    @Override
    public en9 getCaptionEditText() {
        return this.G.a;
    }

    @Override
    public int getObserverTag() {
        return this.H;
    }

    @Override
    public ql0 getRow() {
        return this.a;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 <= 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.E.o(true, min);
    }

    public final TLRPC.Document i() {
        e57 e57Var;
        ql0 ql0Var = this.a;
        if (ql0Var != null && (e57Var = ql0Var.g) != null) {
            return e57Var.h;
        }
        return null;
    }

    @Override
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        e57 e57Var;
        ql0 ql0Var = this.a;
        if (ql0Var != null && (e57Var = ql0Var.g) != null && e57Var.a()) {
            return true;
        }
        return false;
    }

    public final void l() {
        int i;
        float f;
        int i2;
        int i3;
        e57 e57Var;
        TLRPC.Document i4 = i();
        if (i4 == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int M = ul.M(f) + i;
        int M2 = ul.M(40.0f);
        if (getMeasuredWidth() > 0) {
            i2 = getMeasuredWidth();
        } else {
            i2 = ul.q.x;
        }
        int M3 = (i2 - M) - ul.M(16.0f);
        if (this.N) {
            i3 = this.c;
        } else {
            i3 = 0;
        }
        int max = Math.max(M2, M3 - i3);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(ul.M(15.0f));
        textPaint.setTypeface(ul.o());
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(ul.M(13.0f));
        String C = df4.C(i4);
        if (TextUtils.isEmpty(C) && (e57Var = this.a.g) != null && !TextUtils.isEmpty(e57Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i4.size;
        if (j <= 0) {
            e57 e57Var2 = this.a.g;
            if (e57Var2 != null && !TextUtils.isEmpty(e57Var2.e)) {
                j = new File(this.a.g.e).length();
            } else {
                j = 0;
            }
        }
        this.S = new StaticLayout(ul.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    public final void n(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym9.n(boolean):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.m(this);
        this.F.I();
        n(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.K();
        ss3.q(this.n).v(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int height;
        ttb textSelectionHelper;
        int i2;
        float f2;
        if (i() != null) {
            boolean z = this.M;
            nvb nvbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int w0 = svb.w0(svb.xe, nvbVar);
                Paint paint = this.w;
                paint.setColor(w0);
                canvas.drawRoundRect(this.L, ul.M(10.0f), ul.M(86.0f) + this.L, ul.M(96.0f), ul.M(6.0f), ul.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = ul.M(f) + i;
            this.x.setColor(svb.w0(svb.ue, nvbVar));
            int M2 = ul.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(svb.w0(svb.ee, nvbVar));
            StaticLayout staticLayout = this.R;
            int i3 = 0;
            if (staticLayout == null) {
                height = 0;
            } else {
                height = staticLayout.getHeight();
            }
            int M3 = ul.M(2.0f) + M2 + height;
            if (this.S != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.S.draw(canvas);
                canvas.restore();
            }
            if (this.T != null && (getParent() instanceof RecyclerView) && (textSelectionHelper = this.T.a.getTextSelectionHelper()) != null && textSelectionHelper.w()) {
                ((RecyclerView) getParent()).getClass();
                int S = RecyclerView.S(this);
                if (S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                    if (this.N) {
                        i2 = 0;
                    } else {
                        i2 = this.c;
                    }
                    float M4 = ul.M(8.0f) + i2;
                    float M5 = ul.M(2.0f);
                    int width = getWidth();
                    if (this.N) {
                        i3 = this.c;
                    }
                    float M6 = (width - i3) - ul.M(8.0f);
                    if (this.M) {
                        f2 = 104.0f;
                    } else {
                        f2 = 64.0f;
                    }
                    canvas.drawRoundRect(M4, M5, M6, ul.M(f2), ul.M(8.0f), ul.M(8.0f), this.s);
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2 = this.N;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        int i7 = i3 - i;
        if (this.M) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        this.G.g(i6, i5, i7, ul.M(f));
        l();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.N;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        int h = this.G.h(i4, i3, size);
        if (this.M) {
            f = 106.0f;
        } else {
            f = 66.0f;
        }
        setMeasuredDimension(size, ul.M(f) + h);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ym9.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        this.s.setColor(svb.w0(svb.lg, this.r));
        km9 km9Var = this.G;
        if (km9Var != null) {
            km9Var.a();
        }
    }

    @Override
    public final void m(long j, long j2) {
    }
}

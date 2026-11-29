package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
public final class yn9 implements mpb, rlb {
    public static Paint U;
    public final AtomicReference E;
    public dn F;
    public final d86 G;
    public d86 H;
    public uc6 I;
    public k86 J;
    public j89 K;
    public boolean L;
    public isa M;
    public CharacterStyle N;
    public int O;
    public int P;
    public hn Q;
    public ym9 R;
    public final RectF S;
    public View T;
    public final zn9 a;
    public final StaticLayout b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final int h;
    public final int n;
    public boolean r;
    public final int s;
    public boolean w;
    public final ArrayList x;
    public final Stack y;

    public yn9(zn9 zn9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        wn9[] wn9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        wn9[] wn9VarArr2;
        ym9[] ym9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        rw3[] rw3VarArr;
        wn9[] wn9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = zn9Var;
        TextPaint textPaint2 = zn9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (um8.A(charSequence)) {
            for (wn9 wn9Var : (wn9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wn9.class)) {
                int i6 = wn9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    wn9Var.a(textPaint3);
                    fontMetricsInt = textPaint3.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        fontMetricsInt = fontMetricsInt2;
        z = false;
        if (z) {
            f2 = 0.85f;
        } else {
            f2 = 1.0f;
        }
        CharSequence n = uw3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((hn[]) spanned.getSpans(0, spanned.length(), hn.class)).length != 0 || ((rw3[]) spanned.getSpans(0, spanned.length(), rw3.class)).length != 0 || ((ym9[]) spanned.getSpans(0, spanned.length(), ym9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (hn hnVar : (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class)) {
                    hnVar.setPreserveFontMetrics(true);
                }
                for (rw3 rw3Var : (rw3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), rw3.class)) {
                    rw3Var.e = true;
                }
                for (ym9 ym9Var : (ym9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ym9.class)) {
                    if (ym9Var.a.a.s > 0) {
                        ym9Var.e = true;
                    }
                }
                int i7 = 0;
                while (i7 < spannableStringBuilder.length()) {
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '\n', i7);
                    if (indexOf >= 0) {
                        z2 = z3;
                    } else {
                        z2 = z4;
                    }
                    indexOf = z2 ? indexOf : spannableStringBuilder.length();
                    rd0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(i7, indexOf, hn.class);
                        int length = hnVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            hn hnVar2 = hnVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(hnVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                hnVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (rw3 rw3Var2 : (rw3[]) spannableStringBuilder.getSpans(i7, indexOf, rw3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(rw3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                rw3Var2.f = i5;
                            }
                        }
                        ym9[] ym9VarArr2 = (ym9[]) spannableStringBuilder.getSpans(i7, indexOf, ym9.class);
                        int length2 = ym9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            ym9 ym9Var2 = ym9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(ym9Var2);
                            ym9[] ym9VarArr3 = ym9VarArr2;
                            if (ym9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                ym9Var2.f = i5;
                            }
                            i10++;
                            ym9VarArr2 = ym9VarArr3;
                        }
                    } else {
                        textPaint = textPaint2;
                    }
                    if (!z2) {
                        break;
                    }
                    i7 = indexOf + 1;
                    textPaint2 = textPaint;
                    z3 = true;
                    z4 = false;
                }
                n = spannableStringBuilder;
            }
        }
        int d = ep9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            ym9[] ym9VarArr4 = (ym9[]) spanned2.getSpans(0, n.length(), ym9.class);
            if (ym9VarArr4.length > 0) {
                Arrays.sort(ym9VarArr4, new hc2(spanned2, (byte) 2));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = ym9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        ym9 ym9Var3 = ym9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(ym9Var3);
                        int spanEnd = spanned2.getSpanEnd(ym9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        yn9 yn9Var = ym9Var3.a.a;
                        if (yn9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, yn9Var.b.getText());
                        i11++;
                    } else {
                        this.s = ep9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (wn9 wn9Var2 : (wn9[]) ((Spanned) n).getSpans(0, n.length(), wn9.class)) {
                if ((wn9Var2.b & 15) == 14) {
                    wn9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            wn9[] wn9VarArr4 = (wn9[]) ((Spanned) n).getSpans(0, n.length(), wn9.class);
            int length4 = wn9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (wn9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = s67.f5(f, 0.0f, i, alignment, zn9Var.w, n, false);
        this.f = i;
        this.h = 0;
        for (int i13 = 0; i13 < this.b.getLineCount(); i13++) {
            this.f = Math.min(this.f, (int) Math.floor(this.b.getLineLeft(i13)));
            this.h = Math.max(this.h, (int) Math.ceil(this.b.getLineRight(i13)));
        }
        this.n = 0;
        if (this.b.getLineCount() > 0) {
            StaticLayout staticLayout = this.b;
            this.n = (int) Math.ceil(staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        d86 d86Var = null;
        isa.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (wn9 wn9Var3 : (wn9[]) spanned3.getSpans(0, spanned3.length(), wn9.class)) {
                int i14 = wn9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(wn9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(wn9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (d86Var == null) {
                            d86Var = new d86(true);
                            i2 = 0;
                            d86Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        d86Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -hm.L(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = hm.L(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + hm.L(f3);
                        } else {
                            i4 = i2;
                        }
                        d86Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, d86Var);
                    }
                }
            }
            if (d86Var != null) {
                d86Var.n = true;
                this.G = d86Var;
            }
        }
    }

    public static rd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        ym9[] ym9VarArr;
        ym9 ym9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            hn[] hnVarArr = (hn[]) spanned.getSpans(i, i2, hn.class);
            rw3[] rw3VarArr = (rw3[]) spanned.getSpans(i, i2, rw3.class);
            if (hnVarArr.length == 0 && rw3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = hnVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                hn hnVar = hnVarArr[i7];
                int spanStart = spanned.getSpanStart(hnVar);
                int min = Math.min(i2, spanned.getSpanEnd(hnVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, hnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (rw3 rw3Var : rw3VarArr) {
                int spanStart2 = spanned.getSpanStart(rw3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(rw3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, rw3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            ym9[] ym9VarArr2 = (ym9[]) spanned.getSpans(i, i2, ym9.class);
            if (ym9VarArr2.length > 0) {
                ym9VarArr = null;
                for (ym9 ym9Var2 : ym9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(ym9Var2);
                    if (ym9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (ym9VarArr == null) {
                            ym9VarArr = new ym9[i5];
                        }
                        ym9VarArr[spanStart3 - i] = ym9Var2;
                    }
                }
            } else {
                ym9VarArr = null;
            }
            if (iArr != null || ym9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (ym9VarArr == null) {
                        ym9Var = null;
                    } else {
                        ym9Var = ym9VarArr[i11];
                    }
                    if (ym9Var != null) {
                        wm9 wm9Var = ym9Var.a;
                        yn9 yn9Var = wm9Var.a;
                        yn9 yn9Var2 = wm9Var.a;
                        if (yn9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) yn9Var2.b.getText();
                            rd0 s = s(spanned2, 0, spanned2.length(), yn9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(ym9Var));
                        }
                    }
                    if (iArr == null) {
                        i3 = 0;
                    } else {
                        i3 = iArr[i11];
                    }
                    if (i3 > i10) {
                        obj.a++;
                        obj.b++;
                        i10 = i3;
                    } else {
                        int codePointAt = Character.codePointAt(spanned, i10);
                        if (!Character.isWhitespace(codePointAt)) {
                            obj.b++;
                        }
                        i10 += Character.charCount(codePointAt);
                    }
                }
            }
        }
        return obj;
    }

    @Override
    public final Layout a() {
        return this.b;
    }

    @Override
    public final int b() {
        return this.s;
    }

    @Override
    public final Rect c() {
        return null;
    }

    @Override
    public final void d(Canvas canvas, View view) {
        int i;
        int i2;
        View view2;
        boolean z;
        int i3;
        canvas.save();
        canvas.translate(-n(), 0.0f);
        zn9 zn9Var = this.a;
        boolean D = zn9Var.D();
        TextPaint textPaint = zn9Var.w;
        if (D) {
            i = brb.Wc;
        } else {
            i = brb.Vc;
        }
        int v0 = brb.v0(i, zn9Var.D);
        textPaint.setColor(v0);
        if (zn9Var.D()) {
            i2 = brb.Yc;
        } else {
            i2 = brb.Xc;
        }
        textPaint.linkColor = brb.v0(i2, zn9Var.D);
        d86 d86Var = this.G;
        if (d86Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(d86.c());
            }
            U.setColor((zn9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(d86Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        k86 k86Var = this.J;
        if (k86Var != null && k86Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        isa.g(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        ssa.a(canvas, staticLayout2);
        if (!zn9Var.E()) {
            hn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = zn9Var.V;
        if (f > 0.0f) {
            s67 s67Var = zn9Var.b;
            if (!zn9Var.O && (s67Var == null || !ye7.t1(zn9Var.a).j4.z(s67Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                uc6 uc6Var = new uc6();
                this.I = uc6Var;
                uc6Var.D = true;
                d86 d86Var2 = new d86(true);
                this.H = d86Var2;
                d86Var2.c = true;
                this.I.l(d86Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                d86 d86Var3 = this.H;
                d86Var3.n = true;
                d86Var3.a();
                this.I.k();
            }
            uc6 uc6Var2 = this.I;
            if (z) {
                if (uc6Var2.d() || this.I.c()) {
                    uc6 uc6Var3 = this.I;
                    uc6Var3.b = -1L;
                    uc6Var3.c = -1L;
                }
            } else if (!uc6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (zn9Var.D()) {
                i3 = brb.Yc;
            } else {
                i3 = brb.Xc;
            }
            int v02 = brb.v0(i3, zn9Var.D);
            this.I.g(brb.p1(0.05f, v02), brb.p1(0.15f, v02), brb.p1(0.1f, v02), brb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(ym9 ym9Var, float f, float f2) {
        float L = hm.L(8.0f);
        RectF rectF = ym9Var.c;
        if (f < rectF.left - L || f >= rectF.right + L || f2 < rectF.top - L || f2 >= rectF.bottom + L) {
            StaticLayout staticLayout = this.b;
            ym9 ym9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                ym9[] ym9VarArr = (ym9[]) spanned.getSpans(0, spanned.length(), ym9.class);
                if (ym9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(ym9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(ym9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            ym9Var2 = ym9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (ym9Var != ym9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void f(View view) {
        View view2 = this.T;
        if (view2 == view && view2 != null) {
            this.T = null;
            hn.release((View) null, this.F);
            this.F = null;
            k86 k86Var = this.J;
            if (k86Var != null) {
                k86Var.c = null;
            }
            ym9[] p = p();
            if (p != null) {
                for (ym9 ym9Var : p) {
                    View view3 = this.T;
                    ym9Var.h = null;
                    ym9Var.a.a.f(view3);
                }
            }
        }
    }

    @Override
    public final void g(int i) {
        this.e = i;
    }

    @Override
    public final CharSequence getPrefix() {
        return null;
    }

    @Override
    public final int getRow() {
        return this.e;
    }

    @Override
    public final CharSequence getText() {
        if (a() == null) {
            return null;
        }
        return a().getText();
    }

    @Override
    public final int getX() {
        return this.c;
    }

    @Override
    public final int getY() {
        return this.d;
    }

    @Override
    public final void h(int i) {
        this.d = i;
    }

    @Override
    public final void i(View view) {
        boolean z;
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                f(view2);
            }
            this.T = view;
            if (this.a.v && !this.w) {
                z = true;
            } else {
                z = false;
            }
            this.F = hn.update(0, view, z, this.F, this.b);
            k86 k86Var = this.J;
            if (k86Var != null) {
                k86Var.c = this.T;
            }
            ym9[] p = p();
            if (p != null) {
                for (ym9 ym9Var : p) {
                    View view3 = this.T;
                    ym9Var.h = view3;
                    ym9Var.a.a(view3);
                }
            }
        }
    }

    @Override
    public final void j(int i) {
        this.c = i;
    }

    public final void k() {
        j89 j89Var = this.K;
        if (j89Var != null) {
            hm.r(j89Var);
            this.K = null;
        }
    }

    public final void l(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn9.l(android.text.style.CharacterStyle, boolean):void");
    }

    public final void m(Canvas canvas, int i, float f) {
        int i2;
        int i3;
        canvas.save();
        canvas.translate(-n(), 0.0f);
        zn9 zn9Var = this.a;
        boolean D = zn9Var.D();
        TextPaint textPaint = zn9Var.w;
        if (D) {
            i2 = brb.Wc;
        } else {
            i2 = brb.Vc;
        }
        int v0 = brb.v0(i2, zn9Var.D);
        textPaint.setColor(v0);
        if (zn9Var.D()) {
            i3 = brb.Yc;
        } else {
            i3 = brb.Xc;
        }
        textPaint.linkColor = brb.v0(i3, zn9Var.D);
        zk7.b(canvas, this.b, i, f, new cg(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, nm9 nm9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                nm9Var.a = staticLayout;
                nm9Var.b = spanStart;
                nm9Var.c = spanEnd;
                nm9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final ym9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (ym9[]) spanned.getSpans(0, spanned.length(), ym9.class);
    }

    public final int q() {
        return Math.max(0, this.n - this.f);
    }

    public final int r() {
        return Math.max(0, this.h - this.f);
    }

    public final boolean t(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        wn9 wn9Var;
        wn9 wn9Var2;
        int spanEnd;
        wn9 wn9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        zn9 zn9Var = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.M = null;
            this.N = null;
            this.Q = null;
            this.R = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                isa isaVar = (isa) obj;
                if (isaVar.getBounds().contains(n, y)) {
                    this.M = isaVar;
                    return true;
                }
            }
            ym9[] p = p();
            if (p != null) {
                for (ym9 ym9Var : p) {
                    if (e(ym9Var, n, y)) {
                        wm9 wm9Var = ym9Var.a;
                        if (wm9Var.b) {
                            return true;
                        }
                        this.R = ym9Var;
                        this.L = false;
                        wm9Var.n(true);
                        View view = this.T;
                        if (view != null) {
                            view.invalidate();
                        }
                        u();
                        return true;
                    }
                }
            }
            if ((staticLayout.getText() instanceof Spannable) && y >= 0 && y < staticLayout.getHeight()) {
                int lineForVertical = staticLayout.getLineForVertical(y);
                float lineLeft = staticLayout.getLineLeft(lineForVertical);
                float lineWidth = staticLayout.getLineWidth(lineForVertical) + lineLeft;
                float f = n;
                if (f >= lineLeft && f <= lineWidth) {
                    int offsetForHorizontal = staticLayout.getOffsetForHorizontal(lineForVertical, f);
                    Spannable spannable = (Spannable) staticLayout.getText();
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr != null && clickableSpanArr.length > 0) {
                        ClickableSpan clickableSpan = clickableSpanArr[0];
                        this.N = clickableSpan;
                        this.O = spannable.getSpanStart(clickableSpan);
                        this.P = spannable.getSpanEnd(this.N);
                        this.L = false;
                        o86 o86Var = new o86(this.N, zn9Var.D, f, y, 0);
                        d86 b = o86Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        k86 k86Var = this.J;
                        if (k86Var == null) {
                            k86Var = new k86(this.T);
                            this.J = k86Var;
                        }
                        k86Var.a(o86Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    wn9[] wn9VarArr = (wn9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, wn9.class);
                    if (wn9VarArr != null) {
                        int length = wn9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            wn9Var = wn9VarArr[i3];
                            if (TLObject.hasFlag(wn9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    wn9Var = null;
                    if (wn9Var != null) {
                        int spanStart2 = spannable.getSpanStart(wn9Var);
                        int spanEnd2 = spannable.getSpanEnd(wn9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            wn9[] wn9VarArr2 = (wn9[]) spannable.getSpans(i4, i4, wn9.class);
                            int length2 = wn9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    wn9Var3 = wn9VarArr2[i5];
                                    if (TLObject.hasFlag(wn9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    wn9Var3 = null;
                                    break;
                                }
                            }
                            if (wn9Var3 == null || (spanStart = spannable.getSpanStart(wn9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            wn9[] wn9VarArr3 = (wn9[]) spannable.getSpans(spanEnd2, spanEnd2, wn9.class);
                            int length3 = wn9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    wn9Var2 = wn9VarArr3[i6];
                                    if (TLObject.hasFlag(wn9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    wn9Var2 = null;
                                    break;
                                }
                            }
                            if (wn9Var2 == null || (spanEnd = spannable.getSpanEnd(wn9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = wn9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        o86 o86Var2 = new o86(wn9Var, zn9Var.D, f, y, 0);
                        d86 b2 = o86Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        k86 k86Var2 = this.J;
                        if (k86Var2 == null) {
                            k86Var2 = new k86(this.T);
                            this.J = k86Var2;
                        }
                        k86Var2.a(o86Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    hn[] hnVarArr = (hn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hn.class);
                    if (hnVarArr != null && hnVarArr.length > 0) {
                        this.Q = hnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            ym9 ym9Var2 = this.R;
            if (ym9Var2 != null) {
                if (e(ym9Var2, n, y)) {
                    return true;
                }
                k();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.R != null) {
                k();
                ym9 ym9Var3 = this.R;
                this.R = null;
                ym9Var3.a.n(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    bd2 bd2Var = zn9Var.E;
                    vc2 vc2Var = zn9Var.F;
                    if (bd2Var != null && vc2Var != null) {
                        vc2Var.I0(bd2Var, ym9Var3.b);
                    }
                    z = false;
                } else {
                    z = false;
                }
                this.L = z;
                return true;
            } else if (this.M != null) {
                float width = staticLayout.getWidth();
                float height = staticLayout.getHeight();
                float sqrt = (float) Math.sqrt((height * height) + (width * width));
                View view5 = this.T;
                this.M.q = new xn9(this, view5, zn9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((isa) obj2).j(n, y, sqrt, false);
                }
                if (view5 != null) {
                    view5.playSoundEffect(0);
                }
                this.M = null;
                return true;
            } else if (this.N != null) {
                k();
                if (!this.L) {
                    l(this.N, false);
                }
                k86 k86Var3 = this.J;
                if (k86Var3 != null) {
                    k86Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                hn hnVar = this.Q;
                if (hnVar == null) {
                    return false;
                }
                this.Q = null;
                bd2 bd2Var2 = zn9Var.E;
                vc2 vc2Var2 = zn9Var.F;
                if (bd2Var2 != null && vc2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    vc2Var2.A1(hnVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.M = null;
            this.Q = null;
            if (this.R != null) {
                k();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
            }
            if (this.N != null) {
                k();
                k86 k86Var4 = this.J;
                if (k86Var4 != null) {
                    k86Var4.e(true);
                }
                this.N = null;
                this.L = false;
                return false;
            }
        }
        return false;
    }

    public final void u() {
        k();
        j89 j89Var = new j89(this, (byte) 15);
        this.K = j89Var;
        hm.d3(j89Var, ViewConfiguration.getLongPressTimeout());
    }

    public yn9(zn9 zn9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(zn9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public yn9(zn9 zn9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(zn9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}

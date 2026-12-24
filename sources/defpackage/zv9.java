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
public final class zv9 implements azb, gvb {
    public static Paint U;
    public final AtomicReference E;
    public xm F;
    public final kd6 G;
    public kd6 H;
    public ci6 I;
    public rd6 J;
    public j69 K;
    public boolean L;
    public d1b M;
    public CharacterStyle N;
    public int O;
    public int P;
    public bn Q;
    public zu9 R;
    public final RectF S;
    public View T;
    public final aw9 a;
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

    public zv9(aw9 aw9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        xv9[] xv9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        xv9[] xv9VarArr2;
        zu9[] zu9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        py3[] py3VarArr;
        xv9[] xv9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = aw9Var;
        TextPaint textPaint2 = aw9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (vu8.B(charSequence)) {
            for (xv9 xv9Var : (xv9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), xv9.class)) {
                int i6 = xv9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    xv9Var.a(textPaint3);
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
        CharSequence n = sy3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((bn[]) spanned.getSpans(0, spanned.length(), bn.class)).length != 0 || ((py3[]) spanned.getSpans(0, spanned.length(), py3.class)).length != 0 || ((zu9[]) spanned.getSpans(0, spanned.length(), zu9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (bn bnVar : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    bnVar.setPreserveFontMetrics(true);
                }
                for (py3 py3Var : (py3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), py3.class)) {
                    py3Var.e = true;
                }
                for (zu9 zu9Var : (zu9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zu9.class)) {
                    if (zu9Var.a.a.s > 0) {
                        zu9Var.e = true;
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
                    ae0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(i7, indexOf, bn.class);
                        int length = bnVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            bn bnVar2 = bnVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                bnVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (py3 py3Var2 : (py3[]) spannableStringBuilder.getSpans(i7, indexOf, py3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(py3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                py3Var2.f = i5;
                            }
                        }
                        zu9[] zu9VarArr2 = (zu9[]) spannableStringBuilder.getSpans(i7, indexOf, zu9.class);
                        int length2 = zu9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            zu9 zu9Var2 = zu9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(zu9Var2);
                            zu9[] zu9VarArr3 = zu9VarArr2;
                            if (zu9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                zu9Var2.f = i5;
                            }
                            i10++;
                            zu9VarArr2 = zu9VarArr3;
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
        int d = fx9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            zu9[] zu9VarArr4 = (zu9[]) spanned2.getSpans(0, n.length(), zu9.class);
            if (zu9VarArr4.length > 0) {
                Arrays.sort(zu9VarArr4, new kn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = zu9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        zu9 zu9Var3 = zu9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(zu9Var3);
                        int spanEnd = spanned2.getSpanEnd(zu9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        zv9 zv9Var = zu9Var3.a.a;
                        if (zv9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, zv9Var.b.getText());
                        i11++;
                    } else {
                        this.s = fx9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (xv9 xv9Var2 : (xv9[]) ((Spanned) n).getSpans(0, n.length(), xv9.class)) {
                if ((xv9Var2.b & 15) == 14) {
                    xv9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            xv9[] xv9VarArr4 = (xv9[]) ((Spanned) n).getSpans(0, n.length(), xv9.class);
            int length4 = xv9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (xv9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = fc7.r5(n, aw9Var.w, i, f, 0.0f, false, alignment, false);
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
        kd6 kd6Var = null;
        d1b.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (xv9 xv9Var3 : (xv9[]) spanned3.getSpans(0, spanned3.length(), xv9.class)) {
                int i14 = xv9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(xv9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(xv9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (kd6Var == null) {
                            kd6Var = new kd6(true);
                            i2 = 0;
                            kd6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        kd6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -bm.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = bm.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + bm.M(f3);
                        } else {
                            i4 = i2;
                        }
                        kd6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, kd6Var);
                    }
                }
            }
            if (kd6Var != null) {
                kd6Var.n = true;
                this.G = kd6Var;
            }
        }
    }

    public static ae0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        zu9[] zu9VarArr;
        zu9 zu9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            bn[] bnVarArr = (bn[]) spanned.getSpans(i, i2, bn.class);
            py3[] py3VarArr = (py3[]) spanned.getSpans(i, i2, py3.class);
            if (bnVarArr.length == 0 && py3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = bnVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                bn bnVar = bnVarArr[i7];
                int spanStart = spanned.getSpanStart(bnVar);
                int min = Math.min(i2, spanned.getSpanEnd(bnVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, bnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (py3 py3Var : py3VarArr) {
                int spanStart2 = spanned.getSpanStart(py3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(py3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, py3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            zu9[] zu9VarArr2 = (zu9[]) spanned.getSpans(i, i2, zu9.class);
            if (zu9VarArr2.length > 0) {
                zu9VarArr = null;
                for (zu9 zu9Var2 : zu9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(zu9Var2);
                    if (zu9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (zu9VarArr == null) {
                            zu9VarArr = new zu9[i5];
                        }
                        zu9VarArr[spanStart3 - i] = zu9Var2;
                    }
                }
            } else {
                zu9VarArr = null;
            }
            if (iArr != null || zu9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (zu9VarArr == null) {
                        zu9Var = null;
                    } else {
                        zu9Var = zu9VarArr[i11];
                    }
                    if (zu9Var != null) {
                        xu9 xu9Var = zu9Var.a;
                        zv9 zv9Var = xu9Var.a;
                        zv9 zv9Var2 = xu9Var.a;
                        if (zv9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) zv9Var2.b.getText();
                            ae0 s = s(spanned2, 0, spanned2.length(), zv9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(zu9Var));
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
        aw9 aw9Var = this.a;
        boolean D = aw9Var.D();
        TextPaint textPaint = aw9Var.w;
        if (D) {
            i = p0c.Qc;
        } else {
            i = p0c.Pc;
        }
        int u0 = p0c.u0(i, aw9Var.D);
        textPaint.setColor(u0);
        if (aw9Var.D()) {
            i2 = p0c.Sc;
        } else {
            i2 = p0c.Rc;
        }
        textPaint.linkColor = p0c.u0(i2, aw9Var.D);
        kd6 kd6Var = this.G;
        if (kd6Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(kd6.c());
            }
            U.setColor((aw9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(kd6Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        rd6 rd6Var = this.J;
        if (rd6Var != null && rd6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        d1b.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        n1b.a(canvas, staticLayout2);
        if (!aw9Var.E()) {
            bn.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = aw9Var.V;
        if (f > 0.0f) {
            fc7 fc7Var = aw9Var.b;
            if (!aw9Var.O && (fc7Var == null || !pk7.u1(aw9Var.a).l4.A(fc7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                ci6 ci6Var = new ci6();
                this.I = ci6Var;
                ci6Var.D = true;
                kd6 kd6Var2 = new kd6(true);
                this.H = kd6Var2;
                kd6Var2.c = true;
                this.I.m(kd6Var2);
                this.I.k(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                kd6 kd6Var3 = this.H;
                kd6Var3.n = true;
                kd6Var3.a();
                this.I.l();
            }
            ci6 ci6Var2 = this.I;
            if (z) {
                if (ci6Var2.d() || this.I.c()) {
                    ci6 ci6Var3 = this.I;
                    ci6Var3.b = -1L;
                    ci6Var3.c = -1L;
                }
            } else if (!ci6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (aw9Var.D()) {
                i3 = p0c.Sc;
            } else {
                i3 = p0c.Rc;
            }
            int u02 = p0c.u0(i3, aw9Var.D);
            this.I.h(p0c.p1(0.05f, u02), p0c.p1(0.15f, u02), p0c.p1(0.1f, u02), p0c.p1(0.3f, u02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(zu9 zu9Var, float f, float f2) {
        float M = bm.M(8.0f);
        RectF rectF = zu9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            zu9 zu9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                zu9[] zu9VarArr = (zu9[]) spanned.getSpans(0, spanned.length(), zu9.class);
                if (zu9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(zu9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(zu9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            zu9Var2 = zu9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (zu9Var != zu9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        j69 j69Var = this.K;
        if (j69Var != null) {
            bm.r(j69Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv9.g(android.text.style.CharacterStyle, boolean):void");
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
    public final void h(View view) {
        View view2 = this.T;
        if (view2 == view && view2 != null) {
            this.T = null;
            bn.release((View) null, this.F);
            this.F = null;
            rd6 rd6Var = this.J;
            if (rd6Var != null) {
                rd6Var.c = null;
            }
            zu9[] p = p();
            if (p != null) {
                for (zu9 zu9Var : p) {
                    View view3 = this.T;
                    zu9Var.h = null;
                    zu9Var.a.a.h(view3);
                }
            }
        }
    }

    @Override
    public final void i(int i) {
        this.e = i;
    }

    @Override
    public final void j(int i) {
        this.d = i;
    }

    @Override
    public final void k(View view) {
        boolean z;
        View view2 = this.T;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.T = view;
            if (this.a.v && !this.w) {
                z = true;
            } else {
                z = false;
            }
            this.F = bn.update(0, view, z, this.F, this.b);
            rd6 rd6Var = this.J;
            if (rd6Var != null) {
                rd6Var.c = this.T;
            }
            zu9[] p = p();
            if (p != null) {
                for (zu9 zu9Var : p) {
                    zu9Var.a(this.T);
                }
            }
        }
    }

    @Override
    public final void l(int i) {
        this.c = i;
    }

    public final void m(Canvas canvas, int i, float f) {
        int i2;
        int i3;
        canvas.save();
        canvas.translate(-n(), 0.0f);
        aw9 aw9Var = this.a;
        boolean D = aw9Var.D();
        TextPaint textPaint = aw9Var.w;
        if (D) {
            i2 = p0c.Qc;
        } else {
            i2 = p0c.Pc;
        }
        int u0 = p0c.u0(i2, aw9Var.D);
        textPaint.setColor(u0);
        if (aw9Var.D()) {
            i3 = p0c.Sc;
        } else {
            i3 = p0c.Rc;
        }
        textPaint.linkColor = p0c.u0(i3, aw9Var.D);
        lq7.b(canvas, this.b, i, f, new wf(this, this.T, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, ou9 ou9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                ou9Var.a = staticLayout;
                ou9Var.b = spanStart;
                ou9Var.c = spanEnd;
                ou9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final zu9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (zu9[]) spanned.getSpans(0, spanned.length(), zu9.class);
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
        xv9 xv9Var;
        xv9 xv9Var2;
        int spanEnd;
        xv9 xv9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        aw9 aw9Var = this.a;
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
                d1b d1bVar = (d1b) obj;
                if (d1bVar.getBounds().contains(n, y)) {
                    this.M = d1bVar;
                    return true;
                }
            }
            zu9[] p = p();
            if (p != null) {
                for (zu9 zu9Var : p) {
                    if (e(zu9Var, n, y)) {
                        xu9 xu9Var = zu9Var.a;
                        if (xu9Var.b) {
                            return true;
                        }
                        this.R = zu9Var;
                        this.L = false;
                        xu9Var.m(true);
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
                        vd6 vd6Var = new vd6(this.N, aw9Var.D, f, y, 0);
                        kd6 b = vd6Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        rd6 rd6Var = this.J;
                        if (rd6Var == null) {
                            rd6Var = new rd6(this.T);
                            this.J = rd6Var;
                        }
                        rd6Var.a(vd6Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    xv9[] xv9VarArr = (xv9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, xv9.class);
                    if (xv9VarArr != null) {
                        int length = xv9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            xv9Var = xv9VarArr[i3];
                            if (TLObject.hasFlag(xv9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    xv9Var = null;
                    if (xv9Var != null) {
                        int spanStart2 = spannable.getSpanStart(xv9Var);
                        int spanEnd2 = spannable.getSpanEnd(xv9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            xv9[] xv9VarArr2 = (xv9[]) spannable.getSpans(i4, i4, xv9.class);
                            int length2 = xv9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    xv9Var3 = xv9VarArr2[i5];
                                    if (TLObject.hasFlag(xv9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    xv9Var3 = null;
                                    break;
                                }
                            }
                            if (xv9Var3 == null || (spanStart = spannable.getSpanStart(xv9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            xv9[] xv9VarArr3 = (xv9[]) spannable.getSpans(spanEnd2, spanEnd2, xv9.class);
                            int length3 = xv9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    xv9Var2 = xv9VarArr3[i6];
                                    if (TLObject.hasFlag(xv9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    xv9Var2 = null;
                                    break;
                                }
                            }
                            if (xv9Var2 == null || (spanEnd = spannable.getSpanEnd(xv9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = xv9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        vd6 vd6Var2 = new vd6(xv9Var, aw9Var.D, f, y, 0);
                        kd6 b2 = vd6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        rd6 rd6Var2 = this.J;
                        if (rd6Var2 == null) {
                            rd6Var2 = new rd6(this.T);
                            this.J = rd6Var2;
                        }
                        rd6Var2.a(vd6Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    bn[] bnVarArr = (bn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bn.class);
                    if (bnVarArr != null && bnVarArr.length > 0) {
                        this.Q = bnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            zu9 zu9Var2 = this.R;
            if (zu9Var2 != null) {
                if (e(zu9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.R != null) {
                f();
                zu9 zu9Var3 = this.R;
                this.R = null;
                zu9Var3.a.m(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    yd2 yd2Var = aw9Var.E;
                    rd2 rd2Var = aw9Var.F;
                    if (yd2Var != null && rd2Var != null) {
                        rd2Var.R0(yd2Var, zu9Var3.b);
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
                this.M.q = new yv9(this, view5, aw9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((d1b) obj2).j(n, y, sqrt, false);
                }
                if (view5 != null) {
                    view5.playSoundEffect(0);
                }
                this.M = null;
                return true;
            } else if (this.N != null) {
                f();
                if (!this.L) {
                    g(this.N, false);
                }
                rd6 rd6Var3 = this.J;
                if (rd6Var3 != null) {
                    rd6Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                bn bnVar = this.Q;
                if (bnVar == null) {
                    return false;
                }
                this.Q = null;
                yd2 yd2Var2 = aw9Var.E;
                rd2 rd2Var2 = aw9Var.F;
                if (yd2Var2 != null && rd2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    rd2Var2.K1(bnVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.M = null;
            this.Q = null;
            if (this.R != null) {
                f();
                this.R.a.m(false);
                this.R = null;
                this.L = false;
            }
            if (this.N != null) {
                f();
                rd6 rd6Var4 = this.J;
                if (rd6Var4 != null) {
                    rd6Var4.e(true);
                }
                this.N = null;
                this.L = false;
                return false;
            }
        }
        return false;
    }

    public final void u() {
        f();
        j69 j69Var = new j69(this, (byte) 29);
        this.K = j69Var;
        bm.h3(j69Var, ViewConfiguration.getLongPressTimeout());
    }

    public zv9(aw9 aw9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(aw9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public zv9(aw9 aw9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(aw9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}

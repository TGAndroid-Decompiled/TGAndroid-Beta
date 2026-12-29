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
public final class wu9 implements ike, vge {
    public static Paint X;
    public final AtomicReference H;
    public jn I;
    public final ed6 J;
    public ed6 K;
    public uh6 L;
    public ld6 M;
    public um9 N;
    public boolean O;
    public kza P;
    public CharacterStyle Q;
    public int R;
    public int S;
    public nn T;
    public wt9 U;
    public final RectF V;
    public View W;
    public final xu9 a;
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

    public wu9(xu9 xu9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        boolean z;
        float f2;
        uu9[] uu9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        uu9[] uu9VarArr2;
        wt9[] wt9VarArr;
        SpannableStringBuilder spannableStringBuilder;
        boolean z2;
        Class<nn> cls;
        int i5;
        lz3[] lz3VarArr;
        uu9[] uu9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.H = new AtomicReference();
        this.V = new RectF();
        this.a = xu9Var;
        TextPaint textPaint = xu9Var.w;
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (charSequence instanceof Spanned) {
            for (uu9 uu9Var : (uu9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), uu9.class)) {
                int i6 = uu9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint2 = new TextPaint(textPaint);
                    uu9Var.a(textPaint2);
                    fontMetricsInt = textPaint2.getFontMetricsInt();
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            f2 = 0.85f;
        } else {
            f2 = 1.0f;
        }
        CharSequence n = oz3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            Class<nn> cls2 = nn.class;
            if (((nn[]) spanned.getSpans(0, spanned.length(), cls2)).length != 0 || ((lz3[]) spanned.getSpans(0, spanned.length(), lz3.class)).length != 0 || ((wt9[]) spanned.getSpans(0, spanned.length(), wt9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                for (nn nnVar : (nn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), cls2)) {
                    nnVar.setPreserveFontMetrics(true);
                }
                for (lz3 lz3Var : (lz3[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), lz3.class)) {
                    lz3Var.e = true;
                }
                for (wt9 wt9Var : (wt9[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), wt9.class)) {
                    if (wt9Var.a.a.s > 0) {
                        wt9Var.e = true;
                    }
                }
                int i7 = 0;
                while (true) {
                    if (i7 < spannableStringBuilder2.length()) {
                        int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder2, '\n', i7);
                        if (indexOf >= 0) {
                            z2 = z3;
                        } else {
                            z2 = z4;
                        }
                        indexOf = z2 ? indexOf : spannableStringBuilder2.length();
                        qe0 s = s(spannableStringBuilder2, i7, indexOf, textPaint);
                        int i8 = s.b;
                        if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                            nn[] nnVarArr = (nn[]) spannableStringBuilder2.getSpans(i7, indexOf, cls2);
                            int length = nnVarArr.length;
                            int i9 = 0;
                            while (i9 < length) {
                                nn nnVar2 = nnVarArr[i9];
                                Class<nn> cls3 = cls2;
                                int spanStart = spannableStringBuilder2.getSpanStart(nnVar2);
                                if (spanStart >= i7 && spanStart < indexOf) {
                                    nnVar2.setMinimumLineHeight(i5);
                                }
                                i9++;
                                cls2 = cls3;
                            }
                            cls = cls2;
                            for (lz3 lz3Var2 : (lz3[]) spannableStringBuilder2.getSpans(i7, indexOf, lz3.class)) {
                                int spanStart2 = spannableStringBuilder2.getSpanStart(lz3Var2);
                                if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                    lz3Var2.f = i5;
                                }
                            }
                            wt9[] wt9VarArr2 = (wt9[]) spannableStringBuilder2.getSpans(i7, indexOf, wt9.class);
                            int length2 = wt9VarArr2.length;
                            int i10 = 0;
                            while (i10 < length2) {
                                wt9 wt9Var2 = wt9VarArr2[i10];
                                int spanStart3 = spannableStringBuilder2.getSpanStart(wt9Var2);
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                if (wt9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                    wt9Var2.f = i5;
                                }
                                i10++;
                                spannableStringBuilder2 = spannableStringBuilder3;
                            }
                            spannableStringBuilder = spannableStringBuilder2;
                        } else {
                            spannableStringBuilder = spannableStringBuilder2;
                            cls = cls2;
                        }
                        if (!z2) {
                            break;
                        }
                        i7 = indexOf + 1;
                        cls2 = cls;
                        spannableStringBuilder2 = spannableStringBuilder;
                        z3 = true;
                        z4 = false;
                    } else {
                        spannableStringBuilder = spannableStringBuilder2;
                        break;
                    }
                }
                n = spannableStringBuilder;
            }
        }
        int d = dw9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            wt9[] wt9VarArr3 = (wt9[]) spanned2.getSpans(0, n.length(), wt9.class);
            if (wt9VarArr3.length > 0) {
                Arrays.sort(wt9VarArr3, new wn(spanned2, (byte) 3));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(n);
                int length3 = wt9VarArr3.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        wt9 wt9Var3 = wt9VarArr3[i11];
                        int spanStart4 = spanned2.getSpanStart(wt9Var3);
                        int spanEnd = spanned2.getSpanEnd(wt9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        wu9 wu9Var = wt9Var3.a.a;
                        if (wu9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder4.replace(spanStart4, spanEnd, wu9Var.b.getText());
                        i11++;
                    } else {
                        this.s = dw9.d(spannableStringBuilder4);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (uu9 uu9Var2 : (uu9[]) ((Spanned) n).getSpans(0, n.length(), uu9.class)) {
                if ((uu9Var2.b & 15) == 14) {
                    uu9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            uu9[] uu9VarArr4 = (uu9[]) ((Spanned) n).getSpans(0, n.length(), uu9.class);
            int length4 = uu9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (uu9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = dc7.v5(n, xu9Var.w, i, f, 0.0f, false, alignment, false);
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
        ed6 ed6Var = null;
        kza.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (uu9 uu9Var3 : (uu9[]) spanned3.getSpans(0, spanned3.length(), uu9.class)) {
                int i14 = uu9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(uu9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(uu9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (ed6Var == null) {
                            ed6Var = new ed6(true);
                            i2 = 0;
                            ed6Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        ed6Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -nm.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = nm.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + nm.M(f3);
                        } else {
                            i4 = i2;
                        }
                        ed6Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, ed6Var);
                    }
                }
            }
            if (ed6Var != null) {
                ed6Var.n = true;
                this.J = ed6Var;
            }
        }
    }

    public static qe0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        wt9[] wt9VarArr;
        wt9 wt9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            nn[] nnVarArr = (nn[]) spanned.getSpans(i, i2, nn.class);
            lz3[] lz3VarArr = (lz3[]) spanned.getSpans(i, i2, lz3.class);
            if (nnVarArr.length == 0 && lz3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = nnVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                nn nnVar = nnVarArr[i7];
                int spanStart = spanned.getSpanStart(nnVar);
                int min = Math.min(i2, spanned.getSpanEnd(nnVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, nnVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (lz3 lz3Var : lz3VarArr) {
                int spanStart2 = spanned.getSpanStart(lz3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(lz3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, lz3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            wt9[] wt9VarArr2 = (wt9[]) spanned.getSpans(i, i2, wt9.class);
            if (wt9VarArr2.length > 0) {
                wt9VarArr = null;
                for (wt9 wt9Var2 : wt9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(wt9Var2);
                    if (wt9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (wt9VarArr == null) {
                            wt9VarArr = new wt9[i5];
                        }
                        wt9VarArr[spanStart3 - i] = wt9Var2;
                    }
                }
            } else {
                wt9VarArr = null;
            }
            if (iArr != null || wt9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (wt9VarArr == null) {
                        wt9Var = null;
                    } else {
                        wt9Var = wt9VarArr[i11];
                    }
                    if (wt9Var != null) {
                        ut9 ut9Var = wt9Var.a;
                        wu9 wu9Var = ut9Var.a;
                        wu9 wu9Var2 = ut9Var.a;
                        if (wu9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) wu9Var2.b.getText();
                            qe0 s = s(spanned2, 0, spanned2.length(), wu9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(wt9Var));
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
        xu9 xu9Var = this.a;
        boolean D = xu9Var.D();
        TextPaint textPaint = xu9Var.w;
        if (D) {
            i = yle.Qc;
        } else {
            i = yle.Pc;
        }
        int u0 = yle.u0(i, xu9Var.D);
        textPaint.setColor(u0);
        if (xu9Var.D()) {
            i2 = yle.Sc;
        } else {
            i2 = yle.Rc;
        }
        textPaint.linkColor = yle.u0(i2, xu9Var.D);
        ed6 ed6Var = this.J;
        if (ed6Var != null) {
            if (X == null) {
                Paint paint = new Paint(1);
                X = paint;
                paint.setPathEffect(ed6.c());
            }
            X.setColor((xu9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(ed6Var, X);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.W;
        }
        ld6 ld6Var = this.M;
        if (ld6Var != null && ld6Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.H;
        ArrayList arrayList = this.x;
        kza.g(view2, false, u0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        uza.a(canvas, staticLayout2);
        if (!xu9Var.E()) {
            nn.drawAnimatedEmojis(canvas, this.b, this.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = xu9Var.V;
        if (f > 0.0f) {
            dc7 dc7Var = xu9Var.b;
            if (!xu9Var.O && (dc7Var == null || !mk7.w1(xu9Var.a).o4.E(dc7Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.L == null) {
                uh6 uh6Var = new uh6();
                this.L = uh6Var;
                uh6Var.D = true;
                ed6 ed6Var2 = new ed6(true);
                this.K = ed6Var2;
                ed6Var2.c = true;
                this.L.l(ed6Var2);
                this.L.j(5.0f);
                this.L.b = -1L;
                this.K.reset();
                this.K.d(staticLayout2, 0, 0.0f);
                this.K.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.K);
                ed6 ed6Var3 = this.K;
                ed6Var3.n = true;
                ed6Var3.a();
                this.L.k();
            }
            uh6 uh6Var2 = this.L;
            if (z) {
                if (uh6Var2.d() || this.L.c()) {
                    uh6 uh6Var3 = this.L;
                    uh6Var3.b = -1L;
                    uh6Var3.c = -1L;
                }
            } else if (!uh6Var2.d() && !this.L.c()) {
                this.L.a();
            }
            if (xu9Var.D()) {
                i3 = yle.Sc;
            } else {
                i3 = yle.Rc;
            }
            int u02 = yle.u0(i3, xu9Var.D);
            this.L.g(yle.q1(0.05f, u02), yle.q1(0.15f, u02), yle.q1(0.1f, u02), yle.q1(0.3f, u02));
            this.L.setAlpha((int) (f * 255.0f));
            this.L.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(wt9 wt9Var, float f, float f2) {
        float M = nm.M(8.0f);
        RectF rectF = wt9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            wt9 wt9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                wt9[] wt9VarArr = (wt9[]) spanned.getSpans(0, spanned.length(), wt9.class);
                if (wt9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(wt9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(wt9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            wt9Var2 = wt9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (wt9Var != wt9Var2 || !this.V.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        um9 um9Var = this.N;
        if (um9Var != null) {
            nm.r(um9Var);
            this.N = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu9.g(android.text.style.CharacterStyle, boolean):void");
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
        View view2 = this.W;
        if (view2 == view && view2 != null) {
            this.W = null;
            nn.release((View) null, this.I);
            this.I = null;
            ld6 ld6Var = this.M;
            if (ld6Var != null) {
                ld6Var.c = null;
            }
            wt9[] p = p();
            if (p != null) {
                for (wt9 wt9Var : p) {
                    View view3 = this.W;
                    wt9Var.h = null;
                    wt9Var.a.a.h(view3);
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
        View view2 = this.W;
        if (view != view2) {
            if (view2 != null) {
                h(view2);
            }
            this.W = view;
            if (this.a.v && !this.w) {
                z = true;
            } else {
                z = false;
            }
            this.I = nn.update(0, view, z, this.I, this.b);
            ld6 ld6Var = this.M;
            if (ld6Var != null) {
                ld6Var.c = this.W;
            }
            wt9[] p = p();
            if (p != null) {
                for (wt9 wt9Var : p) {
                    wt9Var.a(this.W);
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
        xu9 xu9Var = this.a;
        boolean D = xu9Var.D();
        TextPaint textPaint = xu9Var.w;
        if (D) {
            i2 = yle.Qc;
        } else {
            i2 = yle.Pc;
        }
        int u0 = yle.u0(i2, xu9Var.D);
        textPaint.setColor(u0);
        if (xu9Var.D()) {
            i3 = yle.Sc;
        } else {
            i3 = yle.Rc;
        }
        textPaint.linkColor = yle.u0(i3, xu9Var.D);
        mq7.b(canvas, this.b, i, f, new tg(this, this.W, u0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, lt9 lt9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                lt9Var.a = staticLayout;
                lt9Var.b = spanStart;
                lt9Var.c = spanEnd;
                lt9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final wt9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (wt9[]) spanned.getSpans(0, spanned.length(), wt9.class);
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
        uu9 uu9Var;
        uu9 uu9Var2;
        int spanEnd;
        uu9 uu9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        xu9 xu9Var = this.a;
        StaticLayout staticLayout = this.b;
        boolean z3 = true;
        int i = 0;
        if (actionMasked == 0) {
            this.P = null;
            this.Q = null;
            this.T = null;
            this.U = null;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                kza kzaVar = (kza) obj;
                if (kzaVar.getBounds().contains(n, y)) {
                    this.P = kzaVar;
                    return true;
                }
            }
            wt9[] p = p();
            if (p != null) {
                for (wt9 wt9Var : p) {
                    if (e(wt9Var, n, y)) {
                        ut9 ut9Var = wt9Var.a;
                        if (ut9Var.b) {
                            return true;
                        }
                        this.U = wt9Var;
                        this.O = false;
                        ut9Var.m(true);
                        View view = this.W;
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
                        this.Q = clickableSpan;
                        this.R = spannable.getSpanStart(clickableSpan);
                        this.S = spannable.getSpanEnd(this.Q);
                        this.O = false;
                        pd6 pd6Var = new pd6(this.Q, xu9Var.D, f, y, 0);
                        ed6 b = pd6Var.b();
                        b.d(staticLayout, this.R, 0.0f);
                        staticLayout.getSelectionPath(this.R, this.S, b);
                        ld6 ld6Var = this.M;
                        if (ld6Var == null) {
                            ld6Var = new ld6(this.W);
                            this.M = ld6Var;
                        }
                        ld6Var.a(pd6Var, null);
                        View view2 = this.W;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    uu9[] uu9VarArr = (uu9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, uu9.class);
                    if (uu9VarArr != null) {
                        int length = uu9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            uu9Var = uu9VarArr[i3];
                            if (TLObject.hasFlag(uu9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    uu9Var = null;
                    if (uu9Var != null) {
                        int spanStart2 = spannable.getSpanStart(uu9Var);
                        int spanEnd2 = spannable.getSpanEnd(uu9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            uu9[] uu9VarArr2 = (uu9[]) spannable.getSpans(i4, i4, uu9.class);
                            int length2 = uu9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    uu9Var3 = uu9VarArr2[i5];
                                    if (TLObject.hasFlag(uu9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    uu9Var3 = null;
                                    break;
                                }
                            }
                            if (uu9Var3 == null || (spanStart = spannable.getSpanStart(uu9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            uu9[] uu9VarArr3 = (uu9[]) spannable.getSpans(spanEnd2, spanEnd2, uu9.class);
                            int length3 = uu9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    uu9Var2 = uu9VarArr3[i6];
                                    if (TLObject.hasFlag(uu9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    uu9Var2 = null;
                                    break;
                                }
                            }
                            if (uu9Var2 == null || (spanEnd = spannable.getSpanEnd(uu9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.Q = uu9Var;
                        this.R = spanStart2;
                        this.S = spanEnd2;
                        this.O = false;
                        pd6 pd6Var2 = new pd6(uu9Var, xu9Var.D, f, y, 0);
                        ed6 b2 = pd6Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        ld6 ld6Var2 = this.M;
                        if (ld6Var2 == null) {
                            ld6Var2 = new ld6(this.W);
                            this.M = ld6Var2;
                        }
                        ld6Var2.a(pd6Var2, null);
                        View view3 = this.W;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    nn[] nnVarArr = (nn[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nn.class);
                    if (nnVarArr != null && nnVarArr.length > 0) {
                        this.T = nnVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            wt9 wt9Var2 = this.U;
            if (wt9Var2 != null) {
                if (e(wt9Var2, n, y)) {
                    return true;
                }
                f();
                this.U.a.m(false);
                this.U = null;
                this.O = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.U != null) {
                f();
                wt9 wt9Var3 = this.U;
                this.U = null;
                wt9Var3.a.m(false);
                if (!this.O) {
                    View view4 = this.W;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    pd2 pd2Var = xu9Var.E;
                    id2 id2Var = xu9Var.F;
                    if (pd2Var != null && id2Var != null) {
                        id2Var.P0(pd2Var, wt9Var3.b);
                    }
                    z = false;
                } else {
                    z = false;
                }
                this.O = z;
                return true;
            } else if (this.P != null) {
                float width = staticLayout.getWidth();
                float height = staticLayout.getHeight();
                float sqrt = (float) Math.sqrt((height * height) + (width * width));
                View view5 = this.W;
                this.P.q = new vu9(this, view5, xu9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((kza) obj2).j(n, y, sqrt, false);
                }
                if (view5 != null) {
                    view5.playSoundEffect(0);
                }
                this.P = null;
                return true;
            } else if (this.Q != null) {
                f();
                if (!this.O) {
                    g(this.Q, false);
                }
                ld6 ld6Var3 = this.M;
                if (ld6Var3 != null) {
                    ld6Var3.e(true);
                }
                this.Q = null;
                this.O = false;
                return true;
            } else {
                nn nnVar = this.T;
                if (nnVar == null) {
                    return false;
                }
                this.T = null;
                pd2 pd2Var2 = xu9Var.E;
                id2 id2Var2 = xu9Var.F;
                if (pd2Var2 != null && id2Var2 != null) {
                    View view6 = this.W;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    id2Var2.K1(nnVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.P = null;
            this.T = null;
            if (this.U != null) {
                f();
                this.U.a.m(false);
                this.U = null;
                this.O = false;
            }
            if (this.Q != null) {
                f();
                ld6 ld6Var4 = this.M;
                if (ld6Var4 != null) {
                    ld6Var4.e(true);
                }
                this.Q = null;
                this.O = false;
                return false;
            }
        }
        return false;
    }

    public final void u() {
        f();
        um9 um9Var = new um9(this, (byte) 11);
        this.N = um9Var;
        nm.i3(um9Var, ViewConfiguration.getLongPressTimeout());
    }

    public wu9(xu9 xu9Var, CharSequence charSequence, int i, Layout.Alignment alignment) {
        this(xu9Var, charSequence, i, alignment, 1.0f);
    }

    public wu9(xu9 xu9Var, CharSequence charSequence, int i) {
        this(xu9Var, charSequence, i, Layout.Alignment.ALIGN_NORMAL);
    }
}

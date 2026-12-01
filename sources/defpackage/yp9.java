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
public final class yp9 implements orb, unb {
    public static Paint U;
    public final AtomicReference E;
    public cm F;
    public final j96 G;
    public j96 H;
    public be6 I;
    public q96 J;
    public ba9 K;
    public boolean L;
    public lua M;
    public CharacterStyle N;
    public int O;
    public int P;
    public gm Q;
    public yo9 R;
    public final RectF S;
    public View T;
    public final zp9 a;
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

    public yp9(zp9 zp9Var, CharSequence charSequence, int i, Layout.Alignment alignment, float f) {
        Paint.FontMetricsInt fontMetricsInt;
        boolean z;
        float f2;
        wp9[] wp9VarArr;
        int i2;
        int i3;
        int i4;
        float f3;
        wp9[] wp9VarArr2;
        yo9[] yo9VarArr;
        boolean z2;
        TextPaint textPaint;
        int i5;
        ww3[] ww3VarArr;
        wp9[] wp9VarArr3;
        this.x = new ArrayList();
        this.y = new Stack();
        this.E = new AtomicReference();
        this.S = new RectF();
        this.a = zp9Var;
        TextPaint textPaint2 = zp9Var.w;
        Paint.FontMetricsInt fontMetricsInt2 = textPaint2.getFontMetricsInt();
        boolean z3 = true;
        boolean z4 = false;
        if (yo8.A(charSequence)) {
            for (wp9 wp9Var : (wp9[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wp9.class)) {
                int i6 = wp9Var.b & 15;
                if (i6 >= 1 && i6 <= 6) {
                    TextPaint textPaint3 = new TextPaint(textPaint2);
                    wp9Var.a(textPaint3);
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
        CharSequence n = zw3.n(charSequence, fontMetricsInt, false, null, 0, f2, 0);
        if (n instanceof Spanned) {
            Spanned spanned = (Spanned) n;
            if (((gm[]) spanned.getSpans(0, spanned.length(), gm.class)).length != 0 || ((ww3[]) spanned.getSpans(0, spanned.length(), ww3.class)).length != 0 || ((yo9[]) spanned.getSpans(0, spanned.length(), yo9.class)).length != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n);
                for (gm gmVar : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                    gmVar.setPreserveFontMetrics(true);
                }
                for (ww3 ww3Var : (ww3[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ww3.class)) {
                    ww3Var.e = true;
                }
                for (yo9 yo9Var : (yo9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), yo9.class)) {
                    if (yo9Var.a.a.s > 0) {
                        yo9Var.e = true;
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
                    bd0 s = s(spannableStringBuilder, i7, indexOf, textPaint2);
                    int i8 = s.b;
                    if (i8 > 0 && s.a * 100 >= i8 * 70 && (i5 = s.c) > 0) {
                        gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(i7, indexOf, gm.class);
                        int length = gmVarArr.length;
                        int i9 = 0;
                        while (i9 < length) {
                            gm gmVar2 = gmVarArr[i9];
                            TextPaint textPaint4 = textPaint2;
                            int spanStart = spannableStringBuilder.getSpanStart(gmVar2);
                            if (spanStart >= i7 && spanStart < indexOf) {
                                gmVar2.setMinimumLineHeight(i5);
                            }
                            i9++;
                            textPaint2 = textPaint4;
                        }
                        textPaint = textPaint2;
                        for (ww3 ww3Var2 : (ww3[]) spannableStringBuilder.getSpans(i7, indexOf, ww3.class)) {
                            int spanStart2 = spannableStringBuilder.getSpanStart(ww3Var2);
                            if (spanStart2 >= i7 && spanStart2 < indexOf) {
                                ww3Var2.f = i5;
                            }
                        }
                        yo9[] yo9VarArr2 = (yo9[]) spannableStringBuilder.getSpans(i7, indexOf, yo9.class);
                        int length2 = yo9VarArr2.length;
                        int i10 = 0;
                        while (i10 < length2) {
                            yo9 yo9Var2 = yo9VarArr2[i10];
                            int spanStart3 = spannableStringBuilder.getSpanStart(yo9Var2);
                            yo9[] yo9VarArr3 = yo9VarArr2;
                            if (yo9Var2.a.a.s > 0 && spanStart3 >= i7 && spanStart3 < indexOf) {
                                yo9Var2.f = i5;
                            }
                            i10++;
                            yo9VarArr2 = yo9VarArr3;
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
        int d = fr9.d(n);
        this.s = d;
        if (d == 0 && (n instanceof Spanned)) {
            Spanned spanned2 = (Spanned) n;
            yo9[] yo9VarArr4 = (yo9[]) spanned2.getSpans(0, n.length(), yo9.class);
            if (yo9VarArr4.length > 0) {
                Arrays.sort(yo9VarArr4, new ec2(spanned2, (byte) 2));
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n);
                int length3 = yo9VarArr4.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length3) {
                        yo9 yo9Var3 = yo9VarArr4[i11];
                        int spanStart4 = spanned2.getSpanStart(yo9Var3);
                        int spanEnd = spanned2.getSpanEnd(yo9Var3);
                        if (spanStart4 < 0 || spanEnd <= spanStart4) {
                            break;
                        }
                        yp9 yp9Var = yo9Var3.a.a;
                        if (yp9Var.s == 0) {
                            break;
                        }
                        spannableStringBuilder2.replace(spanStart4, spanEnd, yp9Var.b.getText());
                        i11++;
                    } else {
                        this.s = fr9.d(spannableStringBuilder2);
                        break;
                    }
                }
            }
        }
        if (this.s > 0 && (n instanceof Spanned)) {
            for (wp9 wp9Var2 : (wp9[]) ((Spanned) n).getSpans(0, n.length(), wp9.class)) {
                if ((wp9Var2.b & 15) == 14) {
                    wp9Var2.d = true;
                }
            }
        }
        if (n instanceof Spanned) {
            wp9[] wp9VarArr4 = (wp9[]) ((Spanned) n).getSpans(0, n.length(), wp9.class);
            int length4 = wp9VarArr4.length;
            for (int i12 = 0; i12 < length4 && (wp9VarArr4[i12].b & 15) == 0; i12++) {
            }
        }
        this.b = a87.f5(f, 0.0f, i, alignment, zp9Var.w, n, false);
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
        j96 j96Var = null;
        lua.c(null, this.b, this.y, this.x);
        if (this.b.getText() instanceof Spanned) {
            Spanned spanned3 = (Spanned) this.b.getText();
            for (wp9 wp9Var3 : (wp9[]) spanned3.getSpans(0, spanned3.length(), wp9.class)) {
                int i14 = wp9Var3.b;
                if (TLObject.hasFlag(i14, 8192)) {
                    int spanStart5 = spanned3.getSpanStart(wp9Var3);
                    int spanEnd2 = spanned3.getSpanEnd(wp9Var3);
                    if (spanStart5 >= 0 && spanEnd2 > spanStart5) {
                        if (j96Var == null) {
                            j96Var = new j96(true);
                            i2 = 0;
                            j96Var.n = false;
                        } else {
                            i2 = 0;
                        }
                        j96Var.d(this.b, spanStart5, 0.0f);
                        if (TLObject.hasFlag(i14, 4096)) {
                            i3 = -gl.M(6.0f);
                        } else if (TLObject.hasFlag(i14, 2048)) {
                            i3 = gl.M(2.0f);
                        } else {
                            i3 = i2;
                        }
                        if (i3 != 0) {
                            if (i3 > 0) {
                                f3 = 5.0f;
                            } else {
                                f3 = -2.0f;
                            }
                            i4 = i3 + gl.M(f3);
                        } else {
                            i4 = i2;
                        }
                        j96Var.o = i4;
                        this.b.getSelectionPath(spanStart5, spanEnd2, j96Var);
                    }
                }
            }
            if (j96Var != null) {
                j96Var.n = true;
                this.G = j96Var;
            }
        }
    }

    public static bd0 s(Spanned spanned, int i, int i2, TextPaint textPaint) {
        int[] iArr;
        yo9[] yo9VarArr;
        yo9 yo9Var;
        int i3;
        int i4;
        ?? obj = new Object();
        int i5 = i2 - i;
        if (i5 > 0) {
            gm[] gmVarArr = (gm[]) spanned.getSpans(i, i2, gm.class);
            ww3[] ww3VarArr = (ww3[]) spanned.getSpans(i, i2, ww3.class);
            if (gmVarArr.length == 0 && ww3VarArr.length == 0) {
                iArr = null;
            } else {
                iArr = new int[i5];
            }
            int length = gmVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6;
                gm gmVar = gmVarArr[i7];
                int spanStart = spanned.getSpanStart(gmVar);
                int min = Math.min(i2, spanned.getSpanEnd(gmVar));
                if (spanStart >= i && spanStart < i2 && min > spanStart) {
                    int i8 = spanStart - i;
                    iArr[i8] = Math.max(iArr[i8], min);
                    i4 = i7;
                    obj.c = Math.max(obj.c, gmVar.getSize(textPaint, spanned, spanStart, min, null) + 1);
                } else {
                    i4 = i7;
                }
                i6 = i4 + 1;
            }
            for (ww3 ww3Var : ww3VarArr) {
                int spanStart2 = spanned.getSpanStart(ww3Var);
                int min2 = Math.min(i2, spanned.getSpanEnd(ww3Var));
                if (spanStart2 >= i && spanStart2 < i2 && min2 > spanStart2) {
                    int i9 = spanStart2 - i;
                    iArr[i9] = Math.max(iArr[i9], min2);
                    obj.c = Math.max(obj.c, ww3Var.getSize(textPaint, spanned, spanStart2, min2, null));
                }
            }
            yo9[] yo9VarArr2 = (yo9[]) spanned.getSpans(i, i2, yo9.class);
            if (yo9VarArr2.length > 0) {
                yo9VarArr = null;
                for (yo9 yo9Var2 : yo9VarArr2) {
                    int spanStart3 = spanned.getSpanStart(yo9Var2);
                    if (yo9Var2.a.a.s > 0 && spanStart3 >= i && spanStart3 < i2) {
                        if (yo9VarArr == null) {
                            yo9VarArr = new yo9[i5];
                        }
                        yo9VarArr[spanStart3 - i] = yo9Var2;
                    }
                }
            } else {
                yo9VarArr = null;
            }
            if (iArr != null || yo9VarArr != null) {
                int i10 = i;
                while (i10 < i2) {
                    int i11 = i10 - i;
                    if (yo9VarArr == null) {
                        yo9Var = null;
                    } else {
                        yo9Var = yo9VarArr[i11];
                    }
                    if (yo9Var != null) {
                        wo9 wo9Var = yo9Var.a;
                        yp9 yp9Var = wo9Var.a;
                        yp9 yp9Var2 = wo9Var.a;
                        if (yp9Var.b.getText() instanceof Spanned) {
                            Spanned spanned2 = (Spanned) yp9Var2.b.getText();
                            bd0 s = s(spanned2, 0, spanned2.length(), yp9Var2.b.getPaint());
                            obj.a += s.a;
                            obj.b = Math.max(1, s.b) + obj.b;
                            obj.c = Math.max(obj.c, s.c);
                            i10 = Math.min(i2, spanned.getSpanEnd(yo9Var));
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
        zp9 zp9Var = this.a;
        boolean D = zp9Var.D();
        TextPaint textPaint = zp9Var.w;
        if (D) {
            i = ctb.Wc;
        } else {
            i = ctb.Vc;
        }
        int v0 = ctb.v0(i, zp9Var.D);
        textPaint.setColor(v0);
        if (zp9Var.D()) {
            i2 = ctb.Yc;
        } else {
            i2 = ctb.Xc;
        }
        textPaint.linkColor = ctb.v0(i2, zp9Var.D);
        j96 j96Var = this.G;
        if (j96Var != null) {
            if (U == null) {
                Paint paint = new Paint(1);
                U = paint;
                paint.setPathEffect(j96.c());
            }
            U.setColor((zp9Var.y.h() & 16777215) | 855638016);
            canvas.drawPath(j96Var, U);
        }
        if (view != null) {
            view2 = view;
        } else {
            view2 = this.T;
        }
        q96 q96Var = this.J;
        if (q96Var != null && q96Var.g(canvas) && view2 != null) {
            view2.invalidate();
        }
        StaticLayout staticLayout = this.b;
        AtomicReference atomicReference = this.E;
        ArrayList arrayList = this.x;
        lua.h(view2, false, v0, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        StaticLayout staticLayout2 = this.b;
        vua.a(canvas, staticLayout2);
        if (!zp9Var.E()) {
            gm.drawAnimatedEmojis(canvas, this.b, this.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
        }
        float f = zp9Var.V;
        if (f > 0.0f) {
            a87 a87Var = zp9Var.b;
            if (!zp9Var.O && (a87Var == null || !fg7.s1(zp9Var.a).j4.z(a87Var))) {
                z = false;
            } else {
                z = true;
            }
            if (this.I == null) {
                be6 be6Var = new be6();
                this.I = be6Var;
                be6Var.D = true;
                j96 j96Var2 = new j96(true);
                this.H = j96Var2;
                j96Var2.c = true;
                this.I.l(j96Var2);
                this.I.j(5.0f);
                this.I.b = -1L;
                this.H.reset();
                this.H.d(staticLayout2, 0, 0.0f);
                this.H.n = false;
                staticLayout2.getSelectionPath(0, staticLayout2.getText().length(), this.H);
                j96 j96Var3 = this.H;
                j96Var3.n = true;
                j96Var3.a();
                this.I.k();
            }
            be6 be6Var2 = this.I;
            if (z) {
                if (be6Var2.d() || this.I.c()) {
                    be6 be6Var3 = this.I;
                    be6Var3.b = -1L;
                    be6Var3.c = -1L;
                }
            } else if (!be6Var2.d() && !this.I.c()) {
                this.I.a();
            }
            if (zp9Var.D()) {
                i3 = ctb.Yc;
            } else {
                i3 = ctb.Xc;
            }
            int v02 = ctb.v0(i3, zp9Var.D);
            this.I.g(ctb.p1(0.05f, v02), ctb.p1(0.15f, v02), ctb.p1(0.1f, v02), ctb.p1(0.3f, v02));
            this.I.setAlpha((int) (f * 255.0f));
            this.I.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean e(yo9 yo9Var, float f, float f2) {
        float M = gl.M(8.0f);
        RectF rectF = yo9Var.c;
        if (f < rectF.left - M || f >= rectF.right + M || f2 < rectF.top - M || f2 >= rectF.bottom + M) {
            StaticLayout staticLayout = this.b;
            yo9 yo9Var2 = null;
            if (staticLayout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) staticLayout.getText();
                yo9[] yo9VarArr = (yo9[]) spanned.getSpans(0, spanned.length(), yo9.class);
                if (yo9VarArr.length == 1) {
                    int spanStart = spanned.getSpanStart(yo9VarArr[0]);
                    int spanEnd = spanned.getSpanEnd(yo9VarArr[0]);
                    int i = 0;
                    while (true) {
                        if (i < spanned.length()) {
                            if ((i < spanStart || i >= spanEnd) && !Character.isWhitespace(spanned.charAt(i))) {
                                break;
                            }
                            i++;
                        } else {
                            yo9Var2 = yo9VarArr[0];
                            break;
                        }
                    }
                }
            }
            if (yo9Var != yo9Var2 || !this.S.contains(f, f2)) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        ba9 ba9Var = this.K;
        if (ba9Var != null) {
            gl.r(ba9Var);
            this.K = null;
        }
    }

    public final void g(android.text.style.CharacterStyle r13, boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp9.g(android.text.style.CharacterStyle, boolean):void");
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
            gm.release((View) null, this.F);
            this.F = null;
            q96 q96Var = this.J;
            if (q96Var != null) {
                q96Var.c = null;
            }
            yo9[] p = p();
            if (p != null) {
                for (yo9 yo9Var : p) {
                    View view3 = this.T;
                    yo9Var.h = null;
                    yo9Var.a.a.h(view3);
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
            this.F = gm.update(0, view, z, this.F, this.b);
            q96 q96Var = this.J;
            if (q96Var != null) {
                q96Var.c = this.T;
            }
            yo9[] p = p();
            if (p != null) {
                for (yo9 yo9Var : p) {
                    View view3 = this.T;
                    yo9Var.h = view3;
                    yo9Var.a.a(view3);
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
        zp9 zp9Var = this.a;
        boolean D = zp9Var.D();
        TextPaint textPaint = zp9Var.w;
        if (D) {
            i2 = ctb.Wc;
        } else {
            i2 = ctb.Vc;
        }
        int v0 = ctb.v0(i2, zp9Var.D);
        textPaint.setColor(v0);
        if (zp9Var.D()) {
            i3 = ctb.Yc;
        } else {
            i3 = ctb.Xc;
        }
        textPaint.linkColor = ctb.v0(i3, zp9Var.D);
        gm7.b(canvas, this.b, i, f, new af(this, this.T, v0, (byte) 14));
        canvas.restore();
    }

    public final int n() {
        if (this.r) {
            return 0;
        }
        return this.f;
    }

    public final boolean o(CharacterStyle characterStyle, no9 no9Var) {
        StaticLayout staticLayout = this.b;
        if (staticLayout.getText() instanceof Spanned) {
            Spanned spanned = (Spanned) staticLayout.getText();
            int spanStart = spanned.getSpanStart(characterStyle);
            int spanEnd = spanned.getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                no9Var.a = staticLayout;
                no9Var.b = spanStart;
                no9Var.c = spanEnd;
                no9Var.d = staticLayout.getWidth();
                return true;
            }
            return false;
        }
        return false;
    }

    public final yo9[] p() {
        StaticLayout staticLayout = this.b;
        if (!(staticLayout.getText() instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) staticLayout.getText();
        return (yo9[]) spanned.getSpans(0, spanned.length(), yo9.class);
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
        wp9 wp9Var;
        wp9 wp9Var2;
        int spanEnd;
        wp9 wp9Var3;
        int spanStart;
        int actionMasked = motionEvent.getActionMasked();
        int n = n() + ((int) motionEvent.getX());
        int y = (int) motionEvent.getY();
        ArrayList arrayList = this.x;
        zp9 zp9Var = this.a;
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
                lua luaVar = (lua) obj;
                if (luaVar.getBounds().contains(n, y)) {
                    this.M = luaVar;
                    return true;
                }
            }
            yo9[] p = p();
            if (p != null) {
                for (yo9 yo9Var : p) {
                    if (e(yo9Var, n, y)) {
                        wo9 wo9Var = yo9Var.a;
                        if (wo9Var.b) {
                            return true;
                        }
                        this.R = yo9Var;
                        this.L = false;
                        wo9Var.n(true);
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
                        u96 u96Var = new u96(this.N, zp9Var.D, f, y, 0);
                        j96 b = u96Var.b();
                        b.d(staticLayout, this.O, 0.0f);
                        staticLayout.getSelectionPath(this.O, this.P, b);
                        q96 q96Var = this.J;
                        if (q96Var == null) {
                            q96Var = new q96(this.T);
                            this.J = q96Var;
                        }
                        q96Var.a(u96Var, null);
                        View view2 = this.T;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        u();
                        return true;
                    }
                    wp9[] wp9VarArr = (wp9[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, wp9.class);
                    if (wp9VarArr != null) {
                        int length = wp9VarArr.length;
                        int i3 = 0;
                        while (i3 < length) {
                            z2 = z3;
                            wp9Var = wp9VarArr[i3];
                            if (TLObject.hasFlag(wp9Var.b, 256)) {
                                break;
                            }
                            i3++;
                            z3 = z2;
                        }
                    }
                    z2 = z3;
                    wp9Var = null;
                    if (wp9Var != null) {
                        int spanStart2 = spannable.getSpanStart(wp9Var);
                        int spanEnd2 = spannable.getSpanEnd(wp9Var);
                        while (spanStart2 > 0) {
                            int i4 = spanStart2 - 1;
                            wp9[] wp9VarArr2 = (wp9[]) spannable.getSpans(i4, i4, wp9.class);
                            int length2 = wp9VarArr2.length;
                            int i5 = i;
                            while (true) {
                                if (i5 < length2) {
                                    wp9Var3 = wp9VarArr2[i5];
                                    if (TLObject.hasFlag(wp9Var3.b, 256)) {
                                        break;
                                    }
                                    i5++;
                                } else {
                                    wp9Var3 = null;
                                    break;
                                }
                            }
                            if (wp9Var3 == null || (spanStart = spannable.getSpanStart(wp9Var3)) >= spanStart2) {
                                break;
                            }
                            spanStart2 = spanStart;
                            i = 0;
                        }
                        while (spanEnd2 < spannable.length()) {
                            wp9[] wp9VarArr3 = (wp9[]) spannable.getSpans(spanEnd2, spanEnd2, wp9.class);
                            int length3 = wp9VarArr3.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 < length3) {
                                    wp9Var2 = wp9VarArr3[i6];
                                    if (TLObject.hasFlag(wp9Var2.b, 256)) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    wp9Var2 = null;
                                    break;
                                }
                            }
                            if (wp9Var2 == null || (spanEnd = spannable.getSpanEnd(wp9Var2)) <= spanEnd2) {
                                break;
                            }
                            spanEnd2 = spanEnd;
                        }
                        this.N = wp9Var;
                        this.O = spanStart2;
                        this.P = spanEnd2;
                        this.L = false;
                        u96 u96Var2 = new u96(wp9Var, zp9Var.D, f, y, 0);
                        j96 b2 = u96Var2.b();
                        b2.d(staticLayout, spanStart2, 0.0f);
                        staticLayout.getSelectionPath(spanStart2, spanEnd2, b2);
                        q96 q96Var2 = this.J;
                        if (q96Var2 == null) {
                            q96Var2 = new q96(this.T);
                            this.J = q96Var2;
                        }
                        q96Var2.a(u96Var2, null);
                        View view3 = this.T;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        u();
                        return z2;
                    }
                    gm[] gmVarArr = (gm[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, gm.class);
                    if (gmVarArr != null && gmVarArr.length > 0) {
                        this.Q = gmVarArr[0];
                        return z2;
                    }
                }
            }
            return false;
        } else if (actionMasked == 2) {
            yo9 yo9Var2 = this.R;
            if (yo9Var2 != null) {
                if (e(yo9Var2, n, y)) {
                    return true;
                }
                f();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.R != null) {
                f();
                yo9 yo9Var3 = this.R;
                this.R = null;
                yo9Var3.a.n(false);
                if (!this.L) {
                    View view4 = this.T;
                    if (view4 != null) {
                        view4.playSoundEffect(0);
                    }
                    yc2 yc2Var = zp9Var.E;
                    sc2 sc2Var = zp9Var.F;
                    if (yc2Var != null && sc2Var != null) {
                        sc2Var.L0(yc2Var, yo9Var3.b);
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
                this.M.q = new xp9(this, view5, zp9Var);
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    ((lua) obj2).k(n, y, sqrt, false);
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
                q96 q96Var3 = this.J;
                if (q96Var3 != null) {
                    q96Var3.e(true);
                }
                this.N = null;
                this.L = false;
                return true;
            } else {
                gm gmVar = this.Q;
                if (gmVar == null) {
                    return false;
                }
                this.Q = null;
                yc2 yc2Var2 = zp9Var.E;
                sc2 sc2Var2 = zp9Var.F;
                if (yc2Var2 != null && sc2Var2 != null) {
                    View view6 = this.T;
                    if (view6 != null) {
                        view6.playSoundEffect(0);
                    }
                    sc2Var2.D1(gmVar);
                    return true;
                }
                return true;
            }
        } else if (actionMasked == 3) {
            this.M = null;
            this.Q = null;
            if (this.R != null) {
                f();
                this.R.a.n(false);
                this.R = null;
                this.L = false;
            }
            if (this.N != null) {
                f();
                q96 q96Var4 = this.J;
                if (q96Var4 != null) {
                    q96Var4.e(true);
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
        ba9 ba9Var = new ba9(this, (byte) 16);
        this.K = ba9Var;
        gl.e3(ba9Var, ViewConfiguration.getLongPressTimeout());
    }

    public yp9(zp9 zp9Var, SpannableStringBuilder spannableStringBuilder, int i, Layout.Alignment alignment) {
        this(zp9Var, spannableStringBuilder, i, alignment, 1.0f);
    }

    public yp9(zp9 zp9Var, SpannableStringBuilder spannableStringBuilder, int i) {
        this(zp9Var, spannableStringBuilder, i, Layout.Alignment.ALIGN_NORMAL);
    }
}

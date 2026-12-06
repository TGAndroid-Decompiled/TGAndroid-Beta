package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
public final class xeb {
    public eb6 a;
    public um b;
    public final ab6 c;
    public qm d;
    public StaticLayout e;
    public qm f;
    public StaticLayout g;
    public veb[] h;
    public final ArrayList i;
    public final Stack j;
    public final rl0 k;
    public int l;
    public int m;
    public CharSequence n;
    public ueb o;
    public ueb p;
    public boolean q;
    public final zm r;
    public final lf6 s;
    private Path t;
    public final AtomicReference u;
    public final yeb v;

    public xeb(yeb yebVar) {
        this.v = yebVar;
        this.c = new ab6(yebVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new zm(yebVar.L, 0L, 400L, n63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new rl0(yebVar, arrayList, new rqa(this, (byte) 19));
        lf6 lf6Var = new lf6();
        this.s = lf6Var;
        lf6Var.l(this.t);
        lf6Var.j(4.0f);
        lf6Var.g(svb.r1(0.3f, -1), svb.r1(0.1f, -1), svb.r1(0.2f, -1), svb.r1(0.7f, -1));
        lf6Var.setCallback(yebVar);
    }

    public final int a(int i) {
        int i2;
        ueb uebVar = this.o;
        int i3 = 0;
        if (uebVar != null) {
            i2 = ul.M(8.0f) + uebVar.b();
        } else {
            i2 = 0;
        }
        ueb uebVar2 = this.p;
        if (uebVar2 != null) {
            i3 = ul.M(8.0f) + uebVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        yeb yebVar = this.v;
        if (staticLayout == null) {
            return i - ((yebVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!yebVar.b) {
            return i - ((yebVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * yebVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        yeb yebVar = this.v;
        zeb zebVar = yebVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float T1 = ul.T1(f, 0.7f * f, d);
            if (T1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, zebVar.getWidth(), zebVar.getHeight(), (int) (T1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            lf6 lf6Var = this.s;
            lf6Var.setAlpha((int) (d * 255.0f * T1));
            lf6Var.draw(canvas2);
            yebVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        yeb yebVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = yebVar.a;
        zeb zebVar = yebVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(yebVar.G, yebVar.H);
            ueb uebVar = this.o;
            int width = yebVar.getWidth();
            int i3 = yebVar.G;
            uebVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = ul.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(yebVar.G, yebVar.H + i);
        if (this.c.g(canvas)) {
            yebVar.invalidate();
        }
        canvas.restore();
        float f2 = 0.0f;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.t.rewind();
        ArrayList arrayList3 = this.i;
        if (arrayList3.isEmpty() && this.g != null) {
            if (zebVar.W.w()) {
                canvas.save();
                canvas.translate(yebVar.G, yebVar.H + i);
                zebVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(yebVar.G, yebVar.H + i);
                d(this.g, canvas, arrayList3);
                qm update = um.update(0, yebVar, this.f, this.g);
                this.f = update;
                um.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, yebVar.G, yebVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    veb[] vebVarArr = this.h;
                    if (i4 >= vebVarArr.length) {
                        break;
                    }
                    veb vebVar = vebVarArr[i4];
                    if (vebVar != null) {
                        canvas.save();
                        float f3 = vebVar.c;
                        float f4 = vebVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = yebVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(yebVar.G + f4, yebVar.H + i + vebVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, vebVar.b.getWidth(), vebVar.b.getHeight(), (int) (yebVar.x * 255.0f), 31);
                                d(vebVar.b, canvas, arrayList);
                                if (z) {
                                    f(vebVar.b, yebVar.G + vebVar.e, yebVar.H + i + vebVar.f);
                                }
                                vebVar.b.draw(canvas);
                                qm update2 = um.update(0, yebVar, vebVar.a, vebVar.b);
                                vebVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                um.drawAnimatedEmojis(canvas, vebVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, yebVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float T1 = ul.T1(f3, f4, f5);
                            float T12 = ul.T1(vebVar.d, vebVar.f, n63.g.getInterpolation(yebVar.x));
                            canvas.translate(yebVar.G + T1, yebVar.H + i + T12);
                            if (z) {
                                f(vebVar.b, yebVar.G + T1, yebVar.H + i + T12);
                            }
                            vebVar.b.draw(canvas);
                            qm update3 = um.update(0, yebVar, vebVar.a, vebVar.b);
                            vebVar.a = update3;
                            um.drawAnimatedEmojis(canvas, vebVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                        }
                        canvas.restore();
                        i4 = i2 + 1;
                        arrayList = arrayList2;
                        f2 = 0.0f;
                    }
                    arrayList2 = arrayList;
                    i2 = i4;
                    i4 = i2 + 1;
                    arrayList = arrayList2;
                    f2 = 0.0f;
                }
            }
        } else if (this.e != null) {
            canvas.save();
            canvas.translate(yebVar.G, yebVar.H + i);
            if (zebVar.W.w()) {
                zebVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            qm update4 = um.update(0, yebVar, this.d, this.e);
            this.d = update4;
            um.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, yebVar.G, yebVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(yebVar.G, (ul.W1(yebVar.x, this.m, this.l) + yebVar.H) - this.p.b());
            ueb uebVar2 = this.p;
            int width2 = yebVar.getWidth();
            int i6 = yebVar.G;
            uebVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            axa.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
        } else {
            staticLayout.draw(canvas);
        }
    }

    public final void e(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        yeb yebVar = this.v;
        zeb zebVar = yebVar.L;
        TextPaint textPaint = yebVar.d;
        xeb[] xebVarArr = yebVar.r;
        TextPaint textPaint2 = yebVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            ueb uebVar = this.o;
            if (uebVar != null) {
                i6 = ul.M(4.0f) + uebVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            ueb uebVar2 = this.p;
            if (uebVar2 != null) {
                i6 = to9.w(4.0f, uebVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == xebVarArr[0]) {
                yebVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = yeb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        ueb uebVar3 = this.o;
        if (uebVar3 != null) {
            i2 = ul.M(8.0f) + uebVar3.b();
        } else {
            i2 = 0;
        }
        ueb uebVar4 = this.p;
        if (uebVar4 != null) {
            this.l = to9.w(8.0f, uebVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        yebVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    yebVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (yebVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == xebVarArr[0]) {
                String M0 = fg6.M0(2131745012, null);
                yebVar.w = yeb.a(i, textPaint, M0);
                yebVar.h = ((yebVar.H + i2) + topPadding) - ul.O(0.3f);
                yebVar.n = (yebVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            ueb uebVar5 = this.o;
            if (uebVar5 != null) {
                i4 = ul.M(8.0f) + uebVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            ueb uebVar6 = this.p;
            if (uebVar6 != null) {
                i5 = ul.M(8.0f) + uebVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = yeb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            axa.c(zebVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    veb[] vebVarArr = this.h;
                    if (i8 >= vebVarArr.length) {
                        break;
                    }
                    veb vebVar = vebVarArr[i8];
                    if (vebVar != null) {
                        um.release(zebVar, vebVar.a);
                    }
                    i8++;
                }
            }
            this.h = new veb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = yeb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < yebVar.n - ul.M(16.0f)) {
                            obj.d = topPadding;
                            obj.c = lineRight;
                            lineRight = Math.abs(a2.getLineRight(0) - a2.getLineLeft(0)) + measureText + lineRight;
                        } else {
                            obj.d = obj.f;
                            obj.c = obj.e;
                        }
                    }
                }
            }
        } else {
            if (this == xebVarArr[0]) {
                yebVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            axa.c(yebVar, this.e, stack, arrayList);
        }
        int i10 = yebVar.G;
        int i11 = yebVar.H;
        rl0 rl0Var = this.k;
        rl0Var.b = i10;
        rl0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            yeb yebVar = this.v;
            float f5 = lineLeft - (yebVar.G / 3.0f);
            float lineRight = (yebVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (yebVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (yebVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, ueb uebVar, ueb uebVar2) {
        this.n = charSequence;
        this.o = uebVar;
        this.p = uebVar2;
        yeb yebVar = this.v;
        if (uebVar != null) {
            web webVar = new web(this, (byte) 0);
            uebVar.r = yebVar;
            uebVar.s = webVar;
            new ai9(yebVar);
            uebVar.j.setCallback(yebVar);
            uebVar.h.a = yebVar;
            uebVar.i.a = yebVar;
            uebVar.c();
        }
        ueb uebVar3 = this.p;
        if (uebVar3 != null) {
            web webVar2 = new web(this, (byte) 1);
            uebVar3.r = yebVar;
            uebVar3.s = webVar2;
            new ai9(yebVar);
            uebVar3.j.setCallback(yebVar);
            uebVar3.h.a = yebVar;
            uebVar3.i.a = yebVar;
            uebVar3.c();
        }
        yebVar.s = 0;
        yebVar.requestLayout();
    }
}

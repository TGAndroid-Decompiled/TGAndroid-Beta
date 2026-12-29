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
public final class xgb {
    public pd6 a;
    public nn b;
    public final ld6 c;
    public jn d;
    public StaticLayout e;
    public jn f;
    public StaticLayout g;
    public vgb[] h;
    public final ArrayList i;
    public final Stack j;
    public final om0 k;
    public int l;
    public int m;
    public CharSequence n;
    public ugb o;
    public ugb p;
    public boolean q;
    public final sn r;
    public final uh6 s;
    private Path t;
    public final AtomicReference u;
    public final ygb v;

    public xgb(ygb ygbVar) {
        this.v = ygbVar;
        this.c = new ld6(ygbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new sn(ygbVar.O, 0L, 400L, i63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new om0(ygbVar, arrayList, new w6a(this, (byte) 28));
        uh6 uh6Var = new uh6();
        this.s = uh6Var;
        uh6Var.l(this.t);
        uh6Var.j(4.0f);
        uh6Var.g(yle.q1(0.3f, -1), yle.q1(0.1f, -1), yle.q1(0.2f, -1), yle.q1(0.7f, -1));
        uh6Var.setCallback(ygbVar);
    }

    public final int a(int i) {
        int i2;
        ugb ugbVar = this.o;
        int i3 = 0;
        if (ugbVar != null) {
            i2 = nm.M(8.0f) + ugbVar.b();
        } else {
            i2 = 0;
        }
        ugb ugbVar2 = this.p;
        if (ugbVar2 != null) {
            i3 = nm.M(8.0f) + ugbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        ygb ygbVar = this.v;
        if (staticLayout == null) {
            return i - ((ygbVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!ygbVar.b) {
            return i - ((ygbVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * ygbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        ygb ygbVar = this.v;
        zgb zgbVar = ygbVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = nm.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, zgbVar.getWidth(), zgbVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e <= 0.0f && !this.q) {
                return;
            }
            uh6 uh6Var = this.s;
            uh6Var.setAlpha((int) (e * 255.0f * V1));
            uh6Var.draw(canvas2);
            ygbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ygb ygbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = ygbVar.a;
        zgb zgbVar = ygbVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(ygbVar.J, ygbVar.K);
            ugb ugbVar = this.o;
            int width = ygbVar.getWidth();
            int i3 = ygbVar.J;
            ugbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = nm.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(ygbVar.J, ygbVar.K + i);
        if (this.c.g(canvas)) {
            ygbVar.invalidate();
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
            if (zgbVar.c0.w()) {
                canvas.save();
                canvas.translate(ygbVar.J, ygbVar.K + i);
                zgbVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(ygbVar.J, ygbVar.K + i);
                d(this.g, canvas, arrayList3);
                jn update = nn.update(0, ygbVar, this.f, this.g);
                this.f = update;
                nn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, ygbVar.J, ygbVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    vgb[] vgbVarArr = this.h;
                    if (i4 >= vgbVarArr.length) {
                        break;
                    }
                    vgb vgbVar = vgbVarArr[i4];
                    if (vgbVar != null) {
                        canvas.save();
                        float f3 = vgbVar.c;
                        float f4 = vgbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = ygbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(ygbVar.J + f4, ygbVar.K + i + vgbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, vgbVar.b.getWidth(), vgbVar.b.getHeight(), (int) (ygbVar.x * 255.0f), 31);
                                d(vgbVar.b, canvas, arrayList);
                                if (z) {
                                    f(vgbVar.b, ygbVar.J + vgbVar.e, ygbVar.K + i + vgbVar.f);
                                }
                                vgbVar.b.draw(canvas);
                                jn update2 = nn.update(0, ygbVar, vgbVar.a, vgbVar.b);
                                vgbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                nn.drawAnimatedEmojis(canvas, vgbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, ygbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = nm.V1(f3, f4, f5);
                            float V12 = nm.V1(vgbVar.d, vgbVar.f, i63.g.getInterpolation(ygbVar.x));
                            canvas.translate(ygbVar.J + V1, ygbVar.K + i + V12);
                            if (z) {
                                f(vgbVar.b, ygbVar.J + V1, ygbVar.K + i + V12);
                            }
                            vgbVar.b.draw(canvas);
                            jn update3 = nn.update(0, ygbVar, vgbVar.a, vgbVar.b);
                            vgbVar.a = update3;
                            nn.drawAnimatedEmojis(canvas, vgbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(ygbVar.J, ygbVar.K + i);
            if (zgbVar.c0.w()) {
                zgbVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            jn update4 = nn.update(0, ygbVar, this.d, this.e);
            this.d = update4;
            nn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, ygbVar.J, ygbVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(ygbVar.J, (nm.Y1(ygbVar.x, this.m, this.l) + ygbVar.K) - this.p.b());
            ugb ugbVar2 = this.p;
            int width2 = ygbVar.getWidth();
            int i6 = ygbVar.J;
            ugbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            kza.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        ygb ygbVar = this.v;
        zgb zgbVar = ygbVar.O;
        TextPaint textPaint = ygbVar.d;
        xgb[] xgbVarArr = ygbVar.r;
        TextPaint textPaint2 = ygbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            ugb ugbVar = this.o;
            if (ugbVar != null) {
                i6 = nm.M(4.0f) + ugbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            ugb ugbVar2 = this.p;
            if (ugbVar2 != null) {
                i6 = y69.v(4.0f, ugbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == xgbVarArr[0]) {
                ygbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = ygb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        ugb ugbVar3 = this.o;
        if (ugbVar3 != null) {
            i2 = nm.M(8.0f) + ugbVar3.b();
        } else {
            i2 = 0;
        }
        ugb ugbVar4 = this.p;
        if (ugbVar4 != null) {
            this.l = y69.v(8.0f, ugbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        ygbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    ygbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (ygbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == xgbVarArr[0]) {
                String M0 = fj6.M0(2131744862, null);
                ygbVar.w = ygb.a(i, textPaint, M0);
                ygbVar.h = ((ygbVar.K + i2) + topPadding) - nm.O(0.3f);
                ygbVar.n = (ygbVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            ugb ugbVar5 = this.o;
            if (ugbVar5 != null) {
                i4 = nm.M(8.0f) + ugbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            ugb ugbVar6 = this.p;
            if (ugbVar6 != null) {
                i5 = nm.M(8.0f) + ugbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = ygb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            kza.c(zgbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    vgb[] vgbVarArr = this.h;
                    if (i8 >= vgbVarArr.length) {
                        break;
                    }
                    vgb vgbVar = vgbVarArr[i8];
                    if (vgbVar != null) {
                        nn.release(zgbVar, vgbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new vgb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = ygb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < ygbVar.n - nm.M(16.0f)) {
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
            if (this == xgbVarArr[0]) {
                ygbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            kza.c(ygbVar, this.e, stack, arrayList);
        }
        int i10 = ygbVar.J;
        int i11 = ygbVar.K;
        om0 om0Var = this.k;
        om0Var.b = i10;
        om0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            ygb ygbVar = this.v;
            float f5 = lineLeft - (ygbVar.J / 3.0f);
            float lineRight = (ygbVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (ygbVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (ygbVar.K / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, ugb ugbVar, ugb ugbVar2) {
        this.n = charSequence;
        this.o = ugbVar;
        this.p = ugbVar2;
        ygb ygbVar = this.v;
        if (ugbVar != null) {
            wgb wgbVar = new wgb(this, (byte) 0);
            ugbVar.r = ygbVar;
            ugbVar.s = wgbVar;
            new al9(ygbVar);
            ugbVar.j.setCallback(ygbVar);
            ugbVar.h.a = ygbVar;
            ugbVar.i.a = ygbVar;
            ugbVar.c();
        }
        ugb ugbVar3 = this.p;
        if (ugbVar3 != null) {
            wgb wgbVar2 = new wgb(this, (byte) 1);
            ugbVar3.r = ygbVar;
            ugbVar3.s = wgbVar2;
            new al9(ygbVar);
            ugbVar3.j.setCallback(ygbVar);
            ugbVar3.h.a = ygbVar;
            ugbVar3.i.a = ygbVar;
            ugbVar3.c();
        }
        ygbVar.s = 0;
        ygbVar.requestLayout();
    }
}

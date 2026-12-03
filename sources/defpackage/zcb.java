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
public final class zcb {
    public pa6 a;
    public pm b;
    public final la6 c;
    public lm d;
    public StaticLayout e;
    public lm f;
    public StaticLayout g;
    public xcb[] h;
    public final ArrayList i;
    public final Stack j;
    public final ll0 k;
    public int l;
    public int m;
    public CharSequence n;
    public wcb o;
    public wcb p;
    public boolean q;
    public final um r;
    public final we6 s;
    private Path t;
    public final AtomicReference u;
    public final adb v;

    public zcb(adb adbVar) {
        this.v = adbVar;
        this.c = new la6(adbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new um(adbVar.L, 0L, 400L, k63.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new ll0(adbVar, arrayList, new xoa(this, (byte) 19));
        we6 we6Var = new we6();
        this.s = we6Var;
        we6Var.l(this.t);
        we6Var.j(4.0f);
        we6Var.g(wtb.p1(0.3f, -1), wtb.p1(0.1f, -1), wtb.p1(0.2f, -1), wtb.p1(0.7f, -1));
        we6Var.setCallback(adbVar);
    }

    public final int a(int i) {
        int i2;
        wcb wcbVar = this.o;
        int i3 = 0;
        if (wcbVar != null) {
            i2 = pl.M(8.0f) + wcbVar.b();
        } else {
            i2 = 0;
        }
        wcb wcbVar2 = this.p;
        if (wcbVar2 != null) {
            i3 = pl.M(8.0f) + wcbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        adb adbVar = this.v;
        if (staticLayout == null) {
            return i - ((adbVar.H << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!adbVar.b) {
            return i - ((adbVar.H << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * adbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        adb adbVar = this.v;
        bdb bdbVar = adbVar.L;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float T1 = pl.T1(f, 0.7f * f, d);
            if (T1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, bdbVar.getWidth(), bdbVar.getHeight(), (int) (T1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            we6 we6Var = this.s;
            we6Var.setAlpha((int) (d * 255.0f * T1));
            we6Var.draw(canvas2);
            adbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        adb adbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = adbVar.a;
        bdb bdbVar = adbVar.L;
        if (this.o != null) {
            canvas.save();
            canvas.translate(adbVar.G, adbVar.H);
            wcb wcbVar = this.o;
            int width = adbVar.getWidth();
            int i3 = adbVar.G;
            wcbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = pl.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(adbVar.G, adbVar.H + i);
        if (this.c.g(canvas)) {
            adbVar.invalidate();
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
            if (bdbVar.W.w()) {
                canvas.save();
                canvas.translate(adbVar.G, adbVar.H + i);
                bdbVar.W.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(adbVar.G, adbVar.H + i);
                d(this.g, canvas, arrayList3);
                lm update = pm.update(0, adbVar, this.f, this.g);
                this.f = update;
                pm.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, adbVar.G, adbVar.H + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    xcb[] xcbVarArr = this.h;
                    if (i4 >= xcbVarArr.length) {
                        break;
                    }
                    xcb xcbVar = xcbVarArr[i4];
                    if (xcbVar != null) {
                        canvas.save();
                        float f3 = xcbVar.c;
                        float f4 = xcbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = adbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(adbVar.G + f4, adbVar.H + i + xcbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, xcbVar.b.getWidth(), xcbVar.b.getHeight(), (int) (adbVar.x * 255.0f), 31);
                                d(xcbVar.b, canvas, arrayList);
                                if (z) {
                                    f(xcbVar.b, adbVar.G + xcbVar.e, adbVar.H + i + xcbVar.f);
                                }
                                xcbVar.b.draw(canvas);
                                lm update2 = pm.update(0, adbVar, xcbVar.a, xcbVar.b);
                                xcbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                pm.drawAnimatedEmojis(canvas, xcbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, adbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float T1 = pl.T1(f3, f4, f5);
                            float T12 = pl.T1(xcbVar.d, xcbVar.f, k63.g.getInterpolation(adbVar.x));
                            canvas.translate(adbVar.G + T1, adbVar.H + i + T12);
                            if (z) {
                                f(xcbVar.b, adbVar.G + T1, adbVar.H + i + T12);
                            }
                            xcbVar.b.draw(canvas);
                            lm update3 = pm.update(0, adbVar, xcbVar.a, xcbVar.b);
                            xcbVar.a = update3;
                            pm.drawAnimatedEmojis(canvas, xcbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(adbVar.G, adbVar.H + i);
            if (bdbVar.W.w()) {
                bdbVar.W.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            lm update4 = pm.update(0, adbVar, this.d, this.e);
            this.d = update4;
            pm.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, adbVar.G, adbVar.H + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(adbVar.G, (pl.W1(adbVar.x, this.m, this.l) + adbVar.H) - this.p.b());
            wcb wcbVar2 = this.p;
            int width2 = adbVar.getWidth();
            int i6 = adbVar.G;
            wcbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            fva.h(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        adb adbVar = this.v;
        bdb bdbVar = adbVar.L;
        TextPaint textPaint = adbVar.d;
        zcb[] zcbVarArr = adbVar.r;
        TextPaint textPaint2 = adbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            wcb wcbVar = this.o;
            if (wcbVar != null) {
                i6 = pl.M(4.0f) + wcbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            wcb wcbVar2 = this.p;
            if (wcbVar2 != null) {
                i6 = ep9.v(4.0f, wcbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == zcbVarArr[0]) {
                adbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = adb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        wcb wcbVar3 = this.o;
        if (wcbVar3 != null) {
            i2 = pl.M(8.0f) + wcbVar3.b();
        } else {
            i2 = 0;
        }
        wcb wcbVar4 = this.p;
        if (wcbVar4 != null) {
            this.l = ep9.v(8.0f, wcbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        adbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    adbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (adbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == zcbVarArr[0]) {
                String M0 = qf6.M0(2131745052, null);
                adbVar.w = adb.a(i, textPaint, M0);
                adbVar.h = ((adbVar.H + i2) + topPadding) - pl.O(0.3f);
                adbVar.n = (adbVar.G + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            wcb wcbVar5 = this.o;
            if (wcbVar5 != null) {
                i4 = pl.M(8.0f) + wcbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            wcb wcbVar6 = this.p;
            if (wcbVar6 != null) {
                i5 = pl.M(8.0f) + wcbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = adb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            fva.c(bdbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    xcb[] xcbVarArr = this.h;
                    if (i8 >= xcbVarArr.length) {
                        break;
                    }
                    xcb xcbVar = xcbVarArr[i8];
                    if (xcbVar != null) {
                        pm.release(bdbVar, xcbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new xcb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = adb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < adbVar.n - pl.M(16.0f)) {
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
            if (this == zcbVarArr[0]) {
                adbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            fva.c(adbVar, this.e, stack, arrayList);
        }
        int i10 = adbVar.G;
        int i11 = adbVar.H;
        ll0 ll0Var = this.k;
        ll0Var.b = i10;
        ll0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            adb adbVar = this.v;
            float f5 = lineLeft - (adbVar.G / 3.0f);
            float lineRight = (adbVar.G / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (adbVar.H / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (adbVar.H / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, wcb wcbVar, wcb wcbVar2) {
        this.n = charSequence;
        this.o = wcbVar;
        this.p = wcbVar2;
        adb adbVar = this.v;
        if (wcbVar != null) {
            ycb ycbVar = new ycb(this, (byte) 0);
            wcbVar.r = adbVar;
            wcbVar.s = ycbVar;
            new kg9(adbVar);
            wcbVar.j.setCallback(adbVar);
            wcbVar.h.a = adbVar;
            wcbVar.i.a = adbVar;
            wcbVar.c();
        }
        wcb wcbVar3 = this.p;
        if (wcbVar3 != null) {
            ycb ycbVar2 = new ycb(this, (byte) 1);
            wcbVar3.r = adbVar;
            wcbVar3.s = ycbVar2;
            new kg9(adbVar);
            wcbVar3.j.setCallback(adbVar);
            wcbVar3.h.a = adbVar;
            wcbVar3.i.a = adbVar;
            wcbVar3.c();
        }
        adbVar.s = 0;
        adbVar.requestLayout();
    }
}

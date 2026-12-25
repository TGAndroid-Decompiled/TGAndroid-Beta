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
public final class wpb {
    public uj6 a;
    public co b;
    public final qj6 c;
    public yn d;
    public StaticLayout e;
    public yn f;
    public StaticLayout g;
    public upb[] h;
    public final ArrayList i;
    public final Stack j;
    public final nn0 k;
    public int l;
    public int m;
    public CharSequence n;
    public tpb o;
    public tpb p;
    public boolean q;
    public final io r;
    public final ao6 s;
    private Path t;
    public final AtomicReference u;
    public final xpb v;

    public wpb(xpb xpbVar) {
        this.v = xpbVar;
        this.c = new qj6(xpbVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new io(xpbVar.O, 0L, 400L, k93.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new nn0(xpbVar, arrayList, new cka(this, (byte) 25));
        ao6 ao6Var = new ao6();
        this.s = ao6Var;
        ao6Var.m(this.t);
        ao6Var.k(4.0f);
        ao6Var.h(d7c.q1(0.3f, -1), d7c.q1(0.1f, -1), d7c.q1(0.2f, -1), d7c.q1(0.7f, -1));
        ao6Var.setCallback(xpbVar);
    }

    public final int a(int i) {
        int i2;
        tpb tpbVar = this.o;
        int i3 = 0;
        if (tpbVar != null) {
            i2 = cn.M(8.0f) + tpbVar.b();
        } else {
            i2 = 0;
        }
        tpb tpbVar2 = this.p;
        if (tpbVar2 != null) {
            i3 = cn.M(8.0f) + tpbVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        xpb xpbVar = this.v;
        if (staticLayout == null) {
            return i - ((xpbVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!xpbVar.b) {
            return i - ((xpbVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * xpbVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        xpb xpbVar = this.v;
        ypb ypbVar = xpbVar.O;
        float e = this.r.e(this.q);
        if (f > 0.0f) {
            float V1 = cn.V1(f, 0.7f * f, e);
            if (V1 >= 1.0f) {
                c(canvas, e);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, ypbVar.getWidth(), ypbVar.getHeight(), (int) (V1 * 255.0f), 31);
                c(canvas2, e);
                canvas2.restore();
            }
            if (e <= 0.0f && !this.q) {
                return;
            }
            ao6 ao6Var = this.s;
            ao6Var.setAlpha((int) (e * 255.0f * V1));
            ao6Var.draw(canvas2);
            xpbVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        xpb xpbVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = xpbVar.a;
        ypb ypbVar = xpbVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(xpbVar.J, xpbVar.K);
            tpb tpbVar = this.o;
            int width = xpbVar.getWidth();
            int i3 = xpbVar.J;
            tpbVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = cn.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(xpbVar.J, xpbVar.K + i);
        if (this.c.g(canvas)) {
            xpbVar.invalidate();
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
            if (ypbVar.c0.w()) {
                canvas.save();
                canvas.translate(xpbVar.J, xpbVar.K + i);
                ypbVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(xpbVar.J, xpbVar.K + i);
                d(this.g, canvas, arrayList3);
                yn update = co.update(0, xpbVar, this.f, this.g);
                this.f = update;
                co.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, xpbVar.J, xpbVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    upb[] upbVarArr = this.h;
                    if (i4 >= upbVarArr.length) {
                        break;
                    }
                    upb upbVar = upbVarArr[i4];
                    if (upbVar != null) {
                        canvas.save();
                        float f3 = upbVar.c;
                        float f4 = upbVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = xpbVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(xpbVar.J + f4, xpbVar.K + i + upbVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, upbVar.b.getWidth(), upbVar.b.getHeight(), (int) (xpbVar.x * 255.0f), 31);
                                d(upbVar.b, canvas, arrayList);
                                if (z) {
                                    f(upbVar.b, xpbVar.J + upbVar.e, xpbVar.K + i + upbVar.f);
                                }
                                upbVar.b.draw(canvas);
                                yn update2 = co.update(0, xpbVar, upbVar.a, upbVar.b);
                                upbVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                co.drawAnimatedEmojis(canvas, upbVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, xpbVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float V1 = cn.V1(f3, f4, f5);
                            float V12 = cn.V1(upbVar.d, upbVar.f, k93.g.getInterpolation(xpbVar.x));
                            canvas.translate(xpbVar.J + V1, xpbVar.K + i + V12);
                            if (z) {
                                f(upbVar.b, xpbVar.J + V1, xpbVar.K + i + V12);
                            }
                            upbVar.b.draw(canvas);
                            yn update3 = co.update(0, xpbVar, upbVar.a, upbVar.b);
                            upbVar.a = update3;
                            co.drawAnimatedEmojis(canvas, upbVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(xpbVar.J, xpbVar.K + i);
            if (ypbVar.c0.w()) {
                ypbVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            yn update4 = co.update(0, xpbVar, this.d, this.e);
            this.d = update4;
            co.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, xpbVar.J, xpbVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(xpbVar.J, (cn.Y1(xpbVar.x, this.m, this.l) + xpbVar.K) - this.p.b());
            tpb tpbVar2 = this.p;
            int width2 = xpbVar.getWidth();
            int i6 = xpbVar.J;
            tpbVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            z7b.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        xpb xpbVar = this.v;
        ypb ypbVar = xpbVar.O;
        TextPaint textPaint = xpbVar.d;
        wpb[] wpbVarArr = xpbVar.r;
        TextPaint textPaint2 = xpbVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            tpb tpbVar = this.o;
            if (tpbVar != null) {
                i6 = cn.M(4.0f) + tpbVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            tpb tpbVar2 = this.p;
            if (tpbVar2 != null) {
                i6 = hd9.v(4.0f, tpbVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == wpbVarArr[0]) {
                xpbVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = xpb.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        tpb tpbVar3 = this.o;
        if (tpbVar3 != null) {
            i2 = cn.M(8.0f) + tpbVar3.b();
        } else {
            i2 = 0;
        }
        tpb tpbVar4 = this.p;
        if (tpbVar4 != null) {
            this.l = hd9.v(8.0f, tpbVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        xpbVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    xpbVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (xpbVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == wpbVarArr[0]) {
                String M0 = uo6.M0(2131744895, null);
                xpbVar.w = xpb.a(i, textPaint, M0);
                xpbVar.h = ((xpbVar.K + i2) + topPadding) - cn.O(0.3f);
                xpbVar.n = (xpbVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            tpb tpbVar5 = this.o;
            if (tpbVar5 != null) {
                i4 = cn.M(8.0f) + tpbVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            tpb tpbVar6 = this.p;
            if (tpbVar6 != null) {
                i5 = cn.M(8.0f) + tpbVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = xpb.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            z7b.c(ypbVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    upb[] upbVarArr = this.h;
                    if (i8 >= upbVarArr.length) {
                        break;
                    }
                    upb upbVar = upbVarArr[i8];
                    if (upbVar != null) {
                        co.release(ypbVar, upbVar.a);
                    }
                    i8++;
                }
            }
            this.h = new upb[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = xpb.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < xpbVar.n - cn.M(16.0f)) {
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
            if (this == wpbVarArr[0]) {
                xpbVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            z7b.c(xpbVar, this.e, stack, arrayList);
        }
        int i10 = xpbVar.J;
        int i11 = xpbVar.K;
        nn0 nn0Var = this.k;
        nn0Var.b = i10;
        nn0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            xpb xpbVar = this.v;
            float f5 = lineLeft - (xpbVar.J / 3.0f);
            float lineRight = (xpbVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (xpbVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (xpbVar.K / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, tpb tpbVar, tpb tpbVar2) {
        this.n = charSequence;
        this.o = tpbVar;
        this.p = tpbVar2;
        xpb xpbVar = this.v;
        if (tpbVar != null) {
            vpb vpbVar = new vpb(this, (byte) 0);
            tpbVar.r = xpbVar;
            tpbVar.s = vpbVar;
            new sr9(xpbVar);
            tpbVar.j.setCallback(xpbVar);
            tpbVar.h.a = xpbVar;
            tpbVar.i.a = xpbVar;
            tpbVar.c();
        }
        tpb tpbVar3 = this.p;
        if (tpbVar3 != null) {
            vpb vpbVar2 = new vpb(this, (byte) 1);
            tpbVar3.r = xpbVar;
            tpbVar3.s = vpbVar2;
            new sr9(xpbVar);
            tpbVar3.j.setCallback(xpbVar);
            tpbVar3.h.a = xpbVar;
            tpbVar3.i.a = xpbVar;
            tpbVar3.c();
        }
        xpbVar.s = 0;
        xpbVar.requestLayout();
    }
}

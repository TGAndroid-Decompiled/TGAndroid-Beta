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
public final class xob {
    public ni6 a;
    public cn b;
    public final ji6 c;
    public ym d;
    public StaticLayout e;
    public ym f;
    public StaticLayout g;
    public vob[] h;
    public final ArrayList i;
    public final Stack j;
    public final nm0 k;
    public int l;
    public int m;
    public CharSequence n;
    public uob o;
    public uob p;
    public boolean q;
    public final hn r;
    public final um6 s;
    private Path t;
    public final AtomicReference u;
    public final yob v;

    public xob(yob yobVar) {
        this.v = yobVar;
        this.c = new ji6(yobVar);
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.j = new Stack();
        this.n = "";
        this.r = new hn(yobVar.O, 0L, 400L, i83.h);
        this.t = new Path();
        this.u = new AtomicReference();
        this.k = new nm0(yobVar, arrayList, new uva(this, (byte) 22));
        um6 um6Var = new um6();
        this.s = um6Var;
        um6Var.m(this.t);
        um6Var.k(4.0f);
        um6Var.h(j6c.p1(0.3f, -1), j6c.p1(0.1f, -1), j6c.p1(0.2f, -1), j6c.p1(0.7f, -1));
        um6Var.setCallback(yobVar);
    }

    public final int a(int i) {
        int i2;
        uob uobVar = this.o;
        int i3 = 0;
        if (uobVar != null) {
            i2 = cm.M(8.0f) + uobVar.b();
        } else {
            i2 = 0;
        }
        uob uobVar2 = this.p;
        if (uobVar2 != null) {
            i3 = cm.M(8.0f) + uobVar2.b();
        }
        int i4 = i2 + i3;
        StaticLayout staticLayout = this.e;
        yob yobVar = this.v;
        if (staticLayout == null) {
            return i - ((yobVar.K << 1) + this.l);
        }
        int lineCount = staticLayout.getLineCount();
        if (!yobVar.b) {
            return i - ((yobVar.K << 1) + this.l);
        }
        return (i - ((Math.min(3, lineCount) + 1) * yobVar.c.getFontMetricsInt(null))) - i4;
    }

    public final void b(Canvas canvas, float f) {
        Canvas canvas2;
        yob yobVar = this.v;
        zob zobVar = yobVar.O;
        float d = this.r.d(this.q);
        if (f > 0.0f) {
            float U1 = cm.U1(f, 0.7f * f, d);
            if (U1 >= 1.0f) {
                c(canvas, d);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, zobVar.getWidth(), zobVar.getHeight(), (int) (U1 * 255.0f), 31);
                c(canvas2, d);
                canvas2.restore();
            }
            if (d <= 0.0f && !this.q) {
                return;
            }
            um6 um6Var = this.s;
            um6Var.setAlpha((int) (d * 255.0f * U1));
            um6Var.draw(canvas2);
            yobVar.invalidate();
        }
    }

    public final void c(Canvas canvas, float f) {
        int i;
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        yob yobVar = this.v;
        PorterDuffColorFilter porterDuffColorFilter = yobVar.a;
        zob zobVar = yobVar.O;
        if (this.o != null) {
            canvas.save();
            canvas.translate(yobVar.J, yobVar.K);
            uob uobVar = this.o;
            int width = yobVar.getWidth();
            int i3 = yobVar.J;
            uobVar.a(canvas, (width - i3) - i3);
            int b = this.o.b();
            canvas.restore();
            i = cm.M(8.0f) + b;
        } else {
            i = 0;
        }
        canvas.save();
        canvas.translate(yobVar.J, yobVar.K + i);
        if (this.c.g(canvas)) {
            yobVar.invalidate();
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
            if (zobVar.c0.w()) {
                canvas.save();
                canvas.translate(yobVar.J, yobVar.K + i);
                zobVar.c0.V(canvas);
                canvas.restore();
            }
            if (this.g != null) {
                canvas.save();
                canvas.translate(yobVar.J, yobVar.K + i);
                d(this.g, canvas, arrayList3);
                ym update = cn.update(0, yobVar, this.f, this.g);
                this.f = update;
                cn.drawAnimatedEmojis(canvas, this.g, update, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
                arrayList = arrayList3;
                canvas.restore();
                if (z) {
                    f(this.g, yobVar.J, yobVar.K + i);
                }
            } else {
                arrayList = arrayList3;
            }
            if (this.h != null) {
                int i4 = 0;
                while (true) {
                    vob[] vobVarArr = this.h;
                    if (i4 >= vobVarArr.length) {
                        break;
                    }
                    vob vobVar = vobVarArr[i4];
                    if (vobVar != null) {
                        canvas.save();
                        float f3 = vobVar.c;
                        float f4 = vobVar.e;
                        int i5 = (f3 > f4 ? 1 : (f3 == f4 ? 0 : -1));
                        float f5 = yobVar.x;
                        if (i5 == 0) {
                            if (f5 != f2) {
                                canvas.translate(yobVar.J + f4, yobVar.K + i + vobVar.f);
                                canvas.saveLayerAlpha(0.0f, 0.0f, vobVar.b.getWidth(), vobVar.b.getHeight(), (int) (yobVar.x * 255.0f), 31);
                                d(vobVar.b, canvas, arrayList);
                                if (z) {
                                    f(vobVar.b, yobVar.J + vobVar.e, yobVar.K + i + vobVar.f);
                                }
                                vobVar.b.draw(canvas);
                                ym update2 = cn.update(0, yobVar, vobVar.a, vobVar.b);
                                vobVar.a = update2;
                                arrayList2 = arrayList;
                                i2 = i4;
                                cn.drawAnimatedEmojis(canvas, vobVar.b, update2, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, yobVar.x, porterDuffColorFilter);
                                canvas.restore();
                            }
                        } else {
                            arrayList2 = arrayList;
                            i2 = i4;
                            float U1 = cm.U1(f3, f4, f5);
                            float U12 = cm.U1(vobVar.d, vobVar.f, i83.g.getInterpolation(yobVar.x));
                            canvas.translate(yobVar.J + U1, yobVar.K + i + U12);
                            if (z) {
                                f(vobVar.b, yobVar.J + U1, yobVar.K + i + U12);
                            }
                            vobVar.b.draw(canvas);
                            ym update3 = cn.update(0, yobVar, vobVar.a, vobVar.b);
                            vobVar.a = update3;
                            cn.drawAnimatedEmojis(canvas, vobVar.b, update3, 0.0f, arrayList2, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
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
            canvas.translate(yobVar.J, yobVar.K + i);
            if (zobVar.c0.w()) {
                zobVar.c0.V(canvas);
            }
            d(this.e, canvas, arrayList3);
            ym update4 = cn.update(0, yobVar, this.d, this.e);
            this.d = update4;
            cn.drawAnimatedEmojis(canvas, this.e, update4, 0.0f, arrayList3, 0.0f, 0.0f, 0.0f, 1.0f, porterDuffColorFilter);
            canvas.restore();
            if (z) {
                f(this.e, yobVar.J, yobVar.K + i);
            }
        }
        if (this.p != null) {
            canvas.save();
            canvas.translate(yobVar.J, (cm.X1(yobVar.x, this.m, this.l) + yobVar.K) - this.p.b());
            uob uobVar2 = this.p;
            int width2 = yobVar.getWidth();
            int i6 = yobVar.J;
            uobVar2.a(canvas, (width2 - i6) - i6);
            canvas.restore();
        }
    }

    public final void d(StaticLayout staticLayout, Canvas canvas, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            b7b.g(this.v, false, -1, 0, this.u, 0, staticLayout, arrayList, canvas, false);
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
        yob yobVar = this.v;
        zob zobVar = yobVar.O;
        TextPaint textPaint = yobVar.d;
        xob[] xobVarArr = yobVar.r;
        TextPaint textPaint2 = yobVar.c;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        Stack stack = this.j;
        ArrayList arrayList = this.i;
        if (isEmpty) {
            this.e = null;
            this.l = 0;
            uob uobVar = this.o;
            if (uobVar != null) {
                i6 = cm.M(4.0f) + uobVar.b();
                this.l = i6;
            } else {
                i6 = 0;
            }
            uob uobVar2 = this.p;
            if (uobVar2 != null) {
                i6 = le9.w(4.0f, uobVar2.b(), i6);
                this.l = i6;
            }
            this.m = i6;
            if (this == xobVarArr[0]) {
                yobVar.w = null;
            }
            this.g = null;
            stack.addAll(arrayList);
            arrayList.clear();
            return;
        }
        StaticLayout a = yob.a(i, textPaint2, this.n);
        this.e = a;
        this.l = a.getHeight();
        uob uobVar3 = this.o;
        if (uobVar3 != null) {
            i2 = cm.M(8.0f) + uobVar3.b();
        } else {
            i2 = 0;
        }
        uob uobVar4 = this.p;
        if (uobVar4 != null) {
            this.l = le9.w(8.0f, uobVar4.b(), this.l);
        }
        this.l += i2;
        float measureText = textPaint2.measureText(" ");
        if (this.e.getLineCount() > 3) {
            z = true;
        } else {
            z = false;
        }
        yobVar.b = z;
        if (z) {
            i3 = 3;
            if (this.e.getLineCount() == 4) {
                if (TextUtils.getTrimmedLength(this.n.subSequence(this.e.getLineStart(2), this.e.getLineEnd(2))) == 0) {
                    yobVar.b = false;
                }
            }
        } else {
            i3 = 3;
        }
        if (yobVar.b) {
            float topPadding = this.e.getTopPadding() + this.e.getLineTop(2);
            if (this == xobVarArr[0]) {
                String M0 = on6.M0(2131744937, null);
                yobVar.w = yob.a(i, textPaint, M0);
                yobVar.h = ((yobVar.K + i2) + topPadding) - cm.O(0.3f);
                yobVar.n = (yobVar.J + i) - textPaint.measureText(M0);
            }
            int topPadding2 = this.e.getTopPadding() + this.e.getLineBottom(2);
            uob uobVar5 = this.o;
            if (uobVar5 != null) {
                i4 = cm.M(8.0f) + uobVar5.b();
            } else {
                i4 = 0;
            }
            int i7 = topPadding2 + i4;
            uob uobVar6 = this.p;
            if (uobVar6 != null) {
                i5 = cm.M(8.0f) + uobVar6.b();
            } else {
                i5 = 0;
            }
            this.m = i7 + i5;
            this.g = yob.a(i, textPaint2, this.n.subSequence(0, this.e.getLineEnd(2)));
            stack.addAll(arrayList);
            arrayList.clear();
            b7b.c(zobVar, this.e, stack, arrayList);
            float lineRight = this.e.getLineRight(2) + measureText;
            if (this.h != null) {
                int i8 = 0;
                while (true) {
                    vob[] vobVarArr = this.h;
                    if (i8 >= vobVarArr.length) {
                        break;
                    }
                    vob vobVar = vobVarArr[i8];
                    if (vobVar != null) {
                        cn.release(zobVar, vobVar.a);
                    }
                    i8++;
                }
            }
            this.h = new vob[this.e.getLineCount() - 3];
            if (arrayList.isEmpty()) {
                for (int i9 = i3; i9 < this.e.getLineCount(); i9++) {
                    int lineStart = this.e.getLineStart(i9);
                    int lineEnd = this.e.getLineEnd(i9);
                    CharSequence subSequence = this.n.subSequence(Math.min(lineStart, lineEnd), Math.max(lineStart, lineEnd));
                    if (TextUtils.isEmpty(subSequence)) {
                        this.h[i9 - 3] = null;
                    } else {
                        StaticLayout a2 = yob.a(i, textPaint2, subSequence);
                        ?? obj = new Object();
                        this.h[i9 - 3] = obj;
                        obj.b = a2;
                        obj.e = this.e.getLineLeft(i9);
                        obj.f = this.e.getTopPadding() + this.e.getLineTop(i9);
                        if (lineRight < yobVar.n - cm.M(16.0f)) {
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
            if (this == xobVarArr[0]) {
                yobVar.w = null;
            }
            this.g = null;
            this.m = this.l;
            stack.addAll(arrayList);
            arrayList.clear();
            b7b.c(yobVar, this.e, stack, arrayList);
        }
        int i10 = yobVar.J;
        int i11 = yobVar.K;
        nm0 nm0Var = this.k;
        nm0Var.b = i10;
        nm0Var.c = i11;
    }

    public final void f(Layout layout, float f, float f2) {
        float f3;
        float f4 = 0.0f;
        int i = 0;
        while (i < layout.getLineCount()) {
            float lineLeft = layout.getLineLeft(i);
            yob yobVar = this.v;
            float f5 = lineLeft - (yobVar.J / 3.0f);
            float lineRight = (yobVar.J / 3.0f) + layout.getLineRight(i);
            if (i == 0) {
                f4 = layout.getLineTop(i) - (yobVar.K / 3.0f);
            }
            float lineBottom = layout.getLineBottom(i);
            if (i >= layout.getLineCount() - 1) {
                f3 = (yobVar.K / 3.0f) + lineBottom;
            } else {
                f3 = lineBottom;
            }
            this.t.addRect(f + f5, f2 + f4, f + lineRight, f2 + f3, Path.Direction.CW);
            i++;
            f4 = f3;
        }
    }

    public final void g(CharSequence charSequence, uob uobVar, uob uobVar2) {
        this.n = charSequence;
        this.o = uobVar;
        this.p = uobVar2;
        yob yobVar = this.v;
        if (uobVar != null) {
            wob wobVar = new wob(this, (byte) 0);
            uobVar.r = yobVar;
            uobVar.s = wobVar;
            new ar9(yobVar);
            uobVar.j.setCallback(yobVar);
            uobVar.h.a = yobVar;
            uobVar.i.a = yobVar;
            uobVar.c();
        }
        uob uobVar3 = this.p;
        if (uobVar3 != null) {
            wob wobVar2 = new wob(this, (byte) 1);
            uobVar3.r = yobVar;
            uobVar3.s = wobVar2;
            new ar9(yobVar);
            uobVar3.j.setCallback(yobVar);
            uobVar3.h.a = yobVar;
            uobVar3.i.a = yobVar;
            uobVar3.c();
        }
        yobVar.s = 0;
        yobVar.requestLayout();
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class y35 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public fp5 c;
    public FrameLayout d;
    public boolean j;
    public ColorMatrixColorFilter k;
    public boolean l;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public final ArrayList a = new ArrayList();
    public final RenderNode e = iw1.m();
    public final x35 f = new x35(this, 1);
    public final x35 g = new x35(this, 2);
    public final x35 h = new x35(this, 3);
    public final x35 i = new x35(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        if (i3 > i2 / 2) {
            return i3 - i2;
        }
        if (i3 < (-i2) / 2) {
            return i3 + i2;
        }
        return i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        RectF rectF2;
        byte b;
        for (int i3 = 0; i3 < this.b; i3++) {
            w35 w35Var = (w35) this.a.get(i3);
            if (RectF.intersects(w35Var.a, rectF)) {
                if (go4.c(i)) {
                    rectF2 = w35Var.d;
                } else {
                    rectF2 = w35Var.c;
                }
                if (go4.c(i)) {
                    b = w35Var.p;
                } else {
                    b = w35Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = w35Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(w35Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            w35 w35Var = (w35) this.a.get(i2);
            if (w35Var.a.intersects(f, f2, f3, f4)) {
                if (go4.c(i)) {
                    rectF = w35Var.d;
                } else {
                    rectF = w35Var.c;
                }
                if (go4.c(i)) {
                    b = w35Var.p;
                } else {
                    b = w35Var.o;
                }
                RenderNode a = w35Var.a(i);
                canvas.save();
                canvas.clipRect(w35Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final x35 d(int i) {
        int F = zs8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    ei6.j("Unknown source index: ".concat(go4.B(i)));
                    return null;
                }
                return this.h;
            }
            return this.g;
        }
        return this.f;
    }

    public final void e() {
        int i;
        int ceil;
        int ceil2;
        w35 w35Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 < i3) {
                w35 w35Var2 = (w35) arrayList.get(i2);
                fp5 fp5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = w35Var2.c;
                RectF rectF2 = w35Var2.d;
                float f7 = w35Var2.s;
                byte b = w35Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(c4c.f(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = w35Var2.t;
                byte b2 = w35Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(c4c.f(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = w35Var2.r;
                rectF3.set(w35Var2.a);
                float f9 = -((w35Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = w35Var2.b;
                int i4 = w35Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(w35Var2.u, w35Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(w35Var2.w, w35Var2.x);
                    byte b3 = w35Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        w35Var = w35Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        w35Var = w35Var2;
                    }
                    float f12 = rectF2.top;
                    if (f12 < 0.0f) {
                        rectF2.top = (((float) Math.ceil((-f12) / f5)) * b3) + f12;
                    }
                    if (width > 0) {
                        float f13 = rectF2.right;
                        if (f13 > width) {
                            rectF2.right = f13 - (((float) Math.ceil((f13 - f3) / f4)) * b3);
                        }
                    }
                    if (height > 0) {
                        float f14 = rectF2.bottom;
                        if (f14 > height) {
                            rectF2.bottom = f14 - (((float) Math.ceil((f14 - f) / f2)) * b3);
                        }
                    }
                    w35Var.k = rect.width() / w35Var.o;
                    w35Var.l = rect.height() / w35Var.o;
                    w35Var.m = Math.max(1, Math.round(rectF2.width() / w35Var.p));
                    w35Var.n = Math.max(1, Math.round(rectF2.height() / w35Var.p));
                    w35Var.e.setPosition(0, 0, w35Var.k, w35Var.l);
                    RecordingCanvas beginRecording = w35Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / w35Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    fp5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    w35Var.e.endRecording();
                    w35Var.f.setPosition(0, 0, w35Var.k, w35Var.l);
                    w35Var.f.beginRecording().drawRenderNode(w35Var.e);
                    w35Var.f.endRecording();
                    w35Var.g.setPosition(0, 0, w35Var.m, w35Var.n);
                    RecordingCanvas beginRecording2 = w35Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = w35Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = w35Var.o;
                    byte b5 = w35Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(w35Var.f);
                    w35Var.g.endRecording();
                    if (z) {
                        w35Var.h.setPosition(0, 0, w35Var.k, w35Var.l);
                        w35Var.h.beginRecording().drawRenderNode(w35Var.e);
                        w35Var.h.endRecording();
                        w35Var.i.setPosition(0, 0, w35Var.m, w35Var.n);
                        RecordingCanvas beginRecording3 = w35Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = w35Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = w35Var.o;
                        byte b7 = w35Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(w35Var.h);
                        w35Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    ei6.j("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    w35 w35Var3 = (w35) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = w35Var3.a;
                    RectF rectF5 = w35Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = w35Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(w35Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(w35Var3.a, vxb.Bm);
                    beginRecording4.drawRect(rectF5, vxb.Am);
                }
                this.e.endRecording();
                return;
            }
        }
    }

    public final void f(boolean z) {
        byte b;
        if (this.l == z) {
            return;
        }
        this.l = z;
        byte b2 = 1;
        if (z) {
            b = 5;
        } else {
            b = 1;
        }
        this.m = b;
        if (z) {
            b2 = 10;
        }
        this.n = b2;
        this.o = Math.max((int) b, (int) b2);
        for (int i = 0; i < this.b; i++) {
            ((w35) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(t45 t45Var) {
        ArrayList arrayList;
        this.b = t45Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new w35(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            w35 w35Var = (w35) arrayList.get(i2);
            w35Var.a.set(t45Var.c(i2));
            w35Var.b(this.m, this.n, this.o);
            w35Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            w35Var.u = i3;
            w35Var.v = i4;
            w35Var.w = i5;
            w35Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            w35 w35Var = (w35) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            w35Var.u = i2;
            w35Var.v = i3;
            w35Var.w = i4;
            w35Var.x = i5;
        }
    }
}

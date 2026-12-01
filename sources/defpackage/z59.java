package defpackage;

import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public class z59 extends Path {
    public static final int v = 0;
    public final yc2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final ny2 j;
    public final lm k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public y59 q;
    public final int r;
    public final lrb s;
    public final int t;
    public final ArrayList u;

    public z59(final View view, final ViewParent viewParent, int i, ArrayList<w77> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new lm(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = z59.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = z59.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                }
            }
        }, 350L, 420L, q53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M2 = gl.M(4.0f);
        this.h = M2;
        paint.setPathEffect(new CornerPathEffect(M2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            w77 w77Var = arrayList.get(i5);
            if (w77Var != null && i2 <= w77Var.r && i3 >= (i4 = w77Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = w77Var.n;
                int min = Math.min(i3 - i6, w77Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (w77Var.I && !w77Var.J) {
                    if (w77Var.V) {
                        M = gl.M(14.0f);
                    } else {
                        M = gl.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = w77Var.q(arrayList) + w77Var.f;
                if (w77Var.J) {
                    f2 = gl.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !gl.K1(w77Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = w77Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (w77Var.K && w77Var.h()) {
                    this.m.add(Integer.valueOf(w77Var.c));
                }
            }
        }
        d();
    }

    public static void b(ny2 ny2Var, y59 y59Var, float f, float f2, Rect rect, float f3) {
        lrb lrbVar;
        float f4;
        lrb lrbVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (y59Var.j != null) {
            f4 = lrbVar.getX() - y59Var.k;
        } else {
            f4 = 0.0f;
        }
        if (y59Var.j != null) {
            f7 = lrbVar2.getY() - y59Var.l;
        }
        float S1 = gl.S1(rect.left - f, y59Var.a + f4, f3);
        if (y59Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = y59Var.g + f7;
        }
        float S12 = gl.S1(f5, y59Var.c + f7, f3);
        float S13 = gl.S1(rect.right - f, y59Var.b + f4, f3);
        if (y59Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = y59Var.h + f7;
        }
        ny2Var.addRect(S1, S12, S13, gl.S1(f6, y59Var.d + f7, f3), Path.Direction.CW);
    }

    public final void a(float f, float f2, float f3, float f4) {
        if (f >= f3) {
            return;
        }
        float f5 = this.p;
        float max = Math.max(f5, f);
        float max2 = Math.max(f5, f3);
        float f6 = this.n;
        float f7 = max + f6;
        float f8 = this.o;
        float f9 = f2 + f8;
        float f10 = max2 + f6;
        ?? obj = new Object();
        obj.a = f7 - gl.M(3.0f);
        obj.b = f10 + gl.M(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        lrb lrbVar = this.s;
        obj.j = lrbVar;
        if (lrbVar != null) {
            obj.k = lrbVar.getX();
            obj.l = lrbVar.getY();
        }
        y59 y59Var = this.q;
        if (y59Var != null) {
            float f11 = y59Var.d;
            y59Var.h = (f11 + f9) / 2.0f;
            obj.g = (f11 + f9) / 2.0f;
        }
        this.l.add(obj);
        this.q = obj;
    }

    @Override
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        ny2 ny2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        ny2 ny2Var2 = this.j;
        yc2 yc2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int V1 = gl.V1(e, gl.M(4.0f), 0);
            if (this.h != V1) {
                this.h = V1;
                paint.setPathEffect(new CornerPathEffect(V1));
            }
            ny2Var2.rewind();
            int Y1 = yc2Var.Y1(this.g);
            RectF rectF = gl.P;
            rectF.set(yc2Var.getBackgroundDrawableLeft(), yc2Var.X1(Y1), yc2Var.getBackgroundDrawableRight(), yc2Var.W1(Y1));
            gl.Y1(rect2, rectF, e, rectF);
            ny2Var2.addRect(rectF, Path.Direction.CW);
            ny2Var2.a();
        } else if (this.e) {
            int V12 = gl.V1(e, gl.M(4.0f), 0);
            if (this.h != V12) {
                this.h = V12;
                paint.setPathEffect(new CornerPathEffect(V12));
            }
            ny2Var2.rewind();
            int e2 = yc2Var.e2(-this.c);
            RectF rectF2 = gl.P;
            rectF2.set(yc2Var.getBackgroundDrawableLeft(), yc2Var.X1(e2), yc2Var.getBackgroundDrawableRight(), yc2Var.W1(e2));
            gl.Y1(rect2, rectF2, e, rectF2);
            ny2Var2.addRect(rectF2, Path.Direction.CW);
            ny2Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                ny2 ny2Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    y59 y59Var = (y59) arrayList2.get(i4);
                    if (ny2Var3 != null) {
                        if (y59Var.e) {
                            ny2Var3.a();
                        }
                        ny2 ny2Var4 = ny2Var3;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(ny2Var4, y59Var, f, f2, rect3, f4);
                        ny2Var3 = ny2Var4;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new ny2());
                    }
                    ny2Var3 = (ny2) arrayList.get(i3);
                    ny2Var3.rewind();
                    ny2 ny2Var42 = ny2Var3;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(ny2Var42, y59Var, f, f2, rect32, f42);
                    ny2Var3 = ny2Var42;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (ny2Var3 != null) {
                    ny2Var3.a();
                }
                int alpha = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha * f3), 31);
                paint.setAlpha(255);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha);
                canvas.restore();
                canvas.restore();
                return;
            }
            canvas.translate(f, f2);
            ny2Var2.rewind();
            while (i < arrayList2.size()) {
                ny2 ny2Var5 = ny2Var2;
                b(ny2Var5, (y59) arrayList2.get(i), f, f2, rect2, e);
                i++;
                rect2 = rect;
                ny2Var2 = ny2Var5;
            }
            ny2Var = ny2Var2;
            ny2Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(ny2Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        ny2Var = ny2Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(ny2Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                y59 y59Var = (y59) arrayList.get(i);
                if (i == 0 || ((y59) arrayList.get(i - 1)).i != y59Var.i) {
                    y59Var.e = true;
                    y59Var.c -= gl.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((y59) arrayList.get(i + 1)).i != y59Var.i) {
                    y59Var.f = true;
                    y59Var.d += gl.M(0.66f);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void e(Layout layout, int i, int i2) {
        float lineLeft;
        float lineRight;
        if (i != i2) {
            if (i2 < i) {
                i2 = i;
                i = i2;
            }
            int lineForOffset = layout.getLineForOffset(i);
            int lineForOffset2 = layout.getLineForOffset(i2);
            for (int i3 = lineForOffset; i3 <= lineForOffset2; i3++) {
                int lineStart = layout.getLineStart(i3);
                int lineEnd = layout.getLineEnd(i3);
                if (lineEnd != lineStart && (lineStart + 1 != lineEnd || !Character.isWhitespace(layout.getText().charAt(lineStart)))) {
                    if (i3 == lineForOffset && i > lineStart) {
                        lineLeft = layout.getPrimaryHorizontal(i);
                    } else {
                        lineLeft = layout.getLineLeft(i3);
                    }
                    if (i3 == lineForOffset2 && i2 < lineEnd) {
                        lineRight = layout.getPrimaryHorizontal(i2);
                    } else {
                        lineRight = layout.getLineRight(i3);
                    }
                    a(Math.min(lineLeft, lineRight), layout.getLineTop(i3), Math.max(lineLeft, lineRight), layout.getLineBottom(i3));
                }
            }
        }
    }

    public z59(yc2 yc2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yc2Var;
        this.k = new lm(0.0f, new jc2(yc2Var, (byte) 13), 350L, 420L, q53.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public z59(yc2 yc2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yc2Var;
        this.k = new lm(0.0f, new jc2(yc2Var, (byte) 12), 350L, 420L, q53.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public z59(final View view, final ViewParent viewParent, int i, wp9 wp9Var, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new ny2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new lm(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = z59.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = z59.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                }
            }
        }, 350L, 420L, q53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (wp9Var == null) {
            return;
        }
        ArrayList arrayList = wp9Var.n;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            lrb lrbVar = (lrb) arrayList.get(i4);
            Layout a = lrbVar == null ? null : lrbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) wp9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = lrbVar.getX();
                    this.o = lrbVar.getY();
                    this.s = lrbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (gl.K1(a.getText())) {
                        a.getSelectionPath(j, j2, this);
                    } else {
                        e(a, j, j2);
                    }
                    if (this.l.size() > size) {
                        this.r++;
                    }
                }
            }
        }
        this.t = Math.max(1, this.r);
        d();
    }
}

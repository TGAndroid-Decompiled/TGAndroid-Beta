package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class wf0 extends GradientDrawable {
    public final int[] a;
    public final bu b;
    public final bu c;
    public final bu d;
    public final ArrayList e;
    public final Paint f;
    public boolean g;

    public wf0(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.b = new wta(0);
        this.c = new wta(0);
        this.d = new wta(0);
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.g = false;
        setDither(true);
        this.a = iArr;
        paint.setDither(true);
    }

    public static GradientDrawable.Orientation c(int i) {
        if (i != 0) {
            if (i != 90) {
                if (i != 135) {
                    if (i != 180) {
                        if (i != 225) {
                            if (i != 270) {
                                if (i != 315) {
                                    return GradientDrawable.Orientation.BL_TR;
                                }
                                return GradientDrawable.Orientation.BR_TL;
                            }
                            return GradientDrawable.Orientation.RIGHT_LEFT;
                        }
                        return GradientDrawable.Orientation.TR_BL;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                }
                return GradientDrawable.Orientation.TL_BR;
            }
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
        return GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public static Rect d(GradientDrawable.Orientation orientation, int i, int i2) {
        Rect rect = new Rect();
        switch (uf0.a[orientation.ordinal()]) {
            case 1:
                int i3 = i / 2;
                rect.left = i3;
                rect.top = 0;
                rect.right = i3;
                rect.bottom = i2;
                return rect;
            case 2:
                rect.left = i;
                rect.top = 0;
                rect.right = 0;
                rect.bottom = i2;
                return rect;
            case 3:
                rect.left = i;
                int i4 = i2 / 2;
                rect.top = i4;
                rect.right = 0;
                rect.bottom = i4;
                return rect;
            case 4:
                rect.left = i;
                rect.top = i2;
                rect.right = 0;
                rect.bottom = 0;
                return rect;
            case 5:
                int i5 = i / 2;
                rect.left = i5;
                rect.top = i2;
                rect.right = i5;
                rect.bottom = 0;
                return rect;
            case 6:
                rect.left = 0;
                rect.top = i2;
                rect.right = i;
                rect.bottom = 0;
                return rect;
            case 7:
                rect.left = 0;
                int i6 = i2 / 2;
                rect.top = i6;
                rect.right = i;
                rect.bottom = i6;
                return rect;
            default:
                rect.left = 0;
                rect.top = 0;
                rect.right = i;
                rect.bottom = i2;
                return rect;
        }
    }

    public final void a() {
        if (!this.g) {
            for (int size = this.e.size() - 1; size >= 0; size--) {
                is3 is3Var = Utilities.e;
                Runnable[] runnableArr = (Runnable[]) this.e.remove(size);
                is3Var.getClass();
                for (Runnable runnable : runnableArr) {
                    is3Var.a(runnable);
                }
            }
            for (int i = this.b.c - 1; i >= 0; i--) {
                Bitmap bitmap = (Bitmap) this.b.g(i);
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
            this.c.clear();
            this.d.clear();
            this.g = true;
        }
    }

    public final vf0 b(Canvas canvas, final ViewGroup viewGroup) {
        if (this.g) {
            super.draw(canvas);
            return null;
        }
        Rect bounds = getBounds();
        int width = (int) (bounds.width() * 0.5f);
        int height = (int) (bounds.height() * 0.5f);
        bu buVar = this.b;
        int i = buVar.c;
        int i2 = 0;
        while (true) {
            bu buVar2 = this.d;
            if (i2 < i) {
                ly5 ly5Var = (ly5) buVar.f(i2);
                if (ly5Var.a == width && ly5Var.b == height) {
                    Bitmap bitmap = (Bitmap) buVar.i(i2);
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, (Rect) null, bounds, this.f);
                    } else {
                        super.draw(canvas);
                    }
                    return (vf0) buVar2.get(viewGroup);
                }
                i2++;
            } else {
                vf0 vf0Var = (vf0) buVar2.remove(viewGroup);
                if (vf0Var != null) {
                    vf0Var.dispose();
                }
                ly5 ly5Var2 = new ly5(width, height);
                buVar.put(ly5Var2, null);
                this.c.put(ly5Var2, Boolean.TRUE);
                final sf0 g = g(new ly5[]{ly5Var2}, new tf0(this, viewGroup), 0L);
                vf0 vf0Var2 = (vf0) buVar2.put(viewGroup, new vf0() {
                    @Override
                    public final void dispose() {
                        wf0.this.d.remove(viewGroup);
                        g.dispose();
                    }
                });
                super.draw(canvas);
                return vf0Var2;
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        Boolean bool;
        if (this.g) {
            super.draw(canvas);
            return;
        }
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        bu buVar = this.b;
        int i = buVar.c;
        float f = Float.MAX_VALUE;
        Bitmap bitmap2 = null;
        for (int i2 = 0; i2 < i; i2++) {
            ly5 ly5Var = (ly5) buVar.f(i2);
            float f2 = f;
            float sqrt = (float) Math.sqrt(Math.pow(height - ly5Var.b, 2.0d) + Math.pow(width - ly5Var.a, 2.0d));
            if (sqrt < f2 && (bitmap = (Bitmap) buVar.i(i2)) != null && ((bool = (Boolean) this.c.get(ly5Var)) == null || !bool.booleanValue())) {
                bitmap2 = bitmap;
                f = sqrt;
            } else {
                f = f2;
            }
        }
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, (Rect) null, bounds, this.f);
        } else {
            super.draw(canvas);
        }
    }

    public final void e(Runnable[] runnableArr, Bitmap bitmap, ly5 ly5Var, int i, crg[] crgVarArr) {
        ArrayList arrayList = this.e;
        if (!arrayList.contains(runnableArr)) {
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        bu buVar = this.b;
        if (bitmap != null) {
            buVar.put(ly5Var, bitmap);
        } else {
            buVar.remove(ly5Var);
            this.c.remove(ly5Var);
        }
        runnableArr[i] = null;
        boolean z = true;
        if (runnableArr.length > 1) {
            for (Runnable runnable : runnableArr) {
                if (runnable != null) {
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            arrayList.remove(runnableArr);
        }
        crg crgVar = crgVarArr[0];
        if (crgVar != null) {
            crgVar.b(ly5Var.a, ly5Var.b);
            if (!z) {
                crgVarArr[0].a();
                crgVarArr[0] = null;
            }
        }
    }

    public final sf0 f(yu9 yu9Var, crg crgVar, long j) {
        ly5[] ly5VarArr = (ly5[]) yu9Var.b;
        if (!this.g) {
            ArrayList arrayList = new ArrayList(ly5VarArr.length);
            for (ly5 ly5Var : ly5VarArr) {
                bu buVar = this.b;
                if (!buVar.containsKey(ly5Var)) {
                    buVar.put(ly5Var, null);
                    arrayList.add(ly5Var);
                }
            }
            if (!arrayList.isEmpty()) {
                return g((ly5[]) arrayList.toArray(new ly5[0]), crgVar, j);
            }
        }
        return null;
    }

    public final void finalize() {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    public final sf0 g(ly5[] ly5VarArr, crg crgVar, long j) {
        wf0 wf0Var;
        if (ly5VarArr.length == 0) {
            return null;
        }
        crg[] crgVarArr = {crgVar};
        Runnable[] runnableArr = new Runnable[ly5VarArr.length];
        this.e.add(runnableArr);
        int i = 0;
        while (i < ly5VarArr.length) {
            ly5 ly5Var = ly5VarArr[i];
            if (ly5Var.a != 0 && ly5Var.b != 0) {
                is3 is3Var = Utilities.e;
                wf0Var = this;
                rf0 rf0Var = new rf0(wf0Var, ly5Var, runnableArr, i, crgVarArr);
                runnableArr[i] = rf0Var;
                is3Var.c(rf0Var, j);
            } else {
                wf0Var = this;
            }
            i++;
            this = wf0Var;
        }
        return new sf0(this, crgVarArr, runnableArr, ly5VarArr);
    }

    @Override
    public final void setAlpha(int i) {
        super.setAlpha(i);
        this.f.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f.setColorFilter(colorFilter);
    }
}

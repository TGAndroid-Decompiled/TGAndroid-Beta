package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
public final class yra {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final ot8 d;
    public final ur5 e;
    public xra f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final wra m = new wra(this, (byte) 0);

    public yra(int i, ot8 ot8Var, int i2, int i3) {
        double d = 1.0d / ((int) gl.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = ot8Var;
        ur5 ur5Var = new ur5((byte) 2, ot8Var.getContext(), this);
        this.e = ur5Var;
        ur5Var.setSurfaceTextureListener(new ws5(this, (byte) 3));
        ur5Var.setOpaque(false);
        ot8Var.addView(ur5Var);
    }

    public static yra d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            yra yraVar = (yra) hashMap.get(Integer.valueOf(i));
            if (yraVar == null) {
                int o = kha.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = gl.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = gl.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = gl.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    ot8 ot8Var = new ot8(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(ot8Var);
                    yra yraVar2 = new yra(i, ot8Var, min, min);
                    hashMap2.put(valueOf, yraVar2);
                    yraVar = yraVar2;
                } else {
                    return null;
                }
            }
            yraVar.a(view);
            return yraVar;
        }
        return null;
    }

    public static yra e(View view) {
        Activity X = gl.X(view.getContext());
        ViewGroup viewGroup = null;
        if (X != null) {
            View rootView = X.findViewById(16908290).getRootView();
            if (rootView instanceof ViewGroup) {
                viewGroup = (ViewGroup) rootView;
            }
        }
        return d(0, view, viewGroup);
    }

    public static void f(boolean z) {
        xra xraVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (yra yraVar : hashMap.values()) {
                if (!yraVar.c && (xraVar = yraVar.f) != null) {
                    xraVar.b = z;
                }
            }
        }
    }

    public final void a(View view) {
        if (!this.i) {
            ArrayList arrayList = this.j;
            if (!arrayList.contains(view)) {
                arrayList.add(view);
                int i = this.l;
                this.l = i + 1;
                this.k.put(view, Integer.valueOf(i));
            }
        }
    }

    public final void b(View view) {
        this.j.remove(view);
        this.k.remove(view);
        if (!this.i) {
            wra wraVar = this.m;
            gl.r(wraVar);
            gl.e3(wraVar, 30L);
        }
    }

    public final void c(Canvas canvas, View view, int i, int i2, float f, boolean z) {
        if (canvas != null && view != null) {
            canvas.save();
            Integer num = (Integer) this.k.get(view);
            if (num == null) {
                num = 0;
            }
            int i3 = this.g;
            int i4 = this.h;
            if (i > i3 || i2 > i4) {
                float max = Math.max(i / i3, i2 / i4);
                canvas.scale(max, max);
            }
            if (num.intValue() % 4 == 1) {
                canvas.rotate(180.0f, i3 / 2.0f, i4 / 2.0f);
            }
            if (num.intValue() % 4 == 2) {
                canvas.scale(-1.0f, 1.0f, i3 / 2.0f, i4 / 2.0f);
            }
            if (num.intValue() % 4 == 3) {
                canvas.scale(1.0f, -1.0f, i3 / 2.0f, i4 / 2.0f);
            }
            ur5 ur5Var = this.e;
            if (z) {
                Bitmap bitmap = ur5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                ur5Var.setAlpha(f);
                ur5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}

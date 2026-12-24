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
public final class x8b {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final p89 d;
    public final p36 e;
    public w8b f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final v8b m = new v8b(this, (byte) 0);

    public x8b(int i, p89 p89Var, int i2, int i3) {
        double d = 1.0d / ((int) cn.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = p89Var;
        p36 p36Var = new p36((byte) 2, p89Var.getContext(), this);
        this.e = p36Var;
        p36Var.setSurfaceTextureListener(new t46(this, (byte) 3));
        p36Var.setOpaque(false);
        p89Var.addView(p36Var);
    }

    public static x8b d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            x8b x8bVar = (x8b) hashMap.get(Integer.valueOf(i));
            if (x8bVar == null) {
                int o = yxa.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = cn.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = cn.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = cn.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    p89 p89Var = new p89(viewGroup.getContext(), (byte) 9);
                    viewGroup.addView(p89Var);
                    x8b x8bVar2 = new x8b(i, p89Var, min, min);
                    hashMap2.put(valueOf, x8bVar2);
                    x8bVar = x8bVar2;
                } else {
                    return null;
                }
            }
            x8bVar.a(view);
            return x8bVar;
        }
        return null;
    }

    public static x8b e(View view) {
        Activity X = cn.X(view.getContext());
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
        w8b w8bVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (x8b x8bVar : hashMap.values()) {
                if (!x8bVar.c && (w8bVar = x8bVar.f) != null) {
                    w8bVar.b = z;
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
            v8b v8bVar = this.m;
            cn.r(v8bVar);
            cn.h3(v8bVar, 30L);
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
            p36 p36Var = this.e;
            if (z) {
                Bitmap bitmap = p36Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                p36Var.setAlpha(f);
                p36Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}

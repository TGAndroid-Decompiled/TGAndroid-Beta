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
public final class y7b {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final s79 d;
    public final l36 e;
    public x7b f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final w7b m = new w7b(this, (byte) 0);

    public y7b(int i, s79 s79Var, int i2, int i3) {
        double d = 1.0d / ((int) cn.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = s79Var;
        l36 l36Var = new l36((byte) 2, s79Var.getContext(), this);
        this.e = l36Var;
        l36Var.setSurfaceTextureListener(new r46(this, (byte) 3));
        l36Var.setOpaque(false);
        s79Var.addView(l36Var);
    }

    public static y7b d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            y7b y7bVar = (y7b) hashMap.get(Integer.valueOf(i));
            if (y7bVar == null) {
                int o = xwa.o();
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
                    s79 s79Var = new s79(viewGroup.getContext(), (byte) 9);
                    viewGroup.addView(s79Var);
                    y7b y7bVar2 = new y7b(i, s79Var, min, min);
                    hashMap2.put(valueOf, y7bVar2);
                    y7bVar = y7bVar2;
                } else {
                    return null;
                }
            }
            y7bVar.a(view);
            return y7bVar;
        }
        return null;
    }

    public static y7b e(View view) {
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
        x7b x7bVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (y7b y7bVar : hashMap.values()) {
                if (!y7bVar.c && (x7bVar = y7bVar.f) != null) {
                    x7bVar.b = z;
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
            w7b w7bVar = this.m;
            cn.r(w7bVar);
            cn.h3(w7bVar, 30L);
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
            l36 l36Var = this.e;
            if (z) {
                Bitmap bitmap = l36Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                l36Var.setAlpha(f);
                l36Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}

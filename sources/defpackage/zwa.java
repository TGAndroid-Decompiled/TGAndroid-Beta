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
public final class zwa {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final gy8 d;
    public final dv5 e;
    public ywa f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final xwa m = new xwa(this, (byte) 0);

    public zwa(int i, gy8 gy8Var, int i2, int i3) {
        double d = 1.0d / ((int) ul.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = gy8Var;
        dv5 dv5Var = new dv5((byte) 2, gy8Var.getContext(), this);
        this.e = dv5Var;
        dv5Var.setSurfaceTextureListener(new fw5(this, (byte) 3));
        dv5Var.setOpaque(false);
        gy8Var.addView(dv5Var);
    }

    public static zwa d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view != null) {
            HashMap hashMap = n;
            if (hashMap == null) {
                hashMap = new HashMap();
                n = hashMap;
            }
            zwa zwaVar = (zwa) hashMap.get(Integer.valueOf(i));
            if (zwaVar == null) {
                int o = fma.o();
                if (o != 1) {
                    if (o != 2) {
                        Point point = ul.q;
                        min = Math.min(720, (int) (((point.x + point.y) / 2.0f) * 0.7f));
                    } else {
                        Point point2 = ul.q;
                        min = Math.min(1280, (int) (((point2.x + point2.y) / 2.0f) * 1.0f));
                    }
                } else {
                    Point point3 = ul.q;
                    min = Math.min(900, (int) (((point3.x + point3.y) / 2.0f) * 0.8f));
                }
                if (viewGroup != null) {
                    HashMap hashMap2 = n;
                    Integer valueOf = Integer.valueOf(i);
                    gy8 gy8Var = new gy8(viewGroup.getContext(), (byte) 10);
                    viewGroup.addView(gy8Var);
                    zwa zwaVar2 = new zwa(i, gy8Var, min, min);
                    hashMap2.put(valueOf, zwaVar2);
                    zwaVar = zwaVar2;
                } else {
                    return null;
                }
            }
            zwaVar.a(view);
            return zwaVar;
        }
        return null;
    }

    public static zwa e(View view) {
        Activity X = ul.X(view.getContext());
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
        ywa ywaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (zwa zwaVar : hashMap.values()) {
                if (!zwaVar.c && (ywaVar = zwaVar.f) != null) {
                    ywaVar.b = z;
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
            xwa xwaVar = this.m;
            ul.r(xwaVar);
            ul.f3(xwaVar, 30L);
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
            dv5 dv5Var = this.e;
            if (z) {
                Bitmap bitmap = dv5Var.getBitmap();
                if (bitmap != null) {
                    Paint paint = new Paint(7);
                    paint.setColor(-1);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                }
            } else {
                dv5Var.setAlpha(f);
                dv5Var.draw(canvas);
            }
            canvas.restore();
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public class wm extends Drawable {
    public static SparseArray r;
    public static HashMap s;
    public static boolean t;
    public static boolean u;
    public static boolean v;
    public static final kd w = new kd((byte) 2);
    public static HashMap x;
    public boolean a;
    public ArrayList b;
    public ArrayList c;
    public int d;
    public TLRPC.Document e;
    public long f;
    public int g;
    public int h;
    public String i;
    public boolean j;
    public nm k;
    public boolean m;
    public ColorFilter p;
    public ColorFilter q;
    public float l = 1.0f;
    public Boolean n = null;
    public Boolean o = null;

    public wm(int i, int i2, long j) {
        this.h = i2;
        this.g = i;
        x();
        this.f = j;
        g(i2).b(j, new mm(this, (byte) 0));
    }

    public static TLRPC.Document e(int i, long j) {
        HashMap hashMap = g(i).a;
        if (hashMap == null) {
            return null;
        }
        return (TLRPC.Document) hashMap.get(Long.valueOf(j));
    }

    public static int f() {
        if (rha.o() == 0) {
            return 0;
        }
        return 2;
    }

    public static sm g(int i) {
        HashMap hashMap = s;
        if (hashMap == null) {
            hashMap = new HashMap();
            s = hashMap;
        }
        sm smVar = (sm) hashMap.get(Integer.valueOf(i));
        if (smVar == null) {
            HashMap hashMap2 = s;
            Integer valueOf = Integer.valueOf(i);
            sm smVar2 = new sm(i);
            hashMap2.put(valueOf, smVar2);
            return smVar2;
        }
        return smVar;
    }

    public static wm l(int i, int i2, TLRPC.Document document) {
        if (r == null) {
            r = new SparseArray();
        }
        int hash = Objects.hash(Integer.valueOf(i), Integer.valueOf(i2));
        LongSparseArray longSparseArray = (LongSparseArray) r.get(hash);
        if (longSparseArray == null) {
            SparseArray sparseArray = r;
            LongSparseArray longSparseArray2 = new LongSparseArray();
            sparseArray.put(hash, longSparseArray2);
            longSparseArray = longSparseArray2;
        }
        wm wmVar = (wm) longSparseArray.get(document.id);
        if (wmVar == null) {
            long j = document.id;
            wm wmVar2 = new wm(i2, i, document);
            longSparseArray.put(j, wmVar2);
            return wmVar2;
        }
        return wmVar;
    }

    public static wm m(int i, long j, String str, int i2) {
        if (r == null) {
            r = new SparseArray();
        }
        int hash = Objects.hash(Integer.valueOf(i), Integer.valueOf(i2));
        LongSparseArray longSparseArray = (LongSparseArray) r.get(hash);
        if (longSparseArray == null) {
            SparseArray sparseArray = r;
            LongSparseArray longSparseArray2 = new LongSparseArray();
            sparseArray.put(hash, longSparseArray2);
            longSparseArray = longSparseArray2;
        }
        wm wmVar = (wm) longSparseArray.get(j);
        if (wmVar == null) {
            ?? drawable = new Drawable();
            drawable.l = 1.0f;
            drawable.n = null;
            drawable.o = null;
            drawable.h = i;
            drawable.g = i2;
            drawable.x();
            drawable.f = j;
            drawable.i = str;
            g(i).b(j, new mm(drawable, (byte) 1));
            longSparseArray.put(j, drawable);
            return drawable;
        }
        return wmVar;
    }

    public static void r(int i, boolean z) {
        LongSparseArray longSparseArray;
        nm nmVar;
        boolean z2 = !z;
        if (v != z2) {
            v = z2;
            if (r != null && (longSparseArray = (LongSparseArray) r.get(Objects.hash(Integer.valueOf(i), 25))) != null) {
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    wm wmVar = (wm) longSparseArray.valueAt(i2);
                    if (wmVar != null && (nmVar = wmVar.k) != null) {
                        if (z) {
                            nmVar.v0 = true;
                            nmVar.u0 = true;
                            nmVar.M(1);
                            ln m = nmVar.m();
                            if (m != null) {
                                boolean z3 = nmVar.w0;
                                if (!m.o0) {
                                    m.w0 = z3;
                                }
                                m.start();
                            } else {
                                q49 y = nmVar.y();
                                if (y != null) {
                                    y.start();
                                }
                            }
                        } else {
                            nmVar.u0 = false;
                            nmVar.v0 = false;
                            nmVar.M(0);
                            nmVar.x0();
                        }
                    }
                }
            }
        }
    }

    public static void t() {
        if (r != null) {
            w();
            for (int i = 0; i < r.size(); i++) {
                LongSparseArray longSparseArray = (LongSparseArray) r.valueAt(i);
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    long keyAt = longSparseArray.keyAt(i2);
                    wm wmVar = (wm) longSparseArray.get(keyAt);
                    if (wmVar != null && wmVar.a) {
                        wmVar.i(true);
                    } else {
                        longSparseArray.remove(keyAt);
                    }
                }
            }
        }
    }

    public static void w() {
        t = ga6.e(16388);
        u = ga6.e(8200);
    }

    public final void a(en enVar) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList(10);
            this.c = arrayList;
        }
        this.m = false;
        if (!arrayList.contains(enVar)) {
            this.c.add(enVar);
        }
        u();
    }

    public final void b(View view) {
        if (!(view instanceof i3a)) {
            this.m = false;
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                arrayList = new ArrayList(10);
                this.b = arrayList;
            }
            if (!arrayList.contains(view)) {
                this.b.add(view);
            }
            u();
            return;
        }
        throw new RuntimeException();
    }

    public final boolean c() {
        boolean z = true;
        if (this.g == 19) {
            return true;
        }
        Boolean bool = this.n;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.e == null) {
            return false;
        }
        if (!k() && !s67.B4(this.e)) {
            z = false;
        }
        this.n = Boolean.valueOf(z);
        return z;
    }

    public final void d() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        this.m = false;
        u();
    }

    @Override
    public final void draw(Canvas canvas) {
        nm nmVar = this.k;
        if (nmVar == null) {
            return;
        }
        nmVar.j0(getBounds());
        this.k.setAlpha(this.l);
        this.k.h(canvas, null);
    }

    @Override
    public final int getAlpha() {
        return (int) (this.l * 255.0f);
    }

    @Override
    public final ColorFilter getColorFilter() {
        return this.q;
    }

    @Override
    public int getIntrinsicHeight() {
        return hm.L(this.d);
    }

    @Override
    public int getIntrinsicWidth() {
        return hm.L(this.d);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final long h() {
        TLRPC.Document document = this.e;
        if (document != null) {
            return document.id;
        }
        return this.f;
    }

    public final void i(boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm.i(boolean):void");
    }

    public final void j() {
        if (this.b != null) {
            for (int i = 0; i < this.b.size(); i++) {
                View view = (View) this.b.get(i);
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        if (this.c != null) {
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                en enVar = (en) this.c.get(i2);
                if (enVar != null) {
                    enVar.invalidate();
                }
            }
        }
    }

    public final boolean k() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm.k():boolean");
    }

    public final void n(en enVar) {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.remove(enVar);
        }
        this.m = false;
        u();
    }

    public final void o(View view) {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        this.m = false;
        u();
    }

    public final void p(long j) {
        nm nmVar = this.k;
        if (nmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            nmVar.s = j;
        }
    }

    public final void q(String str) {
        nm nmVar;
        int i = this.g;
        if ((i != 20 && i != 21) || TextUtils.isEmpty(str) || (nmVar = this.k) != null) {
            return;
        }
        if (nmVar == null) {
            nmVar = new nm(this, (byte) 0);
            this.k = nmVar;
            nmVar.d = this.h;
            nmVar.A1 = true;
            if (i == 12) {
                nmVar.y = true;
            }
        }
        this.j = true;
        nmVar.g0(uw3.g(str));
        this.k.B0 = true;
    }

    public final void s(long j) {
        nm nmVar = this.k;
        if (nmVar != null) {
            if (this.g == 8) {
                j = 0;
            }
            if (nmVar.y() != null) {
                this.k.y().Q(j);
            }
            if (this.k.m() != null) {
                this.k.m().D(j);
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        float f = i / 255.0f;
        this.l = f;
        nm nmVar = this.k;
        if (nmVar != null) {
            nmVar.setAlpha(f);
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.q = colorFilter;
        if (this.k != null && this.e != null) {
            if (c()) {
                this.k.p1 = colorFilter;
                return;
            }
            return;
        }
        this.p = colorFilter;
    }

    public final String toString() {
        String V;
        StringBuilder sb = new StringBuilder("AnimatedEmojiDrawable{");
        TLRPC.Document document = this.e;
        if (document == null) {
            V = "null";
        } else {
            V = s67.V(document, null, null);
        }
        return b10.k(sb, V, "}");
    }

    public final void u() {
        ArrayList arrayList;
        boolean z;
        if (this.k != null) {
            ArrayList arrayList2 = this.b;
            if ((arrayList2 != null && arrayList2.size() > 0) || (((arrayList = this.c) != null && arrayList.size() > 0) || this.m)) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.a) {
                this.a = z;
                nm nmVar = this.k;
                if (z) {
                    nmVar.I();
                } else {
                    nmVar.K();
                }
                if (!this.a) {
                    kd kdVar = w;
                    hm.r(kdVar);
                    hm.d3(kdVar, 5000L);
                }
            }
        }
    }

    public final void v(nm nmVar) {
        int i = this.g;
        if (i != 7 && i != 9 && i != 10) {
            if (i != 11 && i != 18 && i != 14 && i != 6 && i != 5 && i != 22) {
                if (i == 17) {
                    nmVar.N(0);
                    return;
                }
                return;
            }
            nmVar.N(1);
            return;
        }
        nmVar.N(2);
    }

    public final void x() {
        int i = this.g;
        if (i != 0 && i != 26) {
            TextPaint[] textPaintArr = brb.y2;
            if (textPaintArr != null && (i == 1 || i == 4 || i == 19 || i == 20)) {
                this.d = (int) (((Math.abs(brb.y2[2].descent()) + Math.abs(textPaintArr[2].ascent())) * 1.15f) / hm.p);
                return;
            } else if (textPaintArr != null && i == 8) {
                this.d = (int) (((Math.abs(brb.y2[0].descent()) + Math.abs(textPaintArr[0].ascent())) * 1.15f) / hm.p);
                return;
            } else if (i != 14 && i != 15 && i != 17) {
                if (i != 11 && i != 22) {
                    if (i == 27) {
                        this.d = 50;
                        return;
                    } else if (i == 24) {
                        this.d = 140;
                        return;
                    } else if (i == 23) {
                        this.d = 14;
                        return;
                    } else if (i == 21) {
                        this.d = 90;
                        return;
                    } else {
                        this.d = 34;
                        return;
                    }
                }
                this.d = 56;
                return;
            } else {
                this.d = 100;
                return;
            }
        }
        this.d = (int) (((Math.abs(brb.o2.descent()) + Math.abs(brb.o2.ascent())) * 1.15f) / hm.p);
    }

    public wm(int i, int i2, TLRPC.Document document) {
        this.g = i;
        this.h = i2;
        this.e = document;
        x();
        w();
        i(false);
    }
}

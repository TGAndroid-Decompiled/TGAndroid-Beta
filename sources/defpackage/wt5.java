package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wt5 {
    public static final k63 B = new k63(0.0d, 0.5d, 0.0d, 1.0d);
    public u11 A;
    public final zf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public bm8 g;
    public bm8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final lia s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final bm8[] m = new bm8[3];
    public final float[] u = new float[2];
    public final tt5 y = new tt5(this, (byte) 1);

    public wt5(zf9 zf9Var) {
        this.a = zf9Var;
        Context context = zf9Var.getContext();
        xl3 xl3Var = new xl3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.iia.run():void");
            }
        };
        obj.f = context;
        obj.e = xl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        lia.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.iia.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(q11 q11Var, boolean z, tf9 tf9Var) {
        Object obj;
        yf9 yf9Var;
        if (this.l) {
            zf9 zf9Var = this.a;
            if (!zf9Var.getPainting().G && this.g != null) {
                if (q11Var == null) {
                    obj = zf9Var.getCurrentBrush();
                } else {
                    obj = q11Var;
                }
                if ((obj instanceof p11) || (obj instanceof r11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof q11) {
                    zf9Var.getPainting().E = false;
                }
                m28 painting = zf9Var.getPainting();
                painting.f.f(new j28(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (yf9Var = zf9Var.a) != null) {
                    yf9Var.E();
                }
                gsa gsaVar = zf9Var.getPainting().g;
                bm8 bm8Var = this.g;
                float a = xze.a((float) bm8Var.a, (float) bm8Var.b, 0.0f, 0.0f);
                bm8 bm8Var2 = this.g;
                float max = Math.max(a, xze.a((float) bm8Var2.a, (float) bm8Var2.b, gsaVar.a, 0.0f));
                bm8 bm8Var3 = this.g;
                float a2 = xze.a((float) bm8Var3.a, (float) bm8Var3.b, 0.0f, gsaVar.b);
                bm8 bm8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, xze.a((float) bm8Var4.a, (float) bm8Var4.b, gsaVar.a, gsaVar.b))) / 0.84f;
                ValueAnimator valueAnimator = this.r;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.r = null;
                }
                ValueAnimator valueAnimator2 = this.x;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                    this.x = null;
                }
                bm8 bm8Var5 = this.g;
                bm8 bm8Var6 = new bm8(bm8Var5.a, bm8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new uw1(this, bm8Var6, (u11) r4, max2));
                this.x.addListener(new vt5(this, bm8Var6, max2, r4, z, tf9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(k63.h);
                this.x.start();
                if (z) {
                    wx0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(j68 j68Var) {
        zf9 zf9Var = this.a;
        int currentColor = zf9Var.getCurrentColor();
        float currentWeight = zf9Var.getCurrentWeight();
        u11 currentBrush = zf9Var.getCurrentBrush();
        j68Var.c = currentColor;
        j68Var.d = currentWeight;
        j68Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        j68Var.a = this.i;
        m28 painting = zf9Var.getPainting();
        boolean z = this.f;
        ut5 ut5Var = new ut5(this, j68Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new k27(painting, j68Var, z, false, ut5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        bm8[] bm8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            bm8 bm8Var = bm8VarArr[0];
            bm8 bm8Var2 = bm8VarArr[1];
            bm8 bm8Var3 = bm8VarArr[2];
            if (bm8Var3 != null && bm8Var2 != null && bm8Var != null) {
                bm8 b = bm8Var2.b(bm8Var);
                bm8 b2 = bm8Var3.b(bm8Var2);
                float f2 = 1.0f;
                int min = (int) Math.min(48.0d, Math.max(Math.floor(b.a(b2) / 1.0f), 24.0d));
                float f3 = 1.0f / min;
                int i2 = 0;
                float f4 = 0.0f;
                while (i2 < min) {
                    float f5 = f2 - f4;
                    double d = f5;
                    float f6 = f3;
                    double pow = Math.pow(d, 2.0d);
                    int i3 = i2;
                    double d2 = f4 * f4;
                    double d3 = f5 * f5;
                    double d4 = f4;
                    double d5 = (b2.a * d2) + (bm8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (bm8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double T1 = ((((b2.c * d2) + ((bm8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * pl.T1(f, 1.0f, yze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    bm8 bm8Var4 = new bm8(d5, d6, T1);
                    if (this.c) {
                        bm8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(bm8Var4);
                    this.p += T1;
                    this.q += 1.0d;
                    f4 += f6;
                    f2 = 1.0f;
                    f3 = f6;
                    i2 = i3 + 1;
                }
                if (z) {
                    b2.d = true;
                }
                vector.add(b2);
                bm8[] bm8VarArr2 = new bm8[vector.size()];
                vector.toArray(bm8VarArr2);
                b(new j68(bm8VarArr2));
                System.arraycopy(bm8VarArr, 1, bm8VarArr, 0, 2);
                if (z) {
                    this.n = 0;
                    return;
                } else {
                    this.n = 2;
                    return;
                }
            }
            return;
        }
        bm8[] bm8VarArr3 = new bm8[i];
        System.arraycopy(bm8VarArr, 0, bm8VarArr3, 0, i);
        b(new j68(bm8VarArr3));
    }
}

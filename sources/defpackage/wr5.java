package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wr5 {
    public static final r53 B = new r53(0.0d, 0.5d, 0.0d, 1.0d);
    public v11 A;
    public final hd9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public hj8 g;
    public hj8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final qfa s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final hj8[] m = new hj8[3];
    public final float[] u = new float[2];
    public final tr5 y = new tr5(this, (byte) 1);

    public wr5(hd9 hd9Var) {
        this.a = hd9Var;
        Context context = hd9Var.getContext();
        gl3 gl3Var = new gl3(this, (byte) 19);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nfa.run():void");
            }
        };
        obj.f = context;
        obj.e = gl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        qfa.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nfa.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(r11 r11Var, boolean z, bd9 bd9Var) {
        Object obj;
        gd9 gd9Var;
        if (this.l) {
            hd9 hd9Var = this.a;
            if (!hd9Var.getPainting().G && this.g != null) {
                if (r11Var == null) {
                    obj = hd9Var.getCurrentBrush();
                } else {
                    obj = r11Var;
                }
                if ((obj instanceof q11) || (obj instanceof s11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof r11) {
                    hd9Var.getPainting().E = false;
                }
                wz7 painting = hd9Var.getPainting();
                painting.f.f(new tz7(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (gd9Var = hd9Var.a) != null) {
                    gd9Var.B();
                }
                kpa kpaVar = hd9Var.getPainting().g;
                hj8 hj8Var = this.g;
                float a = nwe.a((float) hj8Var.a, (float) hj8Var.b, 0.0f, 0.0f);
                hj8 hj8Var2 = this.g;
                float max = Math.max(a, nwe.a((float) hj8Var2.a, (float) hj8Var2.b, kpaVar.a, 0.0f));
                hj8 hj8Var3 = this.g;
                float a2 = nwe.a((float) hj8Var3.a, (float) hj8Var3.b, 0.0f, kpaVar.b);
                hj8 hj8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, nwe.a((float) hj8Var4.a, (float) hj8Var4.b, kpaVar.a, kpaVar.b))) / 0.84f;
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
                hj8 hj8Var5 = this.g;
                hj8 hj8Var6 = new hj8(hj8Var5.a, hj8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new uw1(this, hj8Var6, (v11) r4, max2));
                this.x.addListener(new vr5(this, hj8Var6, max2, r4, z, bd9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(r53.h);
                this.x.start();
                if (z) {
                    xx0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(r38 r38Var) {
        hd9 hd9Var = this.a;
        int currentColor = hd9Var.getCurrentColor();
        float currentWeight = hd9Var.getCurrentWeight();
        v11 currentBrush = hd9Var.getCurrentBrush();
        r38Var.c = currentColor;
        r38Var.d = currentWeight;
        r38Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        r38Var.a = this.i;
        wz7 painting = hd9Var.getPainting();
        boolean z = this.f;
        ur5 ur5Var = new ur5(this, r38Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new j07(painting, r38Var, z, false, ur5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        hj8[] hj8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            hj8 hj8Var = hj8VarArr[0];
            hj8 hj8Var2 = hj8VarArr[1];
            hj8 hj8Var3 = hj8VarArr[2];
            if (hj8Var3 != null && hj8Var2 != null && hj8Var != null) {
                hj8 b = hj8Var2.b(hj8Var);
                hj8 b2 = hj8Var3.b(hj8Var2);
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
                    double d5 = (b2.a * d2) + (hj8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (hj8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double R1 = ((((b2.c * d2) + ((hj8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * hm.R1(f, 1.0f, owe.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    hj8 hj8Var4 = new hj8(d5, d6, R1);
                    if (this.c) {
                        hj8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(hj8Var4);
                    this.p += R1;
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
                hj8[] hj8VarArr2 = new hj8[vector.size()];
                vector.toArray(hj8VarArr2);
                b(new r38(hj8VarArr2));
                System.arraycopy(hj8VarArr, 1, hj8VarArr, 0, 2);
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
        hj8[] hj8VarArr3 = new hj8[i];
        System.arraycopy(hj8VarArr, 0, hj8VarArr3, 0, i);
        b(new r38(hj8VarArr3));
    }
}

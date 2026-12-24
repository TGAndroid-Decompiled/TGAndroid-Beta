package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
public final class xw5 {
    public static final a73 B = new a73(0.0d, 0.5d, 0.0d, 1.0d);
    public b21 A;
    public final ml9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public ir8 g;
    public ir8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final goa s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final ir8[] m = new ir8[3];
    public final float[] u = new float[2];
    public final uw5 y = new uw5(this, (byte) 1);

    public xw5(ml9 ml9Var) {
        this.a = ml9Var;
        Context context = ml9Var.getContext();
        zh3 zh3Var = new zh3(this, (byte) 21);
        final ?? obj = new Object();
        obj.b = new ArrayList();
        obj.c = new ArrayList();
        obj.i = null;
        obj.j = new AtomicBoolean(false);
        obj.k = new AtomicBoolean(false);
        obj.l = new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.doa.run():void");
            }
        };
        obj.f = context;
        obj.e = zh3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        obj.g = sharedPreferences;
        obj.h = sharedPreferences.getBoolean("learning", false);
        obj.a = sharedPreferences.getInt("scoreall", 0);
        goa.m.postRunnable(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.doa.run():void");
            }
        });
        this.s = obj;
    }

    public final void a(x11 x11Var, boolean z, gl9 gl9Var) {
        Object obj;
        ll9 ll9Var;
        if (this.l) {
            ml9 ml9Var = this.a;
            if (!ml9Var.getPainting().G && this.g != null) {
                if (x11Var == null) {
                    obj = ml9Var.getCurrentBrush();
                } else {
                    obj = x11Var;
                }
                if ((obj instanceof w11) || (obj instanceof y11)) {
                    obj = new Object();
                }
                ?? r4 = obj;
                this.l = false;
                if (r4 instanceof x11) {
                    ml9Var.getPainting().E = false;
                }
                v78 painting = ml9Var.getPainting();
                painting.f.f(new s78(painting, (byte) 1));
                this.n = 0;
                this.o = 0;
                this.j = false;
                this.b = false;
                if (z && (ll9Var = ml9Var.a) != null) {
                    ll9Var.v0();
                }
                jya jyaVar = ml9Var.getPainting().g;
                ir8 ir8Var = this.g;
                float a = s7f.a((float) ir8Var.a, (float) ir8Var.b, 0.0f, 0.0f);
                ir8 ir8Var2 = this.g;
                float max = Math.max(a, s7f.a((float) ir8Var2.a, (float) ir8Var2.b, jyaVar.a, 0.0f));
                ir8 ir8Var3 = this.g;
                float a2 = s7f.a((float) ir8Var3.a, (float) ir8Var3.b, 0.0f, jyaVar.b);
                ir8 ir8Var4 = this.g;
                float max2 = Math.max(max, Math.max(a2, s7f.a((float) ir8Var4.a, (float) ir8Var4.b, jyaVar.a, jyaVar.b))) / 0.84f;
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
                ir8 ir8Var5 = this.g;
                ir8 ir8Var6 = new ir8(ir8Var5.a, ir8Var5.b, 1.0d);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new tw1(this, ir8Var6, (b21) r4, max2));
                this.x.addListener(new ww5(this, ir8Var6, max2, r4, z, gl9Var));
                this.x.setDuration(450L);
                this.x.setInterpolator(a73.h);
                this.x.start();
                if (z) {
                    cy0.IMPACT_HEAVY.a();
                }
            }
        }
    }

    public final void b(rb8 rb8Var) {
        ml9 ml9Var = this.a;
        int currentColor = ml9Var.getCurrentColor();
        float currentWeight = ml9Var.getCurrentWeight();
        b21 currentBrush = ml9Var.getCurrentBrush();
        rb8Var.c = currentColor;
        rb8Var.d = currentWeight;
        rb8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        rb8Var.a = this.i;
        v78 painting = ml9Var.getPainting();
        boolean z = this.f;
        vw5 vw5Var = new vw5(this, rb8Var, (byte) 0);
        if (painting.L == null) {
            painting.f.f(new w57(painting, rb8Var, z, false, vw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        ir8[] ir8VarArr = this.m;
        if (i > 2) {
            Vector vector = new Vector();
            ir8 ir8Var = ir8VarArr[0];
            ir8 ir8Var2 = ir8VarArr[1];
            ir8 ir8Var3 = ir8VarArr[2];
            if (ir8Var3 != null && ir8Var2 != null && ir8Var != null) {
                ir8 b = ir8Var2.b(ir8Var);
                ir8 b2 = ir8Var3.b(ir8Var2);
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
                    double d5 = (b2.a * d2) + (ir8Var2.a * 2.0d * d4 * d) + (b.a * d3);
                    double d6 = (b2.b * d2) + (ir8Var2.b * 2.0d * d4 * d) + (b.b * d3);
                    double V1 = ((((b2.c * d2) + ((ir8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.V1(f, 1.0f, t7f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
                    ir8 ir8Var4 = new ir8(d5, d6, V1);
                    if (this.c) {
                        ir8Var4.d = true;
                        this.c = false;
                    }
                    vector.add(ir8Var4);
                    this.p += V1;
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
                ir8[] ir8VarArr2 = new ir8[vector.size()];
                vector.toArray(ir8VarArr2);
                b(new rb8(ir8VarArr2));
                System.arraycopy(ir8VarArr, 1, ir8VarArr, 0, 2);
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
        ir8[] ir8VarArr3 = new ir8[i];
        System.arraycopy(ir8VarArr, 0, ir8VarArr3, 0, i);
        b(new rb8(ir8VarArr3));
    }
}

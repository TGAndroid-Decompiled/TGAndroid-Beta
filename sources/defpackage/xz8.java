package defpackage;

import java.util.concurrent.locks.ReentrantLock;
public final class xz8 {
    public static final xz8 x = new xz8();
    public volatile int b;
    public int c;
    public int d;
    public int e;
    public wz8 f;
    public long g;
    public int h;
    public int k;
    public int l;
    public double m;
    public double t;
    public boolean w;
    public final ReentrantLock a = new ReentrantLock();
    public double i = Double.NaN;
    public final float[] j = new float[1024];
    public final float[] n = new float[1024];
    public final float[] o = new float[1024];
    public final float[] p = new float[1024];
    public final float[] q = new float[512];
    public final float[] r = new float[512];
    public final float[] s = new float[512];
    public final vz8 u = new vz8();
    public final vz8 v = new vz8();

    public xz8() {
        for (int i = 0; i < 1024; i++) {
            this.p[i] = (float) (0.5d - (Math.cos((i * 6.283185307179586d) / 1024.0d) * 0.5d));
        }
        for (int i2 = 0; i2 < 512; i2++) {
            double d = (i2 * (-6.283185307179586d)) / 1024.0d;
            this.q[i2] = (float) Math.cos(d);
            this.r[i2] = (float) Math.sin(d);
        }
    }

    public final void a(float r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz8.a(float):void");
    }

    public final double b(double d) {
        int i = 0;
        double d2 = 0.0d;
        while (true) {
            vz8 vz8Var = this.u;
            if (i < vz8Var.f) {
                double d3 = vz8Var.d[i] - d;
                if (d3 > 0.0d && d3 < 3.0d) {
                    d2 += Math.sin(d3 * 13.0d) * Math.exp((-d3) / 0.32d) * vz8Var.e[i];
                }
                i++;
            } else {
                return d2 * this.t;
            }
        }
    }
}

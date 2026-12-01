package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
public final class wr4 {
    public float c;
    public float d;
    public float e;
    public float f;
    public RadialGradient g;
    public final int i;
    public int j;
    public int k;
    public int l;
    public float a = -1.0f;
    public float b = -1.0f;
    public final Matrix h = new Matrix();
    public final int m = zsb.Oh;
    public final int n = zsb.Ph;
    public final int o = zsb.Qh;
    public final int p = zsb.Rh;
    public final int q = zsb.Zh;
    public final int r = zsb.ai;
    public final int s = zsb.bi;

    public wr4(int i) {
        this.i = i;
        a();
    }

    public final void a() {
        int i = this.i;
        if (i == 0) {
            int w0 = zsb.w0(null, this.m, false);
            this.j = w0;
            int w02 = zsb.w0(null, this.n, false);
            this.k = w02;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w0, w02}, (float[]) null, Shader.TileMode.CLAMP);
        } else if (i == 1) {
            int w03 = zsb.w0(null, this.o, false);
            this.j = w03;
            int w04 = zsb.w0(null, this.p, false);
            this.k = w04;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w03, w04}, (float[]) null, Shader.TileMode.CLAMP);
        } else if (i == 3) {
            int w05 = zsb.w0(null, this.q, false);
            this.j = w05;
            int w06 = zsb.w0(null, this.s, false);
            this.l = w06;
            int w07 = zsb.w0(null, this.r, false);
            this.k = w07;
            this.g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{w05, w06, w07}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        }
    }

    public final void b(Paint paint) {
        int i = this.i;
        if (i != 0 && i != 1 && i != 3) {
            paint.setShader(null);
            paint.setColor(zsb.w0(null, zsb.Sh, false));
        } else if (!mb6.e(512)) {
            paint.setShader(null);
            int i2 = this.j;
            int i3 = this.k;
            if (i == 3) {
                paint.setColor(yn2.f(0.5f, yn2.f(0.5f, i2, i3), this.l));
            } else {
                paint.setColor(yn2.f(0.5f, i2, i3));
            }
        } else {
            paint.setShader(this.g);
        }
    }
}

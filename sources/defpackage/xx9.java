package defpackage;

import java.util.ArrayList;
public final class xx9 {
    public final int a;
    public final int b;
    public final int c;
    public final mh0[] d;
    public final long e;
    public final float f;
    public float g;
    public final float[] h = new float[1];

    public xx9(int r35, int r36, int r37, java.util.ArrayList r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx9.<init>(int, int, int, java.util.ArrayList):void");
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f;
        float f5 = 3.0f * f4;
        return h50.y(f, f, f, (f5 * f * f * f3) + emb.C(f5, f4, f, f2));
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static xx9 c(h1d h1dVar, int i, int i2, int i3) {
        ArrayList<k1d> arrayList;
        if (h1dVar != null && (arrayList = h1dVar.events) != null && !arrayList.isEmpty() && h1dVar.events.size() <= 1024) {
            return new xx9(i, i2, i3, h1dVar.events);
        }
        return null;
    }

    public static float d(float f, float f2, float f3, float f4) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f5 = f;
        for (int i = 0; i < 8; i++) {
            float a = a(f5, f2, f4) - f;
            float f6 = 1.0f - f5;
            float f7 = 3.0f * f5 * f5;
            float z = rh4.z(1.0f, f4, f7, rh4.z(f4, f2, f6 * 6.0f * f5, emb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(sx9 sx9Var, float[] fArr) {
        sx9Var.f = 0.5f;
        sx9Var.e = 0.5f;
        sx9Var.g = 1.0f;
        sx9Var.d(1.0f, fArr);
        sx9Var.i = 0.0f;
    }

    public static void i(sx9 sx9Var, float[] fArr, float[] fArr2, float f) {
        sx9Var.e = fArr[0];
        sx9Var.f = fArr[1];
        sx9Var.g = fArr[2] * 2.0f;
        sx9Var.d(f, fArr2);
        sx9Var.i = 1.0f - f;
    }

    public final void e(long j, tx9 tx9Var) {
        float[] fArr = tx9Var.a;
        float[] fArr2 = tx9Var.f;
        float[] fArr3 = tx9Var.g;
        float[] fArr4 = tx9Var.h;
        float[] fArr5 = tx9Var.i;
        float[] fArr6 = tx9Var.j;
        mh0[] mh0VarArr = this.d;
        mh0VarArr[0].e(j, fArr);
        mh0VarArr[1].e(j, fArr2);
        mh0VarArr[2].e(j, fArr3);
        mh0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        mh0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        mh0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        mh0VarArr[6].e(j, fArr5);
        sx9[] sx9VarArr = tx9Var.b;
        sx9 sx9Var = sx9VarArr[0];
        sx9 sx9Var2 = sx9VarArr[1];
        sx9Var.a = fArr2[0];
        sx9Var.b = fArr2[1];
        sx9Var.c = fArr2[2];
        sx9Var.d = fArr2[3];
        sx9Var2.a = fArr3[0];
        sx9Var2.b = fArr3[1];
        sx9Var2.c = fArr3[2];
        sx9Var2.d = fArr3[3];
        tx9Var.e = 0;
        if (f <= 0.0f) {
            f(sx9Var, fArr);
            sx9Var2.g = 0.0f;
            tx9Var.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = rh4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = rh4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = rh4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = rh4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(sx9Var, fArr);
            i(sx9Var2, fArr6, fArr, 0.0f);
            tx9Var.a(1.0f, 0);
            if (f3 > 0.001f) {
                tx9Var.a(f, 1);
            }
        } else if (f2 >= 0.999f) {
            f(sx9Var2, fArr);
            i(sx9Var, fArr6, fArr, 0.0f);
            tx9Var.a(1.0f, 1);
            if (f3 > 0.001f) {
                tx9Var.a(1.0f, 0);
            }
        } else {
            float[] fArr7 = tx9Var.k;
            float[] fArr8 = tx9Var.l;
            lwh.e(f2, z3, z4, f6, fArr7, fArr8);
            i(sx9Var2, fArr7, fArr, f2);
            i(sx9Var, fArr8, fArr, 1.0f - f2);
            float f7 = lwh.f(f2);
            if (f7 > 0.0f) {
                tx9Var.a(1.0f, 1);
            }
            tx9Var.a(1.0f, 0);
            if (f7 < 1.0f) {
                tx9Var.a(1.0f - f7, 1);
            }
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(i1d i1dVar, float[] fArr) {
        mlc mlcVar;
        int i;
        int i2;
        if (i1dVar != null && (mlcVar = i1dVar.rect) != null && mlcVar.w > 0 && mlcVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(mlcVar.x / f);
            fArr[1] = b(i1dVar.rect.y / f2);
            mlc mlcVar2 = i1dVar.rect;
            fArr[2] = b(((float) (mlcVar2.x + mlcVar2.w)) / f);
            mlc mlcVar3 = i1dVar.rect;
            float b = b(((float) (mlcVar3.y + mlcVar3.h)) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}

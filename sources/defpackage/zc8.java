package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class zc8 {
    public final byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zc8(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(zjd.h);
            this.c = bitmap;
            arrayList.add(c2c.d);
            arrayList.add(c2c.e);
            arrayList.add(c2c.f);
            arrayList.add(c2c.g);
            arrayList.add(c2c.h);
            arrayList.add(c2c.i);
            return;
        }
        nn6.k("Bitmap is not valid");
        throw null;
    }

    public final zjd a() {
        double d;
        Bitmap createScaledBitmap;
        yc8[] yc8VarArr;
        ArrayList arrayList;
        zjd zjdVar;
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList2 = (ArrayList) this.e;
        Bitmap bitmap = (Bitmap) this.c;
        int height = bitmap.getHeight() * bitmap.getWidth();
        if (height > 12544) {
            d = Math.sqrt(12544.0d / height);
        } else {
            d = -1.0d;
        }
        int i2 = 0;
        if (d <= 0.0d) {
            createScaledBitmap = bitmap;
        } else {
            createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * d), (int) Math.ceil(bitmap.getHeight() * d), false);
        }
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        byte b = this.b;
        if (arrayList2.isEmpty()) {
            yc8VarArr = null;
        } else {
            yc8VarArr = (yc8[]) arrayList2.toArray(new yc8[arrayList2.size()]);
        }
        pp2 pp2Var = new pp2(iArr, b, yc8VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.d;
        zjd zjdVar2 = new zjd((ArrayList) pp2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) zjdVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            c2c c2cVar = (c2c) arrayList3.get(i3);
            float[] fArr = c2cVar.c;
            float[] fArr2 = c2cVar.a;
            int length = fArr.length;
            float f4 = 0.0f;
            float f5 = 0.0f;
            for (int i4 = i2; i4 < length; i4++) {
                float f6 = fArr[i4];
                if (f6 > 0.0f) {
                    f5 += f6;
                }
            }
            if (f5 != 0.0f) {
                int length2 = fArr.length;
                for (int i5 = i2; i5 < length2; i5++) {
                    float f7 = fArr[i5];
                    if (f7 > 0.0f) {
                        fArr[i5] = f7 / f5;
                    }
                }
            }
            rt rtVar = (rt) zjdVar2.c;
            ArrayList arrayList4 = (ArrayList) zjdVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            ad8 ad8Var = null;
            while (i6 < size2) {
                ad8 ad8Var2 = (ad8) arrayList4.get(i6);
                float[] b2 = ad8Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = c2cVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(ad8Var2.d)) {
                        float[] b3 = ad8Var2.b();
                        arrayList = arrayList3;
                        ad8 ad8Var3 = (ad8) zjdVar2.e;
                        if (ad8Var3 != null) {
                            i = ad8Var3.e;
                        } else {
                            i = 1;
                        }
                        zjdVar = zjdVar2;
                        float[] fArr4 = c2cVar.c;
                        float f12 = fArr4[i6];
                        if (f12 > f10) {
                            f = (1.0f - Math.abs(b3[1] - fArr2[1])) * f12;
                        } else {
                            f = f10;
                        }
                        float f13 = fArr4[1];
                        if (f13 > f10) {
                            f2 = (1.0f - Math.abs(b3[2] - fArr3[1])) * f13;
                        } else {
                            f2 = f10;
                        }
                        float f14 = fArr4[2];
                        if (f14 > f10) {
                            f3 = (ad8Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (ad8Var == null || f15 > f8) {
                            ad8Var = ad8Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        zjdVar2 = zjdVar;
                    }
                }
                arrayList = arrayList3;
                zjdVar = zjdVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                zjdVar2 = zjdVar;
            }
            ArrayList arrayList5 = arrayList3;
            zjd zjdVar3 = zjdVar2;
            if (ad8Var != null) {
                sparseBooleanArray.append(ad8Var.d, true);
            }
            rtVar.put(c2cVar, ad8Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            zjdVar2 = zjdVar3;
        }
        zjd zjdVar4 = zjdVar2;
        sparseBooleanArray.clear();
        return zjdVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        n8e n8eVar = (n8e) this.e;
        if (z) {
            n8eVar.E(102, 28, s9e.p);
            z6e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            n8eVar.E(95, 28, s9e.p);
            z6e.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.d).run();
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                int[] iArr = (int[]) this.c;
                StringBuilder sb = new StringBuilder("sim{status=");
                sb.append((int) this.b);
                sb.append(", subs=[");
                for (int i = 0; i < iArr.length; i++) {
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(iArr[i]);
                    sb.append(':');
                    sb.append(((String[]) this.d)[i]);
                }
                sb.append("], carrier=");
                sb.append((String) this.e);
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public zc8(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    public zc8(n8e n8eVar, int i, lx2 lx2Var, Runnable runnable) {
        this.b = i;
        this.c = lx2Var;
        this.d = runnable;
        this.e = n8eVar;
    }
}

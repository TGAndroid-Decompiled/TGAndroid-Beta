package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class z18 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public z18(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(a4d.h);
            this.b = bitmap;
            arrayList.add(uob.d);
            arrayList.add(uob.e);
            arrayList.add(uob.f);
            arrayList.add(uob.g);
            arrayList.add(uob.h);
            arrayList.add(uob.i);
            return;
        }
        te6.j("Bitmap is not valid");
        throw null;
    }

    public final a4d a() {
        double d;
        Bitmap createScaledBitmap;
        y18[] y18VarArr;
        ArrayList arrayList;
        a4d a4dVar;
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList2 = (ArrayList) this.d;
        Bitmap bitmap = (Bitmap) this.b;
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
        byte b = this.a;
        if (arrayList2.isEmpty()) {
            y18VarArr = null;
        } else {
            y18VarArr = (y18[]) arrayList2.toArray(new y18[arrayList2.size()]);
        }
        dn2 dn2Var = new dn2(iArr, b, y18VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        a4d a4dVar2 = new a4d((ArrayList) dn2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) a4dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            uob uobVar = (uob) arrayList3.get(i3);
            float[] fArr = uobVar.c;
            float[] fArr2 = uobVar.a;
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
            os osVar = (os) a4dVar2.c;
            ArrayList arrayList4 = (ArrayList) a4dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            a28 a28Var = null;
            while (i6 < size2) {
                a28 a28Var2 = (a28) arrayList4.get(i6);
                float[] b2 = a28Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = uobVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(a28Var2.d)) {
                        float[] b3 = a28Var2.b();
                        arrayList = arrayList3;
                        a28 a28Var3 = (a28) a4dVar2.e;
                        if (a28Var3 != null) {
                            i = a28Var3.e;
                        } else {
                            i = 1;
                        }
                        a4dVar = a4dVar2;
                        float[] fArr4 = uobVar.c;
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
                            f3 = (a28Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (a28Var == null || f15 > f8) {
                            a28Var = a28Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        a4dVar2 = a4dVar;
                    }
                }
                arrayList = arrayList3;
                a4dVar = a4dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                a4dVar2 = a4dVar;
            }
            ArrayList arrayList5 = arrayList3;
            a4d a4dVar3 = a4dVar2;
            if (a28Var != null) {
                sparseBooleanArray.append(a28Var.d, true);
            }
            osVar.put(uobVar, a28Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            a4dVar2 = a4dVar3;
        }
        a4d a4dVar4 = a4dVar2;
        sparseBooleanArray.clear();
        return a4dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        ssd ssdVar = (ssd) this.d;
        if (z) {
            ssdVar.F(102, 28, xtd.p);
            drd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            ssdVar.F(95, 28, xtd.p);
            drd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    public z18(ssd ssdVar, int i, su2 su2Var, Runnable runnable) {
        this.a = i;
        this.b = su2Var;
        this.c = runnable;
        this.d = ssdVar;
    }
}

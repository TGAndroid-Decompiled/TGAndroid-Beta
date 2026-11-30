package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class y08 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public y08(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(a3d.h);
            this.b = bitmap;
            arrayList.add(rnb.d);
            arrayList.add(rnb.e);
            arrayList.add(rnb.f);
            arrayList.add(rnb.g);
            arrayList.add(rnb.h);
            arrayList.add(rnb.i);
            return;
        }
        wd6.i("Bitmap is not valid");
        throw null;
    }

    public final a3d a() {
        double d;
        Bitmap createScaledBitmap;
        x08[] x08VarArr;
        ArrayList arrayList;
        a3d a3dVar;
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
            x08VarArr = null;
        } else {
            x08VarArr = (x08[]) arrayList2.toArray(new x08[arrayList2.size()]);
        }
        km2 km2Var = new km2(iArr, b, x08VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) this.c;
        a3d a3dVar2 = new a3d((ArrayList) km2Var.d, arrayList3);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) a3dVar2.d;
        int size = arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            rnb rnbVar = (rnb) arrayList3.get(i3);
            float[] fArr = rnbVar.c;
            float[] fArr2 = rnbVar.a;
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
            ps psVar = (ps) a3dVar2.c;
            ArrayList arrayList4 = (ArrayList) a3dVar2.b;
            int size2 = arrayList4.size();
            int i6 = i2;
            float f8 = 0.0f;
            z08 z08Var = null;
            while (i6 < size2) {
                z08 z08Var2 = (z08) arrayList4.get(i6);
                float[] b2 = z08Var2.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = rnbVar.b;
                if (f9 >= fArr2[i6] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i6] && f11 <= fArr3[2] && !sparseBooleanArray.get(z08Var2.d)) {
                        float[] b3 = z08Var2.b();
                        arrayList = arrayList3;
                        z08 z08Var3 = (z08) a3dVar2.e;
                        if (z08Var3 != null) {
                            i = z08Var3.e;
                        } else {
                            i = 1;
                        }
                        a3dVar = a3dVar2;
                        float[] fArr4 = rnbVar.c;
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
                            f3 = (z08Var2.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (z08Var == null || f15 > f8) {
                            z08Var = z08Var2;
                            f8 = f15;
                        }
                        i6++;
                        f4 = f10;
                        arrayList3 = arrayList;
                        a3dVar2 = a3dVar;
                    }
                }
                arrayList = arrayList3;
                a3dVar = a3dVar2;
                i6++;
                f4 = f10;
                arrayList3 = arrayList;
                a3dVar2 = a3dVar;
            }
            ArrayList arrayList5 = arrayList3;
            a3d a3dVar3 = a3dVar2;
            if (z08Var != null) {
                sparseBooleanArray.append(z08Var.d, true);
            }
            psVar.put(rnbVar, z08Var);
            i3++;
            i2 = i6;
            arrayList3 = arrayList5;
            a3dVar2 = a3dVar3;
        }
        a3d a3dVar4 = a3dVar2;
        sparseBooleanArray.clear();
        return a3dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        rrd rrdVar = (rrd) this.d;
        if (z) {
            rrdVar.E(102, 28, wsd.p);
            dqd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            rrdVar.E(95, 28, wsd.p);
            dqd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    public y08(rrd rrdVar, int i, yt2 yt2Var, Runnable runnable) {
        this.a = i;
        this.b = yt2Var;
        this.c = runnable;
        this.d = rrdVar;
    }
}

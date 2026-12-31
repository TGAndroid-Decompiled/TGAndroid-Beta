package defpackage;

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
public final class x38 {
    public final byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x38(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (!bitmap.isRecycled()) {
            arrayList2.add(r7g.f);
            this.c = bitmap;
            arrayList.add(uqe.d);
            arrayList.add(uqe.e);
            arrayList.add(uqe.f);
            arrayList.add(uqe.g);
            arrayList.add(uqe.h);
            arrayList.add(uqe.i);
            return;
        }
        qf6.j("Bitmap is not valid");
        throw null;
    }

    public final r7g a() {
        double d;
        Bitmap createScaledBitmap;
        w38[] w38VarArr;
        ArrayList arrayList;
        r7g r7gVar;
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
            w38VarArr = null;
        } else {
            w38VarArr = (w38[]) arrayList2.toArray(new w38[arrayList2.size()]);
        }
        hm2 hm2Var = new hm2(iArr, b, w38VarArr);
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) hm2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        ?? obj = new Object();
        obj.a = arrayList3;
        obj.c = new SparseBooleanArray();
        obj.b = new zoa(0);
        int size = arrayList3.size();
        int i3 = Integer.MIN_VALUE;
        y38 y38Var = null;
        for (int i4 = 0; i4 < size; i4++) {
            y38 y38Var2 = (y38) arrayList3.get(i4);
            int i5 = y38Var2.e;
            if (i5 > i3) {
                y38Var = y38Var2;
                i3 = i5;
            }
        }
        obj.d = y38Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) obj.c;
        int size2 = arrayList4.size();
        int i6 = 0;
        r7g r7gVar2 = obj;
        while (i6 < size2) {
            uqe uqeVar = (uqe) arrayList4.get(i6);
            float[] fArr = uqeVar.c;
            float[] fArr2 = uqeVar.a;
            int length = fArr.length;
            float f4 = 0.0f;
            float f5 = 0.0f;
            for (int i7 = i2; i7 < length; i7++) {
                float f6 = fArr[i7];
                if (f6 > 0.0f) {
                    f5 += f6;
                }
            }
            if (f5 != 0.0f) {
                int length2 = fArr.length;
                for (int i8 = i2; i8 < length2; i8++) {
                    float f7 = fArr[i8];
                    if (f7 > 0.0f) {
                        fArr[i8] = f7 / f5;
                    }
                }
            }
            cu cuVar = (cu) r7gVar2.b;
            ArrayList arrayList5 = (ArrayList) r7gVar2.a;
            int size3 = arrayList5.size();
            int i9 = i2;
            float f8 = 0.0f;
            y38 y38Var3 = null;
            r7g r7gVar3 = r7gVar2;
            while (i9 < size3) {
                y38 y38Var4 = (y38) arrayList5.get(i9);
                float[] b2 = y38Var4.b();
                float f9 = b2[1];
                float f10 = f4;
                float[] fArr3 = uqeVar.b;
                if (f9 >= fArr2[i9] && f9 <= fArr2[2]) {
                    float f11 = b2[2];
                    if (f11 >= fArr3[i9] && f11 <= fArr3[2] && !sparseBooleanArray.get(y38Var4.d)) {
                        float[] b3 = y38Var4.b();
                        arrayList = arrayList4;
                        y38 y38Var5 = (y38) r7gVar3.d;
                        if (y38Var5 != null) {
                            i = y38Var5.e;
                        } else {
                            i = 1;
                        }
                        r7gVar = r7gVar3;
                        float[] fArr4 = uqeVar.c;
                        float f12 = fArr4[i9];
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
                            f3 = (y38Var4.e / i) * f14;
                        } else {
                            f3 = f10;
                        }
                        float f15 = f + f2 + f3;
                        if (y38Var3 == null || f15 > f8) {
                            y38Var3 = y38Var4;
                            f8 = f15;
                        }
                        i9++;
                        f4 = f10;
                        arrayList4 = arrayList;
                        r7gVar3 = r7gVar;
                    }
                }
                arrayList = arrayList4;
                r7gVar = r7gVar3;
                i9++;
                f4 = f10;
                arrayList4 = arrayList;
                r7gVar3 = r7gVar;
            }
            ArrayList arrayList6 = arrayList4;
            r7g r7gVar4 = r7gVar3;
            if (y38Var3 != null) {
                sparseBooleanArray.append(y38Var3.d, true);
            }
            cuVar.put(uqeVar, y38Var3);
            i6++;
            i2 = i9;
            arrayList4 = arrayList6;
            r7gVar2 = r7gVar4;
        }
        r7g r7gVar5 = r7gVar2;
        sparseBooleanArray.clear();
        return r7gVar5;
    }

    public final boolean b(int i) {
        for (int i2 : (int[]) this.c) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final void c(Throwable th) {
        boolean z = th instanceof TimeoutException;
        awg awgVar = (awg) this.e;
        if (z) {
            awgVar.E(102, 28, exg.p);
            mug.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            awgVar.E(95, 28, exg.p);
            mug.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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

    public x38(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    public x38(awg awgVar, int i, au2 au2Var, Runnable runnable) {
        this.b = i;
        this.c = au2Var;
        this.d = runnable;
        this.e = awgVar;
    }
}

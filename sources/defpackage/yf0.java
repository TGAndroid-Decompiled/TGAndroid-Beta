package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class yf0 extends c43 {
    public final umd b;

    public yf0(umd umdVar) {
        super((byte) 2);
        this.b = umdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(oo3 oo3Var) {
        xf0[] xf0VarArr;
        if (oo3Var != null) {
            cof b = cof.b(oo3Var);
            Bitmap bitmap = (Bitmap) oo3Var.d;
            umd umdVar = this.b;
            if (bitmap != null) {
                if (!umdVar.k()) {
                    xf0VarArr = new xf0[0];
                } else {
                    try {
                        zv7 zv7Var = new zv7(bitmap);
                        hgf hgfVar = (hgf) umdVar.m();
                        u2f.h(hgfVar);
                        Parcel a = hgfVar.a();
                        int i = nyd.a;
                        a.writeStrongBinder(zv7Var);
                        nyd.a(a, b);
                        Parcel S = hgfVar.S(a, 2);
                        xf0[] xf0VarArr2 = (xf0[]) S.createTypedArray(xf0.CREATOR);
                        S.recycle();
                        xf0VarArr = xf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        xf0VarArr = new xf0[0];
                    }
                }
                if (xf0VarArr == null) {
                    pf6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = oo3Var.v();
                u2f.h(v);
                if (!umdVar.k()) {
                    xf0VarArr = new xf0[0];
                } else {
                    try {
                        zv7 zv7Var2 = new zv7(v);
                        hgf hgfVar2 = (hgf) umdVar.m();
                        u2f.h(hgfVar2);
                        Parcel a2 = hgfVar2.a();
                        int i2 = nyd.a;
                        a2.writeStrongBinder(zv7Var2);
                        nyd.a(a2, b);
                        Parcel S2 = hgfVar2.S(a2, 1);
                        xf0[] xf0VarArr3 = (xf0[]) S2.createTypedArray(xf0.CREATOR);
                        S2.recycle();
                        xf0VarArr = xf0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        xf0VarArr = new xf0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(xf0VarArr.length);
            for (xf0 xf0Var : xf0VarArr) {
                sparseArray.append(xf0Var.b.hashCode(), xf0Var);
            }
            return sparseArray;
        }
        pf6.i("No frame supplied.");
        return null;
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class yf0 extends b43 {
    public final kod b;

    public yf0(kod kodVar) {
        super((byte) 2);
        this.b = kodVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(oo3 oo3Var) {
        xf0[] xf0VarArr;
        if (oo3Var != null) {
            rpf b = rpf.b(oo3Var);
            Bitmap bitmap = (Bitmap) oo3Var.d;
            kod kodVar = this.b;
            if (bitmap != null) {
                if (!kodVar.k()) {
                    xf0VarArr = new xf0[0];
                } else {
                    try {
                        ix7 ix7Var = new ix7(bitmap);
                        whf whfVar = (whf) kodVar.m();
                        n4f.h(whfVar);
                        Parcel a = whfVar.a();
                        int i = d0e.a;
                        a.writeStrongBinder(ix7Var);
                        d0e.a(a, b);
                        Parcel S = whfVar.S(a, 2);
                        xf0[] xf0VarArr2 = (xf0[]) S.createTypedArray(xf0.CREATOR);
                        S.recycle();
                        xf0VarArr = xf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        xf0VarArr = new xf0[0];
                    }
                }
                if (xf0VarArr == null) {
                    zf6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = oo3Var.v();
                n4f.h(v);
                if (!kodVar.k()) {
                    xf0VarArr = new xf0[0];
                } else {
                    try {
                        ix7 ix7Var2 = new ix7(v);
                        whf whfVar2 = (whf) kodVar.m();
                        n4f.h(whfVar2);
                        Parcel a2 = whfVar2.a();
                        int i2 = d0e.a;
                        a2.writeStrongBinder(ix7Var2);
                        d0e.a(a2, b);
                        Parcel S2 = whfVar2.S(a2, 1);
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
        zf6.i("No frame supplied.");
        return null;
    }
}

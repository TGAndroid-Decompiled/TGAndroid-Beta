package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class zg0 extends a43 {
    public final mhg b;

    public zg0(mhg mhgVar) {
        super((byte) 2);
        this.b = mhgVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(cl2 cl2Var) {
        yg0[] yg0VarArr;
        if (cl2Var != null) {
            pii b = pii.b(cl2Var);
            Bitmap bitmap = (Bitmap) cl2Var.d;
            mhg mhgVar = this.b;
            if (bitmap != null) {
                if (!mhgVar.k()) {
                    yg0VarArr = new yg0[0];
                } else {
                    try {
                        u08 u08Var = new u08(bitmap);
                        uai uaiVar = (uai) mhgVar.m();
                        ryh.h(uaiVar);
                        Parcel a = uaiVar.a();
                        int i = ctg.a;
                        a.writeStrongBinder(u08Var);
                        ctg.a(a, b);
                        Parcel S = uaiVar.S(a, 2);
                        yg0[] yg0VarArr2 = (yg0[]) S.createTypedArray(yg0.CREATOR);
                        S.recycle();
                        yg0VarArr = yg0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        yg0VarArr = new yg0[0];
                    }
                }
                if (yg0VarArr == null) {
                    ej6.j("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = cl2Var.v();
                ryh.h(v);
                if (!mhgVar.k()) {
                    yg0VarArr = new yg0[0];
                } else {
                    try {
                        u08 u08Var2 = new u08(v);
                        uai uaiVar2 = (uai) mhgVar.m();
                        ryh.h(uaiVar2);
                        Parcel a2 = uaiVar2.a();
                        int i2 = ctg.a;
                        a2.writeStrongBinder(u08Var2);
                        ctg.a(a2, b);
                        Parcel S2 = uaiVar2.S(a2, 1);
                        yg0[] yg0VarArr3 = (yg0[]) S2.createTypedArray(yg0.CREATOR);
                        S2.recycle();
                        yg0VarArr = yg0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        yg0VarArr = new yg0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(yg0VarArr.length);
            for (yg0 yg0Var : yg0VarArr) {
                sparseArray.append(yg0Var.b.hashCode(), yg0Var);
            }
            return sparseArray;
        }
        ej6.j("No frame supplied.");
        return null;
    }
}

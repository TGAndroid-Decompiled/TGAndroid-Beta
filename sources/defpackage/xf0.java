package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class xf0 extends b43 {
    public final umd b;

    public xf0(umd umdVar) {
        super((byte) 2);
        this.b = umdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(no3 no3Var) {
        wf0[] wf0VarArr;
        if (no3Var != null) {
            cof b = cof.b(no3Var);
            Bitmap bitmap = (Bitmap) no3Var.d;
            umd umdVar = this.b;
            if (bitmap != null) {
                if (!umdVar.k()) {
                    wf0VarArr = new wf0[0];
                } else {
                    try {
                        yv7 yv7Var = new yv7(bitmap);
                        hgf hgfVar = (hgf) umdVar.m();
                        u2f.h(hgfVar);
                        Parcel a = hgfVar.a();
                        int i = nyd.a;
                        a.writeStrongBinder(yv7Var);
                        nyd.a(a, b);
                        Parcel S = hgfVar.S(a, 2);
                        wf0[] wf0VarArr2 = (wf0[]) S.createTypedArray(wf0.CREATOR);
                        S.recycle();
                        wf0VarArr = wf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        wf0VarArr = new wf0[0];
                    }
                }
                if (wf0VarArr == null) {
                    nf6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = no3Var.v();
                u2f.h(v);
                if (!umdVar.k()) {
                    wf0VarArr = new wf0[0];
                } else {
                    try {
                        yv7 yv7Var2 = new yv7(v);
                        hgf hgfVar2 = (hgf) umdVar.m();
                        u2f.h(hgfVar2);
                        Parcel a2 = hgfVar2.a();
                        int i2 = nyd.a;
                        a2.writeStrongBinder(yv7Var2);
                        nyd.a(a2, b);
                        Parcel S2 = hgfVar2.S(a2, 1);
                        wf0[] wf0VarArr3 = (wf0[]) S2.createTypedArray(wf0.CREATOR);
                        S2.recycle();
                        wf0VarArr = wf0VarArr3;
                    } catch (RemoteException e2) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                        wf0VarArr = new wf0[0];
                    }
                }
            }
            SparseArray sparseArray = new SparseArray(wf0VarArr.length);
            for (wf0 wf0Var : wf0VarArr) {
                sparseArray.append(wf0Var.b.hashCode(), wf0Var);
            }
            return sparseArray;
        }
        nf6.i("No frame supplied.");
        return null;
    }
}

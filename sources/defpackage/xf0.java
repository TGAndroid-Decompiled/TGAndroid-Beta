package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class xf0 extends b43 {
    public final vmd b;

    public xf0(vmd vmdVar) {
        super((byte) 2);
        this.b = vmdVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(no3 no3Var) {
        wf0[] wf0VarArr;
        if (no3Var != null) {
            dof b = dof.b(no3Var);
            Bitmap bitmap = (Bitmap) no3Var.d;
            vmd vmdVar = this.b;
            if (bitmap != null) {
                if (!vmdVar.k()) {
                    wf0VarArr = new wf0[0];
                } else {
                    try {
                        zv7 zv7Var = new zv7(bitmap);
                        igf igfVar = (igf) vmdVar.m();
                        v2f.h(igfVar);
                        Parcel a = igfVar.a();
                        int i = oyd.a;
                        a.writeStrongBinder(zv7Var);
                        oyd.a(a, b);
                        Parcel S = igfVar.S(a, 2);
                        wf0[] wf0VarArr2 = (wf0[]) S.createTypedArray(wf0.CREATOR);
                        S.recycle();
                        wf0VarArr = wf0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        wf0VarArr = new wf0[0];
                    }
                }
                if (wf0VarArr == null) {
                    of6.i("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = no3Var.v();
                v2f.h(v);
                if (!vmdVar.k()) {
                    wf0VarArr = new wf0[0];
                } else {
                    try {
                        zv7 zv7Var2 = new zv7(v);
                        igf igfVar2 = (igf) vmdVar.m();
                        v2f.h(igfVar2);
                        Parcel a2 = igfVar2.a();
                        int i2 = oyd.a;
                        a2.writeStrongBinder(zv7Var2);
                        oyd.a(a2, b);
                        Parcel S2 = igfVar2.S(a2, 1);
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
        of6.i("No frame supplied.");
        return null;
    }
}

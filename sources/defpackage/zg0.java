package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
public final class zg0 extends z33 {
    public final sdg b;

    public zg0(sdg sdgVar) {
        super((byte) 2);
        this.b = sdgVar;
    }

    @Override
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(bl2 bl2Var) {
        yg0[] yg0VarArr;
        if (bl2Var != null) {
            vei b = vei.b(bl2Var);
            Bitmap bitmap = (Bitmap) bl2Var.d;
            sdg sdgVar = this.b;
            if (bitmap != null) {
                if (!sdgVar.k()) {
                    yg0VarArr = new yg0[0];
                } else {
                    try {
                        oz7 oz7Var = new oz7(bitmap);
                        b7i b7iVar = (b7i) sdgVar.m();
                        dvh.h(b7iVar);
                        Parcel a = b7iVar.a();
                        int i = ipg.a;
                        a.writeStrongBinder(oz7Var);
                        ipg.a(a, b);
                        Parcel S = b7iVar.S(a, 2);
                        yg0[] yg0VarArr2 = (yg0[]) S.createTypedArray(yg0.CREATOR);
                        S.recycle();
                        yg0VarArr = yg0VarArr2;
                    } catch (RemoteException e) {
                        Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                        yg0VarArr = new yg0[0];
                    }
                }
                if (yg0VarArr == null) {
                    ji6.l("Internal barcode detector error; check logcat output.");
                    return null;
                }
            } else {
                ByteBuffer v = bl2Var.v();
                dvh.h(v);
                if (!sdgVar.k()) {
                    yg0VarArr = new yg0[0];
                } else {
                    try {
                        oz7 oz7Var2 = new oz7(v);
                        b7i b7iVar2 = (b7i) sdgVar.m();
                        dvh.h(b7iVar2);
                        Parcel a2 = b7iVar2.a();
                        int i2 = ipg.a;
                        a2.writeStrongBinder(oz7Var2);
                        ipg.a(a2, b);
                        Parcel S2 = b7iVar2.S(a2, 1);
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
        ji6.l("No frame supplied.");
        return null;
    }
}

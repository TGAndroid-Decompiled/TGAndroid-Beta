package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class whh extends ji0 {
    public final kzg q;

    public whh(kzg kzgVar, b8g b8gVar) {
        super(uk2.j, b8gVar);
        this.q = kzgVar;
    }

    @Override
    public final void n(q75 q75Var) {
        kzg kzgVar = this.q;
        ush ushVar = (ush) q75Var;
        pnh pnhVar = new pnh(this);
        try {
            oih oihVar = kzgVar.r;
            int c = oihVar.c();
            byte[] bArr = new byte[c];
            jah.b(oihVar, bArr, c);
            kzgVar.b = bArr;
            ebi ebiVar = (ebi) ushVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = kmg.a;
            obtain.writeStrongBinder(pnhVar);
            obtain.writeInt(1);
            kzgVar.writeToParcel(obtain, 0);
            try {
                ebiVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}

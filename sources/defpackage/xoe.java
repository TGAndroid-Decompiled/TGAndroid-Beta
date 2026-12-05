package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class xoe extends ih0 {
    public final k6e q;

    public xoe(k6e k6eVar, ued uedVar) {
        super(qk2.j, uedVar);
        this.q = k6eVar;
    }

    @Override
    public final void n(w35 w35Var) {
        k6e k6eVar = this.q;
        xze xzeVar = (xze) w35Var;
        rue rueVar = new rue(this);
        try {
            qpe qpeVar = k6eVar.r;
            int c = qpeVar.c();
            byte[] bArr = new byte[c];
            jhe.b(qpeVar, bArr, c);
            k6eVar.b = bArr;
            gif gifVar = (gif) xzeVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = jtd.a;
            obtain.writeStrongBinder(rueVar);
            obtain.writeInt(1);
            k6eVar.writeToParcel(obtain, 0);
            try {
                gifVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}

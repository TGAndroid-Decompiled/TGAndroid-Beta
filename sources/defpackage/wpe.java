package defpackage;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class wpe extends sh0 {
    public final i7e q;

    public wpe(i7e i7eVar, tfd tfdVar) {
        super(zk2.j, tfdVar);
        this.q = i7eVar;
    }

    @Override
    public final void n(h55 h55Var) {
        i7e i7eVar = this.q;
        v0f v0fVar = (v0f) h55Var;
        pve pveVar = new pve(this);
        try {
            oqe oqeVar = i7eVar.r;
            int c = oqeVar.c();
            byte[] bArr = new byte[c];
            hie.b(oqeVar, bArr, c);
            i7eVar.b = bArr;
            fjf fjfVar = (fjf) v0fVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = gud.a;
            obtain.writeStrongBinder(pveVar);
            obtain.writeInt(1);
            i7eVar.writeToParcel(obtain, 0);
            try {
                fjfVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}

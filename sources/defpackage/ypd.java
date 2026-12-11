package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class ypd implements hqd, msf, mh9 {
    public static final ele a(Object obj, Object obj2) {
        ele eleVar = (ele) obj;
        ele eleVar2 = (ele) obj2;
        if (!eleVar2.isEmpty()) {
            if (!eleVar.a) {
                if (eleVar.isEmpty()) {
                    eleVar = new ele();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(eleVar);
                    linkedHashMap.a = true;
                    eleVar = linkedHashMap;
                }
            }
            eleVar.c();
            if (!eleVar2.isEmpty()) {
                eleVar.putAll(eleVar2);
            }
        }
        return eleVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zpe zpeVar = (zpe) ((nuf) obj).k();
        kce kceVar = new kce((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = zud.a;
        obtain.writeStrongBinder(kceVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            zpeVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}

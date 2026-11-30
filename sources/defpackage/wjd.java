package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class wjd implements fkd, mmf, ac9 {
    public static final efe a(Object obj, Object obj2) {
        efe efeVar = (efe) obj;
        efe efeVar2 = (efe) obj2;
        if (!efeVar2.isEmpty()) {
            if (!efeVar.a) {
                if (efeVar.isEmpty()) {
                    efeVar = new efe();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(efeVar);
                    linkedHashMap.a = true;
                    efeVar = linkedHashMap;
                }
            }
            efeVar.c();
            if (!efeVar2.isEmpty()) {
                efeVar.putAll(efeVar2);
            }
        }
        return efeVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        zje zjeVar = (zje) ((nof) obj).k();
        i6e i6eVar = new i6e((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = xod.a;
        obtain.writeStrongBinder(i6eVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            zjeVar.a.transact(1, obtain, obtain2, 0);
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

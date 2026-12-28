package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.LinkedHashMap;
public final class w9f implements i38, ff8, veg, zgi, xh9 {
    public static final t9h a(Object obj, Object obj2) {
        t9h t9hVar = (t9h) obj;
        t9h t9hVar2 = (t9h) obj2;
        if (!t9hVar2.isEmpty()) {
            if (!t9hVar.a) {
                if (t9hVar.isEmpty()) {
                    t9hVar = new t9h();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(t9hVar);
                    linkedHashMap.a = true;
                    t9hVar = linkedHashMap;
                }
            }
            t9hVar.c();
            if (!t9hVar2.isEmpty()) {
                t9hVar.putAll(t9hVar2);
            }
        }
        return t9hVar;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        neh nehVar = (neh) ((aji) obj).k();
        z0h z0hVar = new z0h((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = pjg.a;
        obtain.writeStrongBinder(z0hVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            nehVar.a.transact(1, obtain, obtain2, 0);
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

    @Override
    public final Object f(km9 km9Var) {
        return null;
    }
}

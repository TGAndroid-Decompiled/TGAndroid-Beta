package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class ypd {
    public static final ql6 a = new ql6("CastDynamiteModule", null);

    public static rqd a(Context context, ve1 ve1Var, vvd vvdVar, HashMap hashMap) {
        rqd iidVar;
        tqd b = b(context);
        o08 o08Var = new o08(context.getApplicationContext());
        Parcel R = b.R();
        ozd.d(R, o08Var);
        ozd.c(R, ve1Var);
        ozd.d(R, vvdVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nqd.b;
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof rqd) {
                iidVar = (rqd) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return iidVar;
    }

    public static tqd b(Context context) {
        try {
            IBinder b = xv3.c(context, xv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof tqd) {
                return (tqd) queryLocalInterface;
            }
            return new iid(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (uv3 e) {
            throw new Exception(e);
        }
    }
}

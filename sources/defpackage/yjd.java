package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class yjd {
    public static final zi6 a = new zi6("CastDynamiteModule", null);

    public static rkd a(Context context, re1 re1Var, upd updVar, HashMap hashMap) {
        rkd hcdVar;
        tkd b = b(context);
        px7 px7Var = new px7(context.getApplicationContext());
        Parcel R = b.R();
        ntd.d(R, px7Var);
        ntd.c(R, re1Var);
        ntd.d(R, updVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = nkd.b;
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof rkd) {
                hcdVar = (rkd) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return hcdVar;
    }

    public static tkd b(Context context) {
        try {
            IBinder b = dv3.c(context, dv3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof tkd) {
                return (tkd) queryLocalInterface;
            }
            return new hcd(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (av3 e) {
            throw new Exception(e);
        }
    }
}

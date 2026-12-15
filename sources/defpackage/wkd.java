package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Set;
public final class wkd implements et2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public wkd(we1 we1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                cn7 cn7Var = (cn7) mo2Var.a(cn7.class);
                return new kn7((byte) 0);
            default:
                Set<zi9> H = mo2Var.H(zi9.class);
                ?? obj = new Object();
                obj.a = new HashMap();
                for (zi9 zi9Var : H) {
                    zi9Var.getClass();
                    ((HashMap) obj.a).put(i83.class, zi9Var.a);
                }
                return obj;
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        lff.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public wkd(byte b) {
        this.a = b;
    }
}

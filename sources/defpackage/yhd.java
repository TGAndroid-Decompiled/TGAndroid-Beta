package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class yhd implements ks2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public yhd(je1 je1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object X(rn2 rn2Var) {
        switch (this.a) {
            case 0:
                al7 al7Var = (al7) rn2Var.a(al7.class);
                return new il7((byte) 0);
            default:
                return new ng9(rn2Var.G(mg9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        lcf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public yhd(byte b) {
        this.a = b;
    }
}

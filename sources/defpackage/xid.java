package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
public final class xid implements ts2, OnSuccessListener, OnFailureListener {
    public final byte a;

    public xid(te1 te1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 0:
                mm7 mm7Var = (mm7) ao2Var.a(mm7.class);
                return new um7((byte) 0);
            default:
                return new bi9(ao2Var.H(ai9.class));
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override
    public final void onSuccess(Object obj) {
        ldf.a("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
    }

    public xid(byte b) {
        this.a = b;
    }
}

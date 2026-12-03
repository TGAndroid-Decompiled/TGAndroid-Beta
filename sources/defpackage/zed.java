package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class zed extends s35 {
    public static final no m = new no("Auth.Api.Identity.SignIn.API", new nv5((byte) 8), new Object());
    public final String l;

    public zed(Context context, tfd tfdVar) {
        super(context, m, tfdVar, r35.c);
        this.l = bfd.a();
    }

    public static pqa f(Intent intent) {
        ay9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            ay9 ay9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = y4f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<pqa> creator2 = pqa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        ay9Var = y4f.a(byteArrayExtra2, creator2);
                    }
                    pqa pqaVar = (pqa) ay9Var;
                    if (pqaVar != null) {
                        return pqaVar;
                    }
                    throw new oo(status);
                }
                throw new oo(status2);
            }
            throw new oo(Status.r);
        }
        throw new oo(status);
    }
}

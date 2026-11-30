package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class xcd extends y15 {
    public static final zn m = new zn("Auth.Api.Identity.SignIn.API", new ut5((byte) 8), new Object());
    public final String l;

    public xcd(Context context, rdd rddVar) {
        super(context, m, rddVar, x15.c);
        this.l = zcd.a();
    }

    public static roa f(Intent intent) {
        hw9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            hw9 hw9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = v2f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<roa> creator2 = roa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        hw9Var = v2f.a(byteArrayExtra2, creator2);
                    }
                    roa roaVar = (roa) hw9Var;
                    if (roaVar != null) {
                        return roaVar;
                    }
                    throw new ao(status);
                }
                throw new ao(status2);
            }
            throw new ao(Status.r);
        }
        throw new ao(status);
    }
}

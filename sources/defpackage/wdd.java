package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class wdd extends w25 {
    public static final yn m = new yn("Auth.Api.Identity.SignIn.API", new ru5((byte) 8), new Object());
    public final String l;

    public wdd(Context context, qed qedVar) {
        super(context, m, qedVar, v25.c);
        this.l = ydd.a();
    }

    public static vpa f(Intent intent) {
        gx9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            gx9 gx9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = x3f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<vpa> creator2 = vpa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        gx9Var = x3f.a(byteArrayExtra2, creator2);
                    }
                    vpa vpaVar = (vpa) gx9Var;
                    if (vpaVar != null) {
                        return vpaVar;
                    }
                    throw new zn(status);
                }
                throw new zn(status2);
            }
            throw new zn(Status.r);
        }
        throw new zn(status);
    }
}

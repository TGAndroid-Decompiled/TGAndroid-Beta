package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class zdd extends x25 {
    public static final yn m = new yn("Auth.Api.Identity.SignIn.API", new su5((byte) 8), new Object());
    public final String l;

    public zdd(Context context, ted tedVar) {
        super(context, m, tedVar, w25.c);
        this.l = bed.a();
    }

    public static ypa f(Intent intent) {
        jx9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            jx9 jx9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = a4f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<ypa> creator2 = ypa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        jx9Var = a4f.a(byteArrayExtra2, creator2);
                    }
                    ypa ypaVar = (ypa) jx9Var;
                    if (ypaVar != null) {
                        return ypaVar;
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

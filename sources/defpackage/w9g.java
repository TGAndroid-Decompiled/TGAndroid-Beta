package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class w9g extends u75 {
    public static final mp m = new mp("Auth.Api.Identity.SignIn.API", new sy5((byte) 8), new Object());
    public final String l;

    public w9g(Context context, qag qagVar) {
        super(context, m, qagVar, t75.c);
        this.l = y9g.a();
    }

    public static hua f(Intent intent) {
        m2a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            m2a m2aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = p0i.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<hua> creator2 = hua.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        m2aVar = p0i.a(byteArrayExtra2, creator2);
                    }
                    hua huaVar = (hua) m2aVar;
                    if (huaVar != null) {
                        return huaVar;
                    }
                    throw new np(status);
                }
                throw new np(status2);
            }
            throw new np(Status.r);
        }
        throw new np(status);
    }
}

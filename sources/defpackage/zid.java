package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class zid extends a65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new yx5((byte) 8), new Object());
    public final String l;

    public zid(Context context, tjd tjdVar) {
        super(context, m, tjdVar, z55.c);
        this.l = bjd.a();
    }

    public static gua f(Intent intent) {
        k1a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            k1a k1aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = d9f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<gua> creator2 = gua.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        k1aVar = d9f.a(byteArrayExtra2, creator2);
                    }
                    gua guaVar = (gua) k1aVar;
                    if (guaVar != null) {
                        return guaVar;
                    }
                    throw new bp(status);
                }
                throw new bp(status2);
            }
            throw new bp(Status.r);
        }
        throw new bp(status);
    }
}

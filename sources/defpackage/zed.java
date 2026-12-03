package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class zed extends q35 {
    public static final mo m = new mo("Auth.Api.Identity.SignIn.API", new lv5((byte) 8), new Object());
    public final String l;

    public zed(Context context, tfd tfdVar) {
        super(context, m, tfdVar, p35.c);
        this.l = bfd.a();
    }

    public static oqa f(Intent intent) {
        zx9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            zx9 zx9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = y4f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<oqa> creator2 = oqa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        zx9Var = y4f.a(byteArrayExtra2, creator2);
                    }
                    oqa oqaVar = (oqa) zx9Var;
                    if (oqaVar != null) {
                        return oqaVar;
                    }
                    throw new no(status);
                }
                throw new no(status2);
            }
            throw new no(Status.r);
        }
        throw new no(status);
    }
}

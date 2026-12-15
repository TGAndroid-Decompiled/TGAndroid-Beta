package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class xm4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public xm4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = enb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        j7f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static xm4 a(Context context) {
        eza ezaVar = new eza(context);
        String d = ezaVar.d("google_app_id");
        if (TextUtils.isEmpty(d)) {
            return null;
        }
        return new xm4(d, ezaVar.d("google_api_key"), ezaVar.d("firebase_database_url"), ezaVar.d("ga_trackingId"), ezaVar.d("gcm_defaultSenderId"), ezaVar.d("google_storage_bucket"), ezaVar.d("recaptcha_site_key"), ezaVar.d("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xm4)) {
            return false;
        }
        xm4 xm4Var = (xm4) obj;
        if (!Objects.equals(this.b, xm4Var.b) || !Objects.equals(this.a, xm4Var.a) || !Objects.equals(this.c, xm4Var.c) || !Objects.equals(this.d, xm4Var.d) || !Objects.equals(this.e, xm4Var.e) || !Objects.equals(this.f, xm4Var.f) || !Objects.equals(this.g, xm4Var.g) || !Objects.equals(this.h, xm4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        xt4 xt4Var = new xt4(this);
        xt4Var.e(this.b, "applicationId");
        xt4Var.e(this.a, "apiKey");
        xt4Var.e(this.c, "databaseUrl");
        xt4Var.e(this.e, "gcmSenderId");
        xt4Var.e(this.f, "storageBucket");
        xt4Var.e(this.g, "recaptchaSiteKey");
        xt4Var.e(this.h, "projectId");
        return xt4Var.toString();
    }
}

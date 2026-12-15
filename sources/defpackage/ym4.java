package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class ym4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public ym4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = jnb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        n7f.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static ym4 a(Context context) {
        hza hzaVar = new hza(context);
        String e = hzaVar.e("google_app_id");
        if (TextUtils.isEmpty(e)) {
            return null;
        }
        return new ym4(e, hzaVar.e("google_api_key"), hzaVar.e("firebase_database_url"), hzaVar.e("ga_trackingId"), hzaVar.e("gcm_defaultSenderId"), hzaVar.e("google_storage_bucket"), hzaVar.e("recaptcha_site_key"), hzaVar.e("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ym4)) {
            return false;
        }
        ym4 ym4Var = (ym4) obj;
        if (!Objects.equals(this.b, ym4Var.b) || !Objects.equals(this.a, ym4Var.a) || !Objects.equals(this.c, ym4Var.c) || !Objects.equals(this.d, ym4Var.d) || !Objects.equals(this.e, ym4Var.e) || !Objects.equals(this.f, ym4Var.f) || !Objects.equals(this.g, ym4Var.g) || !Objects.equals(this.h, ym4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        yt4 yt4Var = new yt4(this);
        yt4Var.e(this.b, "applicationId");
        yt4Var.e(this.a, "apiKey");
        yt4Var.e(this.c, "databaseUrl");
        yt4Var.e(this.e, "gcmSenderId");
        yt4Var.e(this.f, "storageBucket");
        yt4Var.e(this.g, "recaptchaSiteKey");
        yt4Var.e(this.h, "projectId");
        return yt4Var.toString();
    }
}

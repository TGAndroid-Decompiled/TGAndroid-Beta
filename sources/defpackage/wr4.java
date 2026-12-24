package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
public final class wr4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public wr4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        int i = cxb.a;
        if (str != null && !str.trim().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        zkf.j("ApplicationId must be set.", !z);
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static wr4 a(Context context) {
        e6b e6bVar = new e6b(context);
        String c = e6bVar.c("google_app_id");
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new wr4(c, e6bVar.c("google_api_key"), e6bVar.c("firebase_database_url"), e6bVar.c("ga_trackingId"), e6bVar.c("gcm_defaultSenderId"), e6bVar.c("google_storage_bucket"), e6bVar.c("recaptcha_site_key"), e6bVar.c("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wr4)) {
            return false;
        }
        wr4 wr4Var = (wr4) obj;
        if (!Objects.equals(this.b, wr4Var.b) || !Objects.equals(this.a, wr4Var.a) || !Objects.equals(this.c, wr4Var.c) || !Objects.equals(this.d, wr4Var.d) || !Objects.equals(this.e, wr4Var.e) || !Objects.equals(this.f, wr4Var.f) || !Objects.equals(this.g, wr4Var.g) || !Objects.equals(this.h, wr4Var.h)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        ct4 ct4Var = new ct4(this);
        ct4Var.b(this.b, "applicationId");
        ct4Var.b(this.a, "apiKey");
        ct4Var.b(this.c, "databaseUrl");
        ct4Var.b(this.e, "gcmSenderId");
        ct4Var.b(this.f, "storageBucket");
        ct4Var.b(this.g, "recaptchaSiteKey");
        ct4Var.b(this.h, "projectId");
        return ct4Var.toString();
    }
}

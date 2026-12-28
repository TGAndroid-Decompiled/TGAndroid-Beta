package defpackage;

import android.content.Context;
import java.util.UUID;
public final class zqa {
    public static final bs2 b;
    public final Context a;

    static {
        as2 b2 = bs2.b(zqa.class);
        b2.a(bi3.b(ym7.class));
        b2.a(bi3.b(Context.class));
        b2.f = new byf((byte) 5);
        b = b2.b();
    }

    public zqa(Context context) {
        this.a = context;
    }

    public final synchronized String a() {
        String string = this.a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}

package defpackage;

import android.content.Context;
import java.util.UUID;
public final class yla {
    public static final mq2 b;
    public final Context a;

    static {
        lq2 b2 = mq2.b(yla.class);
        b2.a(kg3.b(xj7.class));
        b2.a(kg3.b(Context.class));
        b2.f = new rhf((byte) 6);
        b = b2.b();
    }

    public yla(Context context) {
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

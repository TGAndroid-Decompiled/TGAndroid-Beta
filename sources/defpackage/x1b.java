package defpackage;

import android.content.Context;
import java.util.UUID;
public final class x1b {
    public static final qu2 b;
    public final Context a;

    static {
        pu2 b2 = qu2.b(x1b.class);
        b2.a(xk3.b(bu7.class));
        b2.a(xk3.b(Context.class));
        b2.f = new q7f((byte) 5);
        b = b2.b();
    }

    public x1b(Context context) {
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

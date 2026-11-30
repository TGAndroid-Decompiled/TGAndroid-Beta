package defpackage;

import android.content.Context;
import java.util.UUID;
public final class xla {
    public static final oq2 b;
    public final Context a;

    static {
        nq2 b2 = oq2.b(xla.class);
        b2.a(ze3.b(rh7.class));
        b2.a(ze3.b(Context.class));
        b2.f = new vdd((byte) 4);
        b = b2.b();
    }

    public xla(Context context) {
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

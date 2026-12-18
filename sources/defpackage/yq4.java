package defpackage;

import android.content.Context;
import java.io.File;
public final class yq4 implements vz4 {
    public final byte a;
    public final Context b;

    public yq4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = s3f.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                zq4.b(a);
                return a;
            default:
                File a2 = s3f.a(context, "firebaseSessions/sessionDataStore.data");
                zq4.b(a2);
                return a2;
        }
    }
}

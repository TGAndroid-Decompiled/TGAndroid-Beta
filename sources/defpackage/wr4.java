package defpackage;

import android.content.Context;
import java.io.File;
public final class wr4 implements u05 {
    public final byte a;
    public final Context b;

    public wr4(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                File a = mpg.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                xr4.b(a);
                return a;
            default:
                File a2 = mpg.a(context, "firebaseSessions/sessionDataStore.data");
                xr4.b(a2);
                return a2;
        }
    }
}

package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
public final class w09 extends vb6 implements u05 {
    public final byte b;
    public final Context c;
    public final Object d;

    public w09(byte b, Context context, Object obj) {
        super(0);
        this.b = b;
        this.c = context;
        this.d = obj;
    }

    @Override
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.d;
        Context context = this.c;
        switch (b) {
            case 0:
                return mpg.a(context, ((String) ((gf6) obj).a).concat(".preferences_pb"));
            default:
                SharedPreferences sharedPreferences = context.getSharedPreferences((String) obj, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}

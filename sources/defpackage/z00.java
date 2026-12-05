package defpackage;

import android.content.Context;
public final class z00 implements vmb {
    public final byte a;
    public final Context b;

    public z00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return h10.e(context);
            case 1:
                return new ie3(context, new cd3());
            case 2:
                return new ne3(context);
            case 3:
                return new ie3(context, new cd3());
            case 4:
                return new lf3(context, new lif((byte) 13));
            default:
                return kc3.d(context);
        }
    }
}

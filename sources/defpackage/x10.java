package defpackage;

import android.content.Context;
public final class x10 implements qnb {
    public final byte a;
    public final Context b;

    public x10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return k20.e(context);
            case 1:
                return new af3(context, new td3());
            case 2:
                return new hf3(context);
            case 3:
                return new af3(context, new td3());
            case 4:
                return new gg3(context);
            default:
                return tc3.d(context);
        }
    }
}

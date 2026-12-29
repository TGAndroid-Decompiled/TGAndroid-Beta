package defpackage;

import android.content.Context;
public final class x10 implements ypb {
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
                return new bf3(context, new ud3());
            case 2:
                return new if3(context);
            case 3:
                return new bf3(context, new ud3());
            case 4:
                return new hg3(context);
            default:
                return uc3.d(context);
        }
    }
}

package defpackage;

import android.content.Context;
public final class z00 implements ilb {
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
                return new je3(context, new dd3());
            case 2:
                return new oe3(context);
            case 3:
                return new je3(context, new dd3());
            case 4:
                return new mf3(context, new wgf((byte) 13));
            default:
                return lc3.d(context);
        }
    }
}

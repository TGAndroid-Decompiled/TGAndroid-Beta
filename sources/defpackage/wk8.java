package defpackage;

import android.util.FloatProperty;
public final class wk8 extends FloatProperty {
    public wk8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((ln8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((ln8) obj).b(f);
    }
}

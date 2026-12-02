package defpackage;

import android.util.FloatProperty;
public final class wf8 extends FloatProperty {
    public wf8() {
        super("progress");
    }

    @Override
    public final Object get(Object obj) {
        return Float.valueOf(((ni8) obj).a);
    }

    public final void setValue(Object obj, float f) {
        ((ni8) obj).b(f);
    }
}

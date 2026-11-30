package defpackage;

import android.text.Editable;
public final class wx3 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile wx3 b;
    public static Class c;

    @Override
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        if (cls != null) {
            return new esa(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}

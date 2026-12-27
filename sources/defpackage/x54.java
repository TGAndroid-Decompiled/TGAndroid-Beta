package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class x54 extends c44 {
    public final WeakReference a;

    public x54(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        y54.a((EditText) this.a.get(), 1);
    }
}

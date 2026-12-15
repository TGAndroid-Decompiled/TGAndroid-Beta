package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class y14 extends c04 {
    public final WeakReference a;

    public y14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        z14.a((EditText) this.a.get(), 1);
    }
}

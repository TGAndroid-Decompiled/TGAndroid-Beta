package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
public final class w44 extends z24 {
    public final WeakReference a;

    public w44(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override
    public final void a() {
        x44.a((EditText) this.a.get(), 1);
    }
}

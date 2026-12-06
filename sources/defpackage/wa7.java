package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class wa7 implements Runnable {
    public final byte a;
    public final kb7 b;
    public final EditText c;

    public wa7(kb7 kb7Var, EditText editText, byte b) {
        this.a = b;
        this.b = kb7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        kb7 kb7Var = this.b;
        switch (b) {
            case 0:
                if (!kb7Var.t0) {
                    try {
                        Window window = kb7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        kb7Var.t0 = true;
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                ul.f3(new wa7(kb7Var, editText, (byte) 1), 100L);
                return;
            default:
                ul.G3(editText);
                if (kb7Var.W != null) {
                    kb7Var.b(kb7Var.r0);
                    kb7Var.X.setScaleX(kb7Var.W.getScaleX());
                    kb7Var.X.setScaleY(kb7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}

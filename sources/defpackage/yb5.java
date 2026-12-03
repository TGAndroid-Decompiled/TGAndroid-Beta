package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yb5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final pd b;
    public final EditTextBoldCursor c;
    public final Object d;

    public yb5(Object obj, pd pdVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = pdVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        pd pdVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((ec5) obj).b.f1(null, pdVar, editTextBoldCursor, true);
                return;
            default:
                ((zb5) obj).n1.b.f1(null, pdVar, editTextBoldCursor, true);
                return;
        }
    }
}

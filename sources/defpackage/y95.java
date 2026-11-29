package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y95 implements DialogInterface.OnShowListener {
    public final byte a;
    public final ie b;
    public final EditTextBoldCursor c;
    public final Object d;

    public y95(Object obj, ie ieVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = ieVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        ie ieVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((ea5) obj).b.l1(null, ieVar, editTextBoldCursor, true);
                return;
            default:
                ((z95) obj).r1.b.l1(null, ieVar, editTextBoldCursor, true);
                return;
        }
    }
}

package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class y7b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final dz0[] c;

    public y7b(dz0[] dz0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = dz0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dz0[] dz0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                dz0VarArr[0].s0(true);
                editTextBoldCursor.requestFocus();
                nm.h3(new k(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                return;
            default:
                nm.x1(editTextBoldCursor);
                dz0VarArr[0].dismiss();
                return;
        }
    }

    public y7b(EditTextBoldCursor editTextBoldCursor, dz0[] dz0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = dz0VarArr;
    }
}

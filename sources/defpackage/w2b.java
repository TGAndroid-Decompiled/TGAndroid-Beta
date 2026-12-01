package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class w2b implements Runnable {
    public final byte a;
    public final EditTextBoldCursor b;
    public final yx0[] c;

    public w2b(yx0[] yx0VarArr, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 0;
        this.c = yx0VarArr;
        this.b = editTextBoldCursor;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yx0[] yx0VarArr = this.c;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                yx0VarArr[0].r0(true);
                editTextBoldCursor.requestFocus();
                gl.d3(new l(editTextBoldCursor, (byte) 6));
                return;
            case 1:
                gl.u1(editTextBoldCursor);
                yx0VarArr[0].dismiss();
                return;
            default:
                gl.u1(editTextBoldCursor);
                yx0VarArr[0].dismiss();
                return;
        }
    }

    public w2b(EditTextBoldCursor editTextBoldCursor, yx0[] yx0VarArr, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
        this.c = yx0VarArr;
    }
}

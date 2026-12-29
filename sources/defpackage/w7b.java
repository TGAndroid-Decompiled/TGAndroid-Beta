package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class w7b implements View.OnClickListener {
    public final byte a = 0;
    public final boolean[] b;
    public final nbf c;
    public final w61 d;
    public final EditTextBoldCursor e;
    public final dz0[] f;

    public w7b(boolean[] zArr, nbf nbfVar, w61 w61Var, EditTextBoldCursor editTextBoldCursor, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = nbfVar;
        this.d = w61Var;
        this.e = editTextBoldCursor;
        this.f = dz0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        dz0[] dz0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        w61 w61Var = this.d;
        nbf nbfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    w61Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    nbfVar.a(Long.valueOf(j), new y7b(editTextBoldCursor, dz0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    w61Var.setLoading(true);
                    nbfVar.a(0L, new uka(zArr, editTextBoldCursor, dz0VarArr, (byte) 23));
                    return;
                }
                return;
        }
    }

    public w7b(boolean[] zArr, nbf nbfVar, EditTextBoldCursor editTextBoldCursor, w61 w61Var, dz0[] dz0VarArr) {
        this.b = zArr;
        this.c = nbfVar;
        this.e = editTextBoldCursor;
        this.d = w61Var;
        this.f = dz0VarArr;
    }
}

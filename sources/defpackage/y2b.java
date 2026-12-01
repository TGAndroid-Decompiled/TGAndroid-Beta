package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y2b implements View.OnClickListener {
    public final byte a = 1;
    public final boolean[] b;
    public final ohc c;
    public final o51 d;
    public final EditTextBoldCursor e;
    public final yx0[] f;

    public y2b(boolean[] zArr, ohc ohcVar, o51 o51Var, EditTextBoldCursor editTextBoldCursor, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = ohcVar;
        this.d = o51Var;
        this.e = editTextBoldCursor;
        this.f = yx0VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = 0;
        yx0[] yx0VarArr = this.f;
        EditTextBoldCursor editTextBoldCursor = this.e;
        o51 o51Var = this.d;
        ohc ohcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    String obj = editTextBoldCursor.getText().toString();
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    if (!TextUtils.isEmpty(obj)) {
                        j = Long.parseLong(obj);
                    }
                    ohcVar.a(Long.valueOf(j), new a3b(editTextBoldCursor, yx0VarArr, (byte) 2));
                    return;
                }
                return;
            default:
                if (!zArr[0]) {
                    zArr[0] = true;
                    o51Var.setLoading(true);
                    ohcVar.a(0L, new qxa(zArr, editTextBoldCursor, yx0VarArr, (byte) 7));
                    return;
                }
                return;
        }
    }

    public y2b(boolean[] zArr, ohc ohcVar, EditTextBoldCursor editTextBoldCursor, o51 o51Var, yx0[] yx0VarArr) {
        this.b = zArr;
        this.c = ohcVar;
        this.e = editTextBoldCursor;
        this.d = o51Var;
        this.f = yx0VarArr;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wf implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final ee[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public wf(EditTextBoldCursor editTextBoldCursor, int i, Object obj, ee[] eeVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = eeVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        ee[] eeVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                dk dkVar = (dk) editTextBoldCursor;
                qr7 qr7Var = (qr7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = dkVar.getText().toString();
                if (obj2.length() > i2) {
                    cm.C3(dkVar);
                } else {
                    qr7Var.a(obj2);
                    ee eeVar = eeVarArr[0];
                    if (eeVar != null) {
                        eeVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                k61 k61Var = (k61) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = k61Var.getText().toString();
                if (obj3.length() > 32) {
                    cm.C3(k61Var);
                } else {
                    r61 d = r61.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    ee eeVar2 = eeVarArr[0];
                    if (eeVar2 != null) {
                        eeVar2.dismiss();
                    }
                    if (eeVarArr[0] == n61.e) {
                        n61.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

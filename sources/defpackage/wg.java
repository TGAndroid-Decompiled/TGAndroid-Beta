package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wg implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final ef[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public wg(EditTextBoldCursor editTextBoldCursor, int i, Object obj, ef[] efVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = efVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        ef[] efVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                dl dlVar = (dl) editTextBoldCursor;
                os7 os7Var = (os7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = dlVar.getText().toString();
                if (obj2.length() > i2) {
                    cn.D3(dlVar);
                } else {
                    os7Var.a(obj2);
                    ef efVar = efVarArr[0];
                    if (efVar != null) {
                        efVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                i71 i71Var = (i71) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = i71Var.getText().toString();
                if (obj3.length() > 32) {
                    cn.D3(i71Var);
                } else {
                    p71 d = p71.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    ef efVar2 = efVarArr[0];
                    if (efVar2 != null) {
                        efVar2.dismiss();
                    }
                    if (efVarArr[0] == l71.e) {
                        l71.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class y3a implements TextView.OnEditorActionListener {
    public final x3a a;
    public final int b;
    public final TLRPC.Reaction c;
    public final ce[] d;
    public final View e;

    public y3a(x3a x3aVar, int i, TLRPC.Reaction reaction, ce[] ceVarArr, View view) {
        this.a = x3aVar;
        this.b = i;
        this.c = reaction;
        this.d = ceVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        x3a x3aVar = this.a;
        String obj = x3aVar.getText().toString();
        if (obj.length() > 12) {
            am.C3(x3aVar);
            return true;
        }
        li7.s1(this.b).x4(sc9.d(this.c), obj);
        ce[] ceVarArr = this.d;
        ce ceVar = ceVarArr[0];
        if (ceVar != null) {
            ceVar.dismiss();
        }
        if (ceVarArr[0] == d4a.I) {
            d4a.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

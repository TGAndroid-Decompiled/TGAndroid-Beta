package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ye4 implements TextView.OnEditorActionListener {
    public final xe4 a;
    public final int b;
    public final ug7 c;
    public final boolean d;
    public final ee[] e;
    public final View f;
    public final bf4 g;

    public ye4(bf4 bf4Var, xe4 xe4Var, int i, ug7 ug7Var, boolean z, ee[] eeVarArr, View view) {
        this.g = bf4Var;
        this.a = xe4Var;
        this.b = i;
        this.c = ug7Var;
        this.d = z;
        this.e = eeVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        xe4 xe4Var = this.a;
        if (xe4Var.getText().toString().length() > this.b) {
            cm.C3(xe4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {xe4Var.getText()};
        bf4 bf4Var = this.g;
        tL_textWithEntities.entities = l47.d0(bf4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        bf4Var.a(this.c, tL_textWithEntities, this.d);
        ee[] eeVarArr = this.e;
        ee eeVar = eeVarArr[0];
        if (eeVar != null) {
            eeVar.dismiss();
        }
        if (eeVarArr[0] == bf4.i) {
            bf4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

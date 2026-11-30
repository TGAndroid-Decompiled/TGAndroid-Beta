package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class y84 implements TextView.OnEditorActionListener {
    public final x84 a;
    public final int b;
    public final a77 c;
    public final boolean d;
    public final id[] e;
    public final View f;
    public final b94 g;

    public y84(b94 b94Var, x84 x84Var, int i, a77 a77Var, boolean z, id[] idVarArr, View view) {
        this.g = b94Var;
        this.a = x84Var;
        this.b = i;
        this.c = a77Var;
        this.d = z;
        this.e = idVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        x84 x84Var = this.a;
        if (x84Var.getText().toString().length() > this.b) {
            hl.A3(x84Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {x84Var.getText()};
        b94 b94Var = this.g;
        tL_textWithEntities.entities = qu6.d0(b94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        b94Var.a(this.c, tL_textWithEntities, this.d);
        id[] idVarArr = this.e;
        id idVar = idVarArr[0];
        if (idVar != null) {
            idVar.dismiss();
        }
        if (idVarArr[0] == b94.i) {
            b94.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class w84 implements TextView.OnEditorActionListener {
    public final v84 a;
    public final int b;
    public final y57 c;
    public final boolean d;
    public final hd[] e;
    public final View f;
    public final z84 g;

    public w84(z84 z84Var, v84 v84Var, int i, y57 y57Var, boolean z, hd[] hdVarArr, View view) {
        this.g = z84Var;
        this.a = v84Var;
        this.b = i;
        this.c = y57Var;
        this.d = z;
        this.e = hdVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        v84 v84Var = this.a;
        if (v84Var.getText().toString().length() > this.b) {
            gl.A3(v84Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {v84Var.getText()};
        z84 z84Var = this.g;
        tL_textWithEntities.entities = ot6.d0(z84Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        z84Var.a(this.c, tL_textWithEntities, this.d);
        hd[] hdVarArr = this.e;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == z84.i) {
            z84.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

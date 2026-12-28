package defpackage;

import android.view.KeyEvent;
import android.webkit.JsPromptResult;
import android.widget.TextView;
public final class xw0 implements TextView.OnEditorActionListener {
    public final boolean[] a;
    public final JsPromptResult b;
    public final nx3 c;
    public final ze d;

    public xw0(boolean[] zArr, JsPromptResult jsPromptResult, nx3 nx3Var, ze zeVar) {
        this.a = zArr;
        this.b = jsPromptResult;
        this.c = nx3Var;
        this.d = zeVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        boolean[] zArr = this.a;
        if (!zArr[0]) {
            zArr[0] = true;
            this.b.confirm(this.c.getText().toString());
            this.d.dismiss();
        }
        return true;
    }
}

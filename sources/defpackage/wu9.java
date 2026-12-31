package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class wu9 implements TextView.OnEditorActionListener {
    public final byte a;
    public final bf b;

    public wu9(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                pm.x1(textView);
                View d = bfVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                bfVar.d(-1).callOnClick();
                return true;
        }
    }
}

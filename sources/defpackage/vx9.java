package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class vx9 implements TextView.OnEditorActionListener {
    public final byte a;
    public final wd b;

    public vx9(wd wdVar, byte b) {
        this.a = b;
        this.b = wdVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        wd wdVar = this.b;
        switch (b) {
            case 0:
                ul.v1(textView);
                View f = wdVar.f(-1);
                if (f != null) {
                    f.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                wdVar.f(-1).callOnClick();
                return true;
        }
    }
}

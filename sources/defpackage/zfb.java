package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zfb implements View.OnClickListener {
    public final byte a;
    public final tgb b;

    public zfb(tgb tgbVar, byte b) {
        this.a = b;
        this.b = tgbVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        tgb tgbVar = this.b;
        switch (b) {
            case 0:
                if (tgbVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new fhb(), obj);
                    return;
                }
                return;
            default:
                if (tgbVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new fhb(), obj2);
                    return;
                }
                return;
        }
    }
}

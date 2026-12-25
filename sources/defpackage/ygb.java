package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ygb implements View.OnClickListener {
    public final byte a;
    public final shb b;

    public ygb(shb shbVar, byte b) {
        this.a = b;
        this.b = shbVar;
    }

    @Override
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        shb shbVar = this.b;
        switch (b) {
            case 0:
                if (shbVar.e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new eib(), obj);
                    return;
                }
                return;
            default:
                if (shbVar.e > 0 && (R2 = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R2.showAsSheet(new eib(), obj2);
                    return;
                }
                return;
        }
    }
}

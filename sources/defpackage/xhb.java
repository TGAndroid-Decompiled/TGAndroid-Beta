package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xhb implements View.OnClickListener {
    public final byte a;
    public final rib b;

    public xhb(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        rib ribVar = this.b;
        switch (b) {
            case 0:
                if (ribVar.e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new djb(), obj);
                    return;
                }
                return;
            default:
                if (ribVar.e > 0 && (R2 = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R2.showAsSheet(new djb(), obj2);
                    return;
                }
                return;
        }
    }
}

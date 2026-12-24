package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z9b implements View.OnClickListener {
    public final byte a;
    public final tab b;

    public z9b(tab tabVar, byte b) {
        this.a = b;
        this.b = tabVar;
    }

    @Override
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        tab tabVar = this.b;
        switch (b) {
            case 0:
                if (tabVar.e > 0 && (R = LaunchActivity.R()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R.showAsSheet(new fbb(), obj);
                    return;
                }
                return;
            default:
                if (tabVar.e > 0 && (R2 = LaunchActivity.R()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    R2.showAsSheet(new fbb(), obj2);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z7b implements View.OnClickListener {
    public final byte a;
    public final t8b b;

    public z7b(t8b t8bVar, byte b) {
        this.a = b;
        this.b = t8bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        t8b t8bVar = this.b;
        switch (b) {
            case 0:
                if (t8bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new g9b(), obj);
                    return;
                }
                return;
            default:
                if (t8bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new g9b(), obj2);
                    return;
                }
                return;
        }
    }
}

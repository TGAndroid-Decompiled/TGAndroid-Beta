package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x0b implements View.OnClickListener {
    public final byte a;
    public final q1b b;

    public x0b(q1b q1bVar, byte b) {
        this.a = b;
        this.b = q1bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        q1b q1bVar = this.b;
        switch (b) {
            case 0:
                if (q1bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new b2b(), obj);
                    return;
                }
                return;
            default:
                if (q1bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new b2b(), obj2);
                    return;
                }
                return;
        }
    }
}

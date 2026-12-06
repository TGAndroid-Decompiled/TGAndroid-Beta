package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w5b implements View.OnClickListener {
    public final byte a;
    public final p6b b;

    public w5b(p6b p6bVar, byte b) {
        this.a = b;
        this.b = p6bVar;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        p6b p6bVar = this.b;
        switch (b) {
            case 0:
                if (p6bVar.e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q.showAsSheet(new c7b(), obj);
                    return;
                }
                return;
            default:
                if (p6bVar.e > 0 && (Q2 = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q2.showAsSheet(new c7b(), obj2);
                    return;
                }
                return;
        }
    }
}

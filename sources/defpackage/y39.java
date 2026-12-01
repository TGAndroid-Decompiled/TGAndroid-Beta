package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class y39 implements ed {
    public final g49 a;

    public y39(g49 g49Var) {
        this.a = g49Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        g49 g49Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            g49Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}

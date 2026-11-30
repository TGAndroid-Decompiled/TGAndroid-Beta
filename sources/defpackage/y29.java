package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class y29 implements fd {
    public final h39 a;

    public y29(h39 h39Var) {
        this.a = h39Var;
    }

    @Override
    public final void u(id idVar, int i) {
        h39 h39Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            h39Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}

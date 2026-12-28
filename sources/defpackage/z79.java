package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class z79 implements re {
    public final i89 a;

    public z79(i89 i89Var) {
        this.a = i89Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        i89 i89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            i89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}

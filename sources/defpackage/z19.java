package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class z19 implements fe {
    public final i29 a;

    public z19(i29 i29Var) {
        this.a = i29Var;
    }

    @Override
    public final void v(ie ieVar, int i) {
        i29 i29Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            i29Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}

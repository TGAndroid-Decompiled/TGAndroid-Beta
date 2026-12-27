package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class yve implements ve, ohe, phe {
    public final pxe a;

    public yve(pxe pxeVar) {
        this.a = pxeVar;
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(lceVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((lce) obj, (View) obj2);
    }

    @Override
    public final void o(df dfVar, int i) {
        pxe pxeVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            pxeVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}

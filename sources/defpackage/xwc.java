package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class xwc implements nd, dkc, ekc {
    public final pyc a;

    public xwc(pyc pycVar) {
        this.a = pycVar;
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(rfcVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((rfc) obj, (View) obj2);
    }

    @Override
    public final void n(qd qdVar, int i) {
        pyc pycVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            pycVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}

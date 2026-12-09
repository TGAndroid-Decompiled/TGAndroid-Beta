package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class xxc implements vd, elc, flc {
    public final ozc a;

    public xxc(ozc ozcVar) {
        this.a = ozcVar;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((sgc) obj, (View) obj2);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(sgcVar, view));
    }

    @Override
    public final void m(de deVar, int i) {
        ozc ozcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ozcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}

package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class xcf extends d0a {
    public final edf f;

    public xcf(edf edfVar, Context context, wue wueVar) {
        super(context, 14.0f, wueVar);
        this.f = edfVar;
    }

    @Override
    public final void a(String str) {
        p7b p7bVar = this.f.w;
        o7b o7bVar = p7bVar.W;
        int i = p7bVar.c;
        if (p7bVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(p7bVar.R, true);
            p7bVar.R = 0;
        }
        if (p7bVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(p7bVar.S, true);
            p7bVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            p7bVar.V = null;
            p7bVar.J.clear();
            p7bVar.M.clear();
            p7bVar.I.clear();
            p7bVar.e.T(false);
            p7bVar.f();
        } else {
            p7bVar.V = str.toLowerCase();
        }
        pm.r(o7bVar);
        pm.i3(o7bVar, 300L);
    }
}

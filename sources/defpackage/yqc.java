package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class yqc extends iea {
    public final jrc f;

    public yqc(jrc jrcVar, Context context, h8c h8cVar) {
        super(context, 14.0f, h8cVar);
        this.f = jrcVar;
    }

    @Override
    public final void a(String str) {
        pob pobVar = this.f.w;
        oob oobVar = pobVar.W;
        int i = pobVar.c;
        if (pobVar.R != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pobVar.R, true);
            pobVar.R = 0;
        }
        if (pobVar.S != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(pobVar.S, true);
            pobVar.S = 0;
        }
        if (TextUtils.isEmpty(str)) {
            pobVar.V = null;
            pobVar.J.clear();
            pobVar.M.clear();
            pobVar.I.clear();
            pobVar.e.b(false);
            pobVar.f();
        } else {
            pobVar.V = str.toLowerCase();
        }
        cn.r(oobVar);
        cn.h3(oobVar, 300L);
    }
}

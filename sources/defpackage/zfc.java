package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class zfc extends z4a {
    public final kgc f;

    public zfc(kgc kgcVar, Context context, yxb yxbVar) {
        super(context, 14.0f, yxbVar);
        this.f = kgcVar;
    }

    @Override
    public final void a(String str) {
        xeb xebVar = this.f.w;
        web webVar = xebVar.T;
        int i = xebVar.c;
        if (xebVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(xebVar.O, true);
            xebVar.O = 0;
        }
        if (xebVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(xebVar.P, true);
            xebVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            xebVar.S = null;
            xebVar.G.clear();
            xebVar.J.clear();
            xebVar.F.clear();
            xebVar.e.b(false);
            xebVar.f();
        } else {
            xebVar.S = str.toLowerCase();
        }
        bm.r(webVar);
        bm.g3(webVar, 300L);
    }
}

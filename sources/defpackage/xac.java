package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
public final class xac extends x0a {
    public final ibc f;

    public xac(ibc ibcVar, Context context, atb atbVar) {
        super(context, 14.0f, atbVar);
        this.f = ibcVar;
    }

    @Override
    public final void a(String str) {
        bab babVar = this.f.w;
        aab aabVar = babVar.T;
        int i = babVar.c;
        if (babVar.O != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(babVar.O, true);
            babVar.O = 0;
        }
        if (babVar.P != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(babVar.P, true);
            babVar.P = 0;
        }
        if (TextUtils.isEmpty(str)) {
            babVar.S = null;
            babVar.G.clear();
            babVar.J.clear();
            babVar.F.clear();
            babVar.e.b(false);
            babVar.f();
        } else {
            babVar.S = str.toLowerCase();
        }
        gl.r(aabVar);
        gl.e3(aabVar, 300L);
    }
}

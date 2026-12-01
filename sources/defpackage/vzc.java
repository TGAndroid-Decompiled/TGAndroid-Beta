package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vzc implements vm3, ed {
    public final xzc a;

    public vzc(xzc xzcVar) {
        this.a = xzcVar;
    }

    @Override
    public final void a(fl6 fl6Var, ArrayList arrayList) {
        xzc xzcVar = this.a;
        ArrayList arrayList2 = xzcVar.s;
        if (!xzcVar.r) {
            arrayList2.clear();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wm3 wm3Var = (wm3) obj;
                TLObject tLObject = wm3Var.a;
                if ((tLObject instanceof TLRPC.User) && xzc.e0((TLRPC.User) tLObject)) {
                    arrayList2.add((TLRPC.User) wm3Var.a);
                }
            }
            va vaVar = xzcVar.a;
            if (vaVar != null) {
                vaVar.g3.O(true);
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        xzc xzcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            xzcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}

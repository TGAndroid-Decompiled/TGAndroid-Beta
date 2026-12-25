package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xmb extends jwa {
    public final jnb T2;

    public xmb(jnb jnbVar, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = jnbVar;
    }

    @Override
    public final void D() {
        super.D();
        e eVar = this.T2.E1;
        if (eVar instanceof wx1) {
            cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((wx1) eVar).e0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cn.h3(new v79(this, jv6Var, i, (byte) 21), 100L);
    }
}

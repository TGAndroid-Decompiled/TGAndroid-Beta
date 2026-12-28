package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class xc6 extends jj5 {
    public xc6(zc6 zc6Var, Bundle bundle) {
        super(bundle);
    }

    public final void H0(TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        int i = 0;
        if (tLObject instanceof ezc) {
            ezc ezcVar = (ezc) tLObject;
            gj7.w1(this.currentAccount).q4(ezcVar.users, false);
            gj7.w1(this.currentAccount).j4(ezcVar.chats, false);
            ArrayList A0 = gj7.A0(ezcVar, hvc.class);
            int size = A0.size();
            a1c a1cVar = null;
            while (i < size) {
                Object obj = A0.get(i);
                i++;
                a1cVar = ((hvc) obj).call;
            }
            if (LaunchActivity.N1 != null && a1cVar != null) {
                ?? tLObject2 = new TLObject();
                tLObject2.id = a1cVar.id;
                tLObject2.access_hash = a1cVar.access_hash;
                yhf.g(LaunchActivity.N1, this.currentAccount, tLObject2, false, a1cVar, hashSet);
            }
        } else if (tLObject instanceof ogd) {
            ogd ogdVar = (ogd) tLObject;
            gj7.w1(this.currentAccount).q4(ogdVar.users, false);
            gj7.w1(this.currentAccount).j4(ogdVar.chats, false);
            if (LaunchActivity.N1 != null) {
                ?? tLObject3 = new TLObject();
                a1c a1cVar2 = ogdVar.call;
                tLObject3.id = a1cVar2.id;
                tLObject3.access_hash = a1cVar2.access_hash;
                yhf.g(LaunchActivity.N1, this.currentAccount, tLObject3, false, a1cVar2, hashSet);
            }
        } else if (tL_error != null) {
            zc6.d().g0(tL_error, false);
        }
    }

    @Override
    public final void z0(HashSet hashSet) {
        if (hashSet.size() == 1) {
            qzc b2 = getMessagesController().b2((Long) hashSet.iterator().next());
            rzc c2 = getMessagesController().c2(b2.id);
            if (c2 == null) {
                ?? tLMethod = new TLMethod();
                tLMethod.id = getMessagesController().s1(b2.id);
                getConnectionsManager().sendRequest(tLMethod, new i04(this, b2, (byte) 18));
                return;
            }
            yhf.m(b2, false, c2.video_calls_available, getParentActivity(), c2, getAccountInstance());
        } else {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod2, new i04(this, hashSet, (byte) 19));
        }
        finishFragment();
    }
}

package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class waa implements TextWatcher {
    public final du9 a = new du9(this, (byte) 25);
    public final dba b;

    public waa(dba dbaVar) {
        this.b = dbaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        dba dbaVar = this.b;
        String obj = dbaVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        cba cbaVar = dbaVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = cbaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        cbaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                cbaVar.r = false;
                if (cbaVar.n >= 0) {
                    ConnectionsManager.getInstance(cbaVar.a).cancelRequest(cbaVar.n, true);
                    cbaVar.n = -1;
                }
                cbaVar.f = false;
                cbaVar.d.clear();
                cbaVar.h = false;
            } else {
                cbaVar.r = true;
                cbaVar.h = false;
            }
            cbaVar.b();
        }
        vjc vjcVar = dbaVar.Z1;
        if (vjcVar != null) {
            vjcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        du9 du9Var = this.a;
        if (length <= 0) {
            bm.r(du9Var);
            a();
            return;
        }
        bm.r(du9Var);
        bm.g3(du9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

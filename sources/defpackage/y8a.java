package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class y8a implements TextWatcher {
    public final lx9 a = new lx9(this, (byte) 17);
    public final f9a b;

    public y8a(f9a f9aVar) {
        this.b = f9aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        f9a f9aVar = this.b;
        String obj = f9aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        e9a e9aVar = f9aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = e9aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        e9aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                e9aVar.r = false;
                if (e9aVar.n >= 0) {
                    ConnectionsManager.getInstance(e9aVar.a).cancelRequest(e9aVar.n, true);
                    e9aVar.n = -1;
                }
                e9aVar.f = false;
                e9aVar.d.clear();
                e9aVar.h = false;
            } else {
                e9aVar.r = true;
                e9aVar.h = false;
            }
            e9aVar.b();
        }
        hhc hhcVar = f9aVar.Z1;
        if (hhcVar != null) {
            hhcVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        lx9 lx9Var = this.a;
        if (length <= 0) {
            ul.r(lx9Var);
            a();
            return;
        }
        ul.r(lx9Var);
        ul.f3(lx9Var, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

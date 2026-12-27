package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class zja implements TextWatcher {
    public final yja a = new yja(this, (byte) 0);
    public final gka b;

    public zja(gka gkaVar) {
        this.b = gkaVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        gka gkaVar = this.b;
        String obj = gkaVar.W1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        fka fkaVar = gkaVar.a2;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = fkaVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        fkaVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                fkaVar.r = false;
                if (fkaVar.n >= 0) {
                    ConnectionsManager.getInstance(fkaVar.a).cancelRequest(fkaVar.n, true);
                    fkaVar.n = -1;
                }
                fkaVar.f = false;
                fkaVar.d.clear();
                fkaVar.h = false;
            } else {
                fkaVar.r = true;
                fkaVar.h = false;
            }
            fkaVar.b();
        }
        wde wdeVar = gkaVar.c2;
        if (wdeVar != null) {
            wdeVar.O(true);
        }
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        yja yjaVar = this.a;
        if (length <= 0) {
            an.r(yjaVar);
            a();
            return;
        }
        an.r(yjaVar);
        an.i3(yjaVar, 300L);
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

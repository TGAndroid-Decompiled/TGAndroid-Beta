package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xma extends sb9 {
    public final Context c;
    public final l0a e;
    public wma f;
    public final TLRPC.Chat n;
    public final eoa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public xma(eoa eoaVar, Context context) {
        this.s = eoaVar;
        this.c = context;
        l0a l0aVar = new l0a(true);
        this.e = l0aVar;
        l0aVar.a = new vma(this);
        this.n = eoaVar.G1.f();
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    public final TLObject E(int i) {
        l0a l0aVar = this.e;
        int size = l0aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) l0aVar.g.get(i);
        }
        return null;
    }

    public final void F(String str, boolean z) {
        long j;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        this.d.clear();
        this.e.f(null, null);
        l0a l0aVar = this.e;
        if (ae2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        l0aVar.g(null, true, false, true, false, j, false, 2, 0);
        f();
        int i = 0;
        while (true) {
            zma[] zmaVarArr = this.s.n0;
            if (i >= zmaVarArr.length) {
                break;
            }
            if (zmaVarArr[i].F == 7 && !TextUtils.isEmpty(str)) {
                this.s.n0[i].w.e(true, z);
            }
            i++;
        }
        if (!TextUtils.isEmpty(str)) {
            aq3 aq3Var = Utilities.g;
            wma wmaVar = new wma(this, str, (byte) 0);
            this.f = wmaVar;
            aq3Var.d(wmaVar, 300L);
        }
    }

    @Override
    public final int b() {
        return this.h;
    }

    @Override
    public final int d(int i) {
        return 22;
    }

    @Override
    public final void f() {
        int size = this.e.g.size();
        this.h = size;
        if (size > 0) {
            eoa eoaVar = this.s;
            if (eoaVar.Y0) {
                zma zmaVar = eoaVar.n0[0];
                if (zmaVar.F == 7 && zmaVar.h.getAdapter() != this) {
                    eoaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        eoa eoaVar = this.s;
        e eVar = eoaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(a87.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        ogc.p(X1);
        l0a l0aVar = this.e;
        l0aVar.g.size();
        String str = l0aVar.n;
        if (str != null) {
            String r = ogc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int z1 = gl.z1(r, str);
            if (z1 != -1) {
                spannableStringBuilder.setSpan(new hq4(ctb.q6, eoaVar.I1), z1, str.length() + z1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = yc9Var.a;
        if (view instanceof sm6) {
            sm6 sm6Var = (sm6) view;
            sm6Var.setTag(Integer.valueOf(i));
            sm6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        eoa eoaVar = this.s;
        sm6 sm6Var = new sm6(this.c, 9, 5, true, eoaVar.I1);
        aub.h(ctb.d6, eoaVar.I1, sm6Var);
        sm6Var.setDelegate(new vma(this));
        return new yc9(sm6Var);
    }
}

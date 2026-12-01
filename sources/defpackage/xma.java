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
public final class xma extends tb9 {
    public final Context c;
    public final m0a e;
    public wma f;
    public final TLRPC.Chat n;
    public final foa s;
    public ArrayList d = new ArrayList();
    public int h = 0;
    public int r = 0;

    public xma(foa foaVar, Context context) {
        this.s = foaVar;
        this.c = context;
        m0a m0aVar = new m0a(true);
        this.e = m0aVar;
        m0aVar.a = new vma(this);
        this.n = foaVar.G1.f();
    }

    @Override
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final TLObject E(int i) {
        m0a m0aVar = this.e;
        int size = m0aVar.g.size();
        if (i >= 0 && i < size) {
            return (TLObject) m0aVar.g.get(i);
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
        m0a m0aVar = this.e;
        if (ae2.T(this.n)) {
            j = this.n.id;
        } else {
            j = 0;
        }
        m0aVar.g(null, true, false, true, false, j, false, 2, 0);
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
            zp3 zp3Var = Utilities.g;
            wma wmaVar = new wma(this, str, (byte) 0);
            this.f = wmaVar;
            zp3Var.d(wmaVar, 300L);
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
            foa foaVar = this.s;
            if (foaVar.Y0) {
                zma zmaVar = foaVar.n0[0];
                if (zmaVar.F == 7 && zmaVar.h.getAdapter() != this) {
                    foaVar.z1(false);
                }
            }
        }
        super.f();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        TLRPC.User X1;
        SpannableStringBuilder spannableStringBuilder;
        foa foaVar = this.s;
        e eVar = foaVar.y1;
        TLObject E = E(i);
        if (E instanceof TLRPC.ChannelParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(z77.B1(((TLRPC.ChannelParticipant) E).peer)));
        } else if (E instanceof TLRPC.ChatParticipant) {
            X1 = eVar.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
        } else {
            return;
        }
        rgc.p(X1);
        m0a m0aVar = this.e;
        m0aVar.g.size();
        String str = m0aVar.n;
        if (str != null) {
            String r = rgc.r(X1);
            spannableStringBuilder = new SpannableStringBuilder(r);
            int z1 = gl.z1(r, str);
            if (z1 != -1) {
                spannableStringBuilder.setSpan(new gq4(etb.q6, foaVar.I1), z1, str.length() + z1, 33);
            }
        } else {
            spannableStringBuilder = null;
        }
        View view = zc9Var.a;
        if (view instanceof rm6) {
            rm6 rm6Var = (rm6) view;
            rm6Var.setTag(Integer.valueOf(i));
            rm6Var.c(X1, spannableStringBuilder, null, false);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        foa foaVar = this.s;
        rm6 rm6Var = new rm6(this.c, 9, 5, true, foaVar.I1);
        cub.h(etb.d6, foaVar.I1, rm6Var);
        rm6Var.setDelegate(new vma(this));
        return new zc9(rm6Var);
    }
}

package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ws7 implements rfc {
    public final int[] a;
    public final c61 b;
    public final c61 c;
    public final TLRPC.TL_messages_requestUrlAuth d;
    public final my0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final qw0 k;
    public final String l;
    public final wqb m;

    public ws7(int[] iArr, c61 c61Var, c61 c61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, my0 my0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, qw0 qw0Var, String str2, wqb wqbVar) {
        this.a = iArr;
        this.b = c61Var;
        this.c = c61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = my0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = qw0Var;
        this.l = str2;
        this.m = wqbVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        c61 c61Var = this.b;
        c61 c61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final my0 my0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final qw0 qw0Var = this.k;
        final String str2 = this.l;
        final wqb wqbVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !c61Var.R && !c61Var2.R) {
            final ie ieVar = new ie(3, null, a.b);
            ieVar.q(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new lc((byte) 0), new kfc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence L2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    ie.this.dismiss();
                    my0 my0Var2 = my0Var;
                    if (urlAuthResult2 != null) {
                        my0Var2.dismiss();
                        zs7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, qw0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            my0Var2.dismiss();
                            d41 a = zs7.a();
                            String M0 = nd6.M0(2131753089, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                L2 = nd6.M0(2131753090, null);
                            } else {
                                L2 = hm.L2(brb.v0(brb.xj, wqbVar), nd6.a0(null, null, 2131753091, str3));
                            }
                            a.I(2131624012, M0, L2).j();
                            return;
                        }
                        um8.u(my0Var2.F, my0Var2.J0, tL_error, false);
                    }
                }
            });
        }
    }
}

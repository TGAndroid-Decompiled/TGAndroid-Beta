package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class xx7 implements xkc {
    public final int[] a;
    public final l61 b;
    public final l61 c;
    public final TLRPC.TL_messages_requestUrlAuth d;
    public final vy0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final zw0 k;
    public final String l;
    public final ewb m;

    public xx7(int[] iArr, l61 l61Var, l61 l61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, vy0 vy0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, zw0 zw0Var, String str2, ewb ewbVar) {
        this.a = iArr;
        this.b = l61Var;
        this.c = l61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = vy0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = zw0Var;
        this.l = str2;
        this.m = ewbVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        l61 l61Var = this.b;
        l61 l61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final vy0 vy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final zw0 zw0Var = this.k;
        final String str2 = this.l;
        final ewb ewbVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !l61Var.R && !l61Var2.R) {
            final ce ceVar = new ce(3, null, a.b);
            ceVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new sc((byte) 0), new qkc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence O2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    ce.this.dismiss();
                    vy0 vy0Var2 = vy0Var;
                    if (urlAuthResult2 != null) {
                        vy0Var2.dismiss();
                        ay7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, zw0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            vy0Var2.dismiss();
                            m41 a = ay7.a();
                            String M0 = jh6.M0(2131753115, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                O2 = jh6.M0(2131753116, null);
                            } else {
                                O2 = am.O2(jwb.w0(jwb.vj, ewbVar), jh6.a0(null, null, 2131753117, str3));
                            }
                            a.I(2131624012, M0, O2).j();
                            return;
                        }
                        zr8.u(vy0Var2.E, vy0Var2.H0, tL_error, false);
                    }
                }
            });
        }
    }
}

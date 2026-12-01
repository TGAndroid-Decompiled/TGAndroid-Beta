package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class vu7 implements phc {
    public final int[] a;
    public final o51 b;
    public final o51 c;
    public final TLRPC.TL_messages_requestUrlAuth d;
    public final yx0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final cw0 k;
    public final String l;
    public final vsb m;

    public vu7(int[] iArr, o51 o51Var, o51 o51Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, yx0 yx0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, cw0 cw0Var, String str2, vsb vsbVar) {
        this.a = iArr;
        this.b = o51Var;
        this.c = o51Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = yx0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = cw0Var;
        this.l = str2;
        this.m = vsbVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        o51 o51Var = this.b;
        o51 o51Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final yx0 yx0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final cw0 cw0Var = this.k;
        final String str2 = this.l;
        final vsb vsbVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !o51Var.R && !o51Var2.R) {
            final hd hdVar = new hd(3, null, a.b);
            hdVar.q(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new hc((byte) 0), new ihc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence M2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    hd.this.dismiss();
                    yx0 yx0Var2 = yx0Var;
                    if (urlAuthResult2 != null) {
                        yx0Var2.dismiss();
                        yu7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, cw0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            yx0Var2.dismiss();
                            p31 a = yu7.a();
                            String M0 = ue6.M0(2131753113, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                M2 = ue6.M0(2131753114, null);
                            } else {
                                M2 = gl.M2(zsb.v0(zsb.xj, vsbVar), ue6.a0(null, null, 2131753115, str3));
                            }
                            a.I(2131624012, M0, M2).j();
                            return;
                        }
                        vo8.u(yx0Var2.E, yx0Var2.H0, tL_error, false);
                    }
                }
            });
        }
    }
}

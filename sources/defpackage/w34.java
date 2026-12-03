package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w34 extends kc9 {
    public c24 F;
    public boolean G;
    public int H;
    public int I;
    public boolean L;
    public final r44 M;
    public final Context c;
    public final boolean d;
    public final y34 e;
    public final int f;
    public int h;
    public TLRPC.User n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap E = new HashMap();
    public int J = -1;
    public int K = -1;

    public w34(r44 r44Var, Context context, boolean z, int i) {
        y34 y34Var;
        this.M = r44Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            y34Var = null;
        } else {
            y34Var = new y34(r44Var, context);
        }
        this.e = y34Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        r44 r44Var = this.M;
        u14 u14Var = r44Var.i0;
        HashMap hashMap = r44Var.m0;
        w34 w34Var = r44Var.o0;
        if (str != null && str.equals(this.x)) {
            this.h = 0;
            if (z3 && (!(tLObject instanceof TLRPC.messages_BotResults) || ((TLRPC.messages_BotResults) tLObject).results.isEmpty())) {
                F(str, str2, z, z2, false);
                return;
            }
            HashMap hashMap2 = this.E;
            boolean z5 = this.d;
            ArrayList arrayList = this.y;
            if (!z5 && TextUtils.isEmpty(str2)) {
                arrayList.clear();
                hashMap2.clear();
                r44Var.p0.d(false);
            }
            if (tLObject instanceof TLRPC.messages_BotResults) {
                int size = arrayList.size();
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, messages_botresults);
                }
                if (!z3 && messages_botresults.cache_time != 0) {
                    oj7.a0(r44Var.d1).w1(str3, messages_botresults);
                }
                this.r = messages_botresults.next_offset;
                int i = 0;
                for (int i2 = 0; i2 < messages_botresults.results.size(); i2++) {
                    TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i2);
                    if (!hashMap2.containsKey(botInlineResult.id)) {
                        botInlineResult.query_id = messages_botresults.query_id;
                        arrayList.add(botInlineResult);
                        hashMap2.put(botInlineResult.id, botInlineResult);
                        i++;
                    }
                }
                if (size != arrayList.size() && !TextUtils.isEmpty(this.r)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.s = z4;
                if (i != 0) {
                    if (z2 && size == 0) {
                        f();
                    } else {
                        I();
                        if (z5) {
                            int i3 = this.I;
                            if (size != 0) {
                                w34Var.getClass();
                                g(i3 + size);
                                int i4 = this.I;
                                w34Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                w34Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            w34Var.getClass();
                            p(size, i);
                        }
                    }
                } else if (arrayList.isEmpty()) {
                    f();
                }
            } else {
                f();
            }
            if (!z5) {
                if (u14Var.getAdapter() != this) {
                    u14Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    r44Var.j0.g1(0, 0);
                    r44Var.C(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        r44 r44Var = this.M;
        HashMap hashMap = r44Var.m0;
        u14 u14Var = r44Var.i0;
        w14 w14Var = r44Var.p0;
        int i = r44Var.d1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        y34 y34Var = this.e;
        if (y34Var != null) {
            y34Var.a(z2);
        }
        TLObject c2 = yg7.s1(i).c2(yg7.s1(i).p3);
        boolean z4 = c2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.G) {
                    this.G = true;
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = yg7.s1(i).p3;
                    ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new ff(this, (byte) 24));
                }
                if (!z5) {
                    w14Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            w14Var.d(true);
        }
        this.n = (TLRPC.User) c2;
        final String q = ig4.q("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final w34 w34Var = w34.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = q;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        w34.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.E.clear();
            if (u14Var.getAdapter() != this) {
                u14Var.setAdapter(this);
            }
            f();
            r44Var.j0.g1(0, 0);
            r44Var.C(2);
        }
        if (z3 && hashMap.containsKey(q)) {
            E(str, str2, z, z2, true, q, (TLObject) hashMap.get(q));
        } else if (r44Var.l0.a.contains(q)) {
        } else {
            if (z3) {
                this.h = -1;
                oj7.a0(i).N(q, requestDelegate);
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str == null) {
                str = "";
            }
            tL_messages_getInlineBotResults.query = str;
            tL_messages_getInlineBotResults.bot = yg7.s1(i).q1(this.n);
            tL_messages_getInlineBotResults.offset = str2;
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        r44 r44Var = this.M;
        u14 u14Var = r44Var.i0;
        int i = r44Var.d1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            y34 y34Var = this.e;
            if (y34Var != null) {
                y34Var.a(false);
            }
            c24 c24Var = this.F;
            if (c24Var != null) {
                ol.r(c24Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.L) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = r44Var.q0.getCurrentPosition();
                if (currentPosition != r44Var.s0 && currentPosition != r44Var.t0) {
                    H((String) yg7.s1(i).y3.get(currentPosition - r44Var.u0));
                    return;
                }
                rc9 adapter = u14Var.getAdapter();
                w34 w34Var = r44Var.o0;
                if (adapter != w34Var) {
                    u14Var.setAdapter(w34Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                c24 c24Var2 = new c24(this, str, (byte) 6);
                this.F = c24Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                ol.e3(c24Var2, j);
            }
        }
    }

    public final void H(String str) {
        if (this.w && TextUtils.equals(this.x, str)) {
            this.M.j0.g1(0, 0);
        } else {
            F(str, "", true, true, true);
        }
    }

    public final void I() {
        this.J = -1;
        this.K = -1;
        this.H = 0;
        boolean z = this.d;
        if (z) {
            this.H = this.I;
        }
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            if (z && this.I > 0) {
                int i = this.H;
                this.H = i + 1;
                this.J = i;
            }
            int i2 = this.H;
            this.K = i2;
            this.H = arrayList.size() + i2;
        } else if (!z) {
            this.H++;
        }
    }

    @Override
    public final int b() {
        return this.H;
    }

    @Override
    public final int d(int i) {
        if (this.d) {
            if (i == this.J) {
                return 2;
            }
            return 0;
        } else if (this.y.isEmpty()) {
            return 3;
        } else {
            return 0;
        }
    }

    @Override
    public final void f() {
        int i;
        r44 r44Var = this.M;
        u14 u14Var = r44Var.i0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.I = r44Var.j1.size();
            } else {
                x34 x34Var = r44Var.j0;
                if (u14Var.getMeasuredWidth() != 0) {
                    int measuredWidth = u14Var.getMeasuredWidth();
                    int i2 = x34Var.J;
                    int M = ol.M(100.0f);
                    this.I = 0;
                    int size = r44Var.j1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) r44Var.j1.get(i6);
                        fsa A1 = r94.A1(x34Var.D1(document, document.attributes));
                        int min = Math.min(i2, (int) Math.floor((((A1.a / A1.b) * M) / measuredWidth) * i2));
                        if (i3 < min) {
                            this.I += i4;
                            i5++;
                            if (i5 == i) {
                                break;
                            }
                            i3 = i2;
                            i4 = 0;
                        }
                        i4++;
                        i3 -= min;
                    }
                    if (i5 < i) {
                        this.I += i4;
                    }
                }
            }
        }
        I();
        super.f();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        if (od9Var.f != 0) {
            return;
        }
        sy2 sy2Var = (sy2) od9Var.a;
        int i2 = this.K;
        if (i2 >= 0 && i >= i2) {
            sy2Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.M.j1.get(i);
        sy2Var.getClass();
        sy2Var.d(0, "gif" + document, document);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            r44 r44Var = this.M;
            if (i != 1) {
                if (i != 2) {
                    ad9 ad9Var = new ad9(-1, -2);
                    view = this.e;
                    view.setLayoutParams(ad9Var);
                } else {
                    n9b n9bVar = new n9b(this.c, false, false, r44Var.a2, r44Var.j2);
                    n9bVar.a(0, of6.M0(2131750791, null));
                    ad9 ad9Var2 = new ad9(-1, -2);
                    ((ViewGroup.MarginLayoutParams) ad9Var2).topMargin = ol.M(2.5f);
                    ((ViewGroup.MarginLayoutParams) ad9Var2).bottomMargin = ol.M(5.5f);
                    n9bVar.setLayoutParams(ad9Var2);
                    view = n9bVar;
                }
            } else {
                view = new View(r44Var.getContext());
                view.setLayoutParams(new ad9(-1, r44Var.c1));
            }
        } else {
            sy2 sy2Var = new sy2(this.c);
            sy2Var.setIsKeyboard(true);
            sy2Var.setCanPreviewGif(true);
            view = sy2Var;
        }
        return new od9(view);
    }
}

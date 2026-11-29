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
public final class y24 extends t99 {
    public lx3 F;
    public boolean G;
    public int H;
    public int I;
    public boolean L;
    public final t34 M;
    public final Context c;
    public final boolean d;
    public final a34 e;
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

    public y24(t34 t34Var, Context context, boolean z, int i) {
        a34 a34Var;
        this.M = t34Var;
        this.c = context;
        this.d = z;
        this.f = i;
        if (z) {
            a34Var = null;
        } else {
            a34Var = new a34(t34Var, context);
        }
        this.e = a34Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        boolean z4;
        t34 t34Var = this.M;
        w04 w04Var = t34Var.i0;
        HashMap hashMap = t34Var.m0;
        y24 y24Var = t34Var.o0;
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
                t34Var.p0.d(false);
            }
            if (tLObject instanceof TLRPC.messages_BotResults) {
                int size = arrayList.size();
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
                if (!hashMap.containsKey(str3)) {
                    hashMap.put(str3, messages_botresults);
                }
                if (!z3 && messages_botresults.cache_time != 0) {
                    nh7.a0(t34Var.d1).w1(str3, messages_botresults);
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
                                y24Var.getClass();
                                g(i3 + size);
                                int i4 = this.I;
                                y24Var.getClass();
                                p(i4 + size + 1, i);
                            } else {
                                y24Var.getClass();
                                p(i3, i + 1);
                            }
                        } else {
                            if (size != 0) {
                                g(size);
                            }
                            y24Var.getClass();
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
                if (w04Var.getAdapter() != this) {
                    w04Var.setAdapter(this);
                }
                if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    t34Var.j0.g1(0, 0);
                    t34Var.D(2);
                }
            }
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        t34 t34Var = this.M;
        HashMap hashMap = t34Var.m0;
        w04 w04Var = t34Var.i0;
        y04 y04Var = t34Var.p0;
        int i = t34Var.d1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        a34 a34Var = this.e;
        if (a34Var != null) {
            a34Var.a(z2);
        }
        TLObject d2 = ye7.t1(i).d2(ye7.t1(i).p3);
        boolean z4 = d2 instanceof TLRPC.User;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.G) {
                    this.G = true;
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = ye7.t1(i).p3;
                    ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new zf(this, (byte) 24));
                }
                if (!z5) {
                    y04Var.d(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            y04Var.d(true);
        }
        this.n = (TLRPC.User) d2;
        final String q = te4.q("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final y24 y24Var = y24.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = q;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        y24.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.E.clear();
            if (w04Var.getAdapter() != this) {
                w04Var.setAdapter(this);
            }
            f();
            t34Var.j0.g1(0, 0);
            t34Var.D(2);
        }
        if (z3 && hashMap.containsKey(q)) {
            E(str, str2, z, z2, true, q, (TLObject) hashMap.get(q));
        } else if (t34Var.l0.a.contains(q)) {
        } else {
            if (z3) {
                this.h = -1;
                nh7.a0(i).N(q, requestDelegate);
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            if (str == null) {
                str = "";
            }
            tL_messages_getInlineBotResults.query = str;
            tL_messages_getInlineBotResults.bot = ye7.t1(i).r1(this.n);
            tL_messages_getInlineBotResults.offset = str2;
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            this.h = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, requestDelegate);
        }
    }

    public final void G(String str, boolean z) {
        long j;
        t34 t34Var = this.M;
        w04 w04Var = t34Var.i0;
        int i = t34Var.d1;
        if (!this.d) {
            int i2 = this.h;
            if (i2 != 0) {
                if (i2 >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
                }
                this.h = 0;
            }
            this.w = false;
            a34 a34Var = this.e;
            if (a34Var != null) {
                a34Var.a(false);
            }
            lx3 lx3Var = this.F;
            if (lx3Var != null) {
                hm.r(lx3Var);
            }
            if (TextUtils.isEmpty(str)) {
                this.x = null;
                if (this.L) {
                    F("", "", true, true, true);
                    return;
                }
                int currentPosition = t34Var.q0.getCurrentPosition();
                if (currentPosition != t34Var.s0 && currentPosition != t34Var.t0) {
                    H((String) ye7.t1(i).y3.get(currentPosition - t34Var.u0));
                    return;
                }
                aa9 adapter = w04Var.getAdapter();
                y24 y24Var = t34Var.o0;
                if (adapter != y24Var) {
                    w04Var.setAdapter(y24Var);
                    return;
                }
                return;
            }
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (!TextUtils.isEmpty(lowerCase)) {
                lx3 lx3Var2 = new lx3(this, str, (byte) 8);
                this.F = lx3Var2;
                if (z) {
                    j = 300;
                } else {
                    j = 0;
                }
                hm.d3(lx3Var2, j);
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
        t34 t34Var = this.M;
        w04 w04Var = t34Var.i0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.I = t34Var.j1.size();
            } else {
                z24 z24Var = t34Var.j0;
                if (w04Var.getMeasuredWidth() != 0) {
                    int measuredWidth = w04Var.getMeasuredWidth();
                    int i2 = z24Var.J;
                    int L = hm.L(100.0f);
                    this.I = 0;
                    int size = t34Var.j1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) t34Var.j1.get(i6);
                        kpa A1 = t84.A1(z24Var.D1(document, document.attributes));
                        int min = Math.min(i2, (int) Math.floor((((A1.a / A1.b) * L) / measuredWidth) * i2));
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
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f != 0) {
            return;
        }
        by2 by2Var = (by2) xa9Var.a;
        int i2 = this.K;
        if (i2 >= 0 && i >= i2) {
            by2Var.e((TLRPC.BotInlineResult) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.M.j1.get(i);
        by2Var.getClass();
        by2Var.d(0, "gif" + document, document);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            t34 t34Var = this.M;
            if (i != 1) {
                if (i != 2) {
                    ja9 ja9Var = new ja9(-1, -2);
                    view = this.e;
                    view.setLayoutParams(ja9Var);
                } else {
                    q6b q6bVar = new q6b(this.c, false, false, t34Var.a2, t34Var.j2);
                    q6bVar.a(0, nd6.M0(2131750767, null));
                    ja9 ja9Var2 = new ja9(-1, -2);
                    ((ViewGroup.MarginLayoutParams) ja9Var2).topMargin = hm.L(2.5f);
                    ((ViewGroup.MarginLayoutParams) ja9Var2).bottomMargin = hm.L(5.5f);
                    q6bVar.setLayoutParams(ja9Var2);
                    view = q6bVar;
                }
            } else {
                view = new View(t34Var.getContext());
                view.setLayoutParams(new ja9(-1, t34Var.c1));
            }
        } else {
            by2 by2Var = new by2(this.c);
            by2Var.setIsKeyboard(true);
            by2Var.setCanPreviewGif(true);
            view = by2Var;
        }
        return new xa9(view);
    }
}

package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w9a extends rz0 {
    public final g61 O1;
    public final v9a P1;
    public final w95 Q1;
    public final z9a R1;
    public final Paint S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final HashSet V1;
    public final HashSet W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final HashMap Z1;
    public final ArrayList a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public final zm d2;
    public String e2;
    public q9a f2;
    public int g2;
    public final TLRPC.Chat h2;
    public byte i2;
    public co0 j2;
    public int k2;
    public fo0 l2;
    public final q97 m2;

    public w9a(e eVar, long j) {
        super(eVar, false);
        this.S1 = new Paint(1);
        this.T1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.U1 = arrayList;
        this.V1 = new HashSet();
        this.W1 = new HashSet();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new HashMap();
        this.a2 = new ArrayList();
        this.b2 = new ArrayList();
        this.c2 = new LinkedHashMap();
        this.g2 = ul.M(134.0f);
        this.m2 = new q97(this, (byte) 27);
        this.s0 = 0;
        this.h2 = qh7.s1(this.a).M0(Long.valueOf(-j));
        ((ViewGroup) this.k1.getParent()).removeView(this.k1);
        ViewGroup viewGroup = this.b;
        n63 n63Var = n63.h;
        this.d2 = new zm(viewGroup, 0L, 350L, n63Var);
        z9a z9aVar = new z9a(getContext(), this.H0);
        this.R1 = z9aVar;
        z9aVar.setOnCloseClickListener(new r9a(this, (byte) 7));
        z9aVar.setText(E0());
        z9aVar.setCloseImageVisible(true);
        z9aVar.f.c(false, 0.0f);
        v9a v9aVar = new v9a(this, getContext(), this.H0);
        this.P1 = v9aVar;
        int i = svb.h5;
        qwb.h(i, this.H0, v9aVar);
        v9aVar.setOnSearchTextChange(new t9a(this, (byte) 0));
        this.Q1 = new w95(getContext(), this.H0);
        e1();
        ViewGroup viewGroup2 = this.b;
        int i2 = this.s0;
        viewGroup2.addView(z9aVar, n0f.f(-2.0f, -1, 55, i2, 0, i2, 0));
        ViewGroup viewGroup3 = this.b;
        int i3 = this.s0;
        viewGroup3.addView(v9aVar, n0f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        gs0 gs0Var = new gs0(getContext(), this.H0, (ce9) null);
        gs0Var.setClickable(true);
        gs0Var.setOrientation(1);
        gs0Var.setPadding(ul.M(10.0f), ul.M(10.0f), ul.M(10.0f), ul.M(10.0f));
        qwb.h(i, this.H0, gs0Var);
        g61 g61Var = new g61(this.H0, getContext(), true);
        this.O1 = g61Var;
        g61Var.setOnClickListener(new s9a(this, (byte) 1));
        gs0Var.addView(g61Var, n0f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i4 = this.s0;
        viewGroup4.addView(gs0Var, n0f.f(-2.0f, -1, 87, i4, 0, i4, 0));
        q9a q9aVar = this.f2;
        ce9 ce9Var = this.j1;
        q9aVar.n = arrayList;
        q9aVar.f = ce9Var;
        int i5 = this.s0;
        ce9Var.setPadding(i5, 0, i5, ul.M(60.0f));
        this.j1.j(new wr7(this, (byte) 21));
        this.j1.setOnItemClickListener(new am9(this, (byte) 25));
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63Var);
        ee3Var.C = false;
        ee3Var.m = false;
        this.j1.setItemAnimator(ee3Var);
        this.j1.i(new cs(this, (byte) 9));
        d1(false, true);
        V0(1, null, true);
        V0(3, null, true);
    }

    public static boolean W0(TLRPC.TL_help_country tL_help_country, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (er8.A(tL_help_country)) {
                String lowerCase = ul.K3(tL_help_country.default_name).toLowerCase();
                if (!lowerCase.startsWith(str) && !to9.t(" ", str, lowerCase)) {
                    String lowerCase2 = ul.K3(tL_help_country.iso2).toLowerCase();
                    if (lowerCase2.startsWith(str) || to9.t(" ", str, lowerCase2)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        q9a q9aVar = new q9a(this.H0, getContext(), true);
        this.f2 = q9aVar;
        return q9aVar;
    }

    @Override
    public final void E() {
        super.E();
        ul.r(this.m2);
    }

    @Override
    public final CharSequence E0() {
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    return "";
                }
                return fg6.M0(2131753274, null);
            }
            return fg6.M0(2131753589, null);
        }
        return fg6.M0(2131749462, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        v9a v9aVar;
        boolean z;
        this.k2 = i;
        z9a z9aVar = this.R1;
        z9aVar.setTranslationY(Math.max(i, (((z9aVar.getMeasuredHeight() - ul.m) - ul.M(40.0f)) / 2.0f) + ul.m));
        float translationY = z9aVar.getTranslationY() + z9aVar.getMeasuredHeight();
        this.P1.setTranslationY(translationY);
        this.j1.setTranslationY((v9aVar.getMeasuredHeight() + z9aVar.getMeasuredHeight()) - ul.M(16.0f));
        int w0 = svb.w0(svb.h5, this.H0);
        Paint paint = this.S1;
        paint.setColor(w0);
        int max = Math.max(0, i);
        if (max < ul.m) {
            z = true;
        } else {
            z = false;
        }
        zm zmVar = this.d2;
        int W1 = ul.W1(zmVar.d(z), max, 0);
        RectF rectF = ul.P;
        rectF.set(this.s0, W1, this.b.getWidth() - this.s0, ul.M(14.0f) + this.b.getHeight());
        float M = (1.0f - zmVar.c) * ul.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
    }

    public final void T0() {
        if (!TextUtils.isEmpty(this.e2)) {
            this.e2 = null;
            this.P1.setText("");
            ul.r(this.m2);
            ArrayList arrayList = this.X1;
            arrayList.clear();
            arrayList.addAll(ro0.f(this.h2.id));
            d1(false, false);
            d1(true, true);
        }
    }

    public final void U0(boolean z, Pair pair) {
        if (z) {
            HashMap hashMap = this.Z1;
            hashMap.putAll((Map) pair.first);
            this.a2.addAll((Collection) pair.second);
            Map.EL.forEach(hashMap, new p03(this, (byte) 1));
        }
        if (this.i2 == 3) {
            d1(true, true);
            Z0(true);
        }
    }

    public final void V0(int i, String str, boolean z) {
        TLRPC.ChannelParticipantsFilter tL_channelParticipantsSearch;
        String country;
        TLRPC.Chat chat = this.h2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                u9a u9aVar = new u9a(this, z, (byte) 1);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
                TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
                if (fg6.D0().B != null) {
                    country = fg6.D0().B.c();
                } else {
                    country = Locale.getDefault().getCountry();
                }
                tL_help_getCountriesList.lang_code = country;
                connectionsManager.sendRequest(tL_help_getCountriesList, new nf(u9aVar, (byte) 4));
                return;
            }
            long j = chat.id;
            t9a t9aVar = new t9a(this, (byte) 1);
            qh7 s1 = qh7.s1(uic.t0);
            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(uic.t0);
            TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
            tL_contacts_search.q = str;
            tL_contacts_search.limit = 50;
            connectionsManager2.sendRequest(tL_contacts_search, new jd7(s1, j, t9aVar, (byte) 1));
            return;
        }
        long j2 = chat.id;
        u9a u9aVar2 = new u9a(this, z, (byte) 0);
        qh7 s12 = qh7.s1(uic.t0);
        ConnectionsManager connectionsManager3 = ConnectionsManager.getInstance(uic.t0);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = s12.h1(j2);
        if (str == null) {
            tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsRecent();
        } else {
            tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        }
        tL_channels_getParticipants.filter = tL_channelParticipantsSearch;
        if (str == null) {
            str = "";
        }
        tL_channelParticipantsSearch.q = str;
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 50;
        connectionsManager3.sendRequest(tL_channels_getParticipants, new dm(s12, u9aVar2, (byte) 2));
    }

    @Override
    public final void W(Configuration configuration) {
        c1(false, true);
    }

    public final void X0(int i, ArrayList arrayList) {
        long j;
        this.i2 = i;
        this.e2 = null;
        HashSet hashSet = this.W1;
        hashSet.clear();
        HashSet hashSet2 = this.V1;
        hashSet2.clear();
        ArrayList arrayList2 = this.X1;
        arrayList2.clear();
        LinkedHashMap linkedHashMap = this.c2;
        linkedHashMap.clear();
        if (i != 1) {
            if (i == 2) {
                arrayList2.addAll(ro0.f(this.h2.id));
            }
        } else {
            arrayList2.addAll(this.Y1);
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.TL_inputPeerChat) {
                    j = -((TLRPC.TL_inputPeerChat) tLObject).chat_id;
                } else {
                    j = 0;
                }
                if (tLObject instanceof TLRPC.TL_inputPeerChannel) {
                    j = -((TLRPC.TL_inputPeerChannel) tLObject).channel_id;
                }
                if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                }
                if (tLObject instanceof TLRPC.TL_help_country) {
                    j = ((TLRPC.TL_help_country) tLObject).default_name.hashCode();
                }
                hashSet2.add(Long.valueOf(j));
                linkedHashMap.put(Long.valueOf(j), tLObject);
            }
        }
        hashSet.addAll(hashSet2);
        v9a v9aVar = this.P1;
        v9aVar.setText("");
        v9aVar.d.b(false);
        v9aVar.b(false, hashSet2, new r9a(this, (byte) 5), this.b2);
        e1();
        d1(false, true);
        this.R1.setText(E0());
        b1(false);
        Z0(false);
    }

    public final void Y0(boolean z) {
        go0 go0Var;
        HashSet hashSet = this.V1;
        if (hashSet.size() != 0 || z) {
            byte b = this.i2;
            LinkedHashMap linkedHashMap = this.c2;
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = this.b2;
                        int size = arrayList2.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList2.get(i);
                            i++;
                            TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj;
                            if (hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()))) {
                                arrayList.add(tL_help_country);
                            }
                        }
                        fo0 fo0Var = this.l2;
                        if (fo0Var != null) {
                            fo0Var.c.h1.E(0);
                            dp0 dp0Var = fo0Var.a;
                            ArrayList arrayList3 = dp0Var.V1;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            dp0Var.a1(false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                for (TLObject tLObject : linkedHashMap.values()) {
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        if (hashSet.contains(Long.valueOf(-chat.id))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                fo0 fo0Var2 = this.l2;
                if (fo0Var2 != null) {
                    fo0Var2.c.h1.E(0);
                    dp0 dp0Var2 = fo0Var2.a;
                    ArrayList arrayList5 = dp0Var2.T1;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    dp0Var2.a1(!go0Var.d, true);
                    return;
                }
                return;
            }
            ArrayList arrayList6 = new ArrayList();
            for (TLObject tLObject2 : linkedHashMap.values()) {
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    if (hashSet.contains(Long.valueOf(user.id))) {
                        arrayList6.add(user);
                    }
                }
            }
            fo0 fo0Var3 = this.l2;
            if (fo0Var3 != null) {
                fo0Var3.c.h1.E(0);
                dp0 dp0Var3 = fo0Var3.a;
                ArrayList arrayList7 = dp0Var3.U1;
                arrayList7.clear();
                arrayList7.addAll(arrayList6);
                if (arrayList6.isEmpty()) {
                    int i2 = so0.w;
                    dp0Var3.Z1 = 0;
                } else {
                    int i3 = so0.w;
                    dp0Var3.Z1 = 1;
                }
                dp0Var3.e2 = 0;
                dp0Var3.a1(false, true);
                dp0Var3.Z0(true);
                dp0Var3.R0();
            }
        }
    }

    public final void Z0(boolean z) {
        ce9 ce9Var = this.j1;
        if (z) {
            n96 n96Var = new n96(getContext(), 2, 0.6f);
            n96Var.a = 1;
            n96Var.p = ul.M(38.0f);
            ce9Var.getLayoutManager().v0(n96Var);
            return;
        }
        ce9Var.z0(0);
    }

    public final void a1() {
        String M0;
        byte b = this.i2;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    M0 = "";
                } else {
                    M0 = fg6.G((int) ro0.i(), "BoostingSelectUpToWarningCountriesPlural", new Object[0]);
                }
            } else {
                M0 = fg6.G((int) ro0.g(), "BoostingSelectUpToWarningChannelsGroupsPlural", new Object[0]);
            }
        } else {
            M0 = fg6.M0(2131753258, null);
        }
        fo0 fo0Var = this.l2;
        if (fo0Var != null) {
            new h41(fo0Var.c.c, fo0Var.b).Q(2131623982, 36, M0).k(true);
        }
    }

    public final void b1(boolean z) {
        String M0;
        g61 g61Var = this.O1;
        boolean z2 = false;
        g61Var.setShowZero(false);
        byte b = this.i2;
        if (b != 1) {
            if (b != 2 && b != 3) {
                M0 = "";
            } else {
                M0 = fg6.M0(2131745619, null);
            }
        } else {
            M0 = fg6.M0(2131753275, null);
        }
        g61Var.i(M0, z, true);
        HashSet hashSet = this.V1;
        g61Var.c(hashSet.size(), z);
        if (hashSet.size() > 0) {
            z2 = true;
        }
        g61Var.setEnabled(z2);
    }

    public final void c1(boolean z, boolean z2) {
        int i;
        q9a q9aVar;
        ArrayList arrayList = this.T1;
        arrayList.clear();
        ArrayList arrayList2 = this.U1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        if (this.i2 == 1) {
            String M0 = fg6.M0(2131749316, null);
            p9a p9aVar = new p9a(9, false);
            p9aVar.h = (byte) 1;
            p9aVar.i = 2131231880;
            p9aVar.f = M0;
            arrayList2.add(p9aVar);
        }
        p9a p9aVar2 = new p9a(10, false);
        w95 w95Var = this.Q1;
        p9aVar2.p = w95Var;
        arrayList2.add(p9aVar2);
        byte b = this.i2;
        HashSet hashSet = this.V1;
        if (b == 3) {
            ArrayList arrayList3 = this.a2;
            int size = arrayList3.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                String str = (String) obj;
                ArrayList arrayList4 = new ArrayList();
                for (TLRPC.TL_help_country tL_help_country : (List) this.Z1.get(str)) {
                    if (TextUtils.isEmpty(this.e2) || W0(tL_help_country, ul.K3(this.e2).toLowerCase())) {
                        i += ul.M(44.0f);
                        boolean contains = hashSet.contains(Long.valueOf(tL_help_country.default_name.hashCode()));
                        p9a p9aVar3 = new p9a(6, true);
                        p9aVar3.e = tL_help_country;
                        p9aVar3.j = contains;
                        arrayList4.add(p9aVar3);
                        arrayList3 = arrayList3;
                    }
                }
                ArrayList arrayList5 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    String upperCase = str.toUpperCase();
                    p9a p9aVar4 = new p9a(7, false);
                    p9aVar4.f = upperCase;
                    arrayList2.add(p9aVar4);
                    arrayList2.addAll(arrayList4);
                    i = ul.M(32.0f) + i;
                }
                arrayList3 = arrayList5;
            }
        } else {
            i = 0;
        }
        ArrayList arrayList6 = this.X1;
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            i3++;
            TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
            i += ul.M(56.0f);
            boolean contains2 = hashSet.contains(Long.valueOf(ai3.m(inputPeer)));
            p9a p9aVar5 = new p9a(3, true);
            p9aVar5.d = inputPeer;
            p9aVar5.c = null;
            p9aVar5.j = contains2;
            arrayList2.add(p9aVar5);
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new p9a(5, false));
            i += ul.M(150.0f);
        }
        int max = Math.max(0, ((int) (ul.q.y * 0.6f)) - i);
        p9a p9aVar6 = new p9a(-1, false);
        p9aVar6.k = max;
        arrayList2.add(p9aVar6);
        if (hashSet.size() > 0 && this.i2 != 3) {
            w95Var.a(fg6.M0(2131743227, null), new s9a(this, (byte) 0));
        } else if (z) {
            w95Var.setRightText(null);
        } else {
            gj gjVar = w95Var.b;
            gjVar.c(null, false, true);
            gjVar.setOnClickListener(null);
            gjVar.setVisibility(0);
        }
        if (z2 && (q9aVar = this.f2) != null) {
            if (z) {
                q9aVar.E(arrayList, arrayList2);
            } else {
                q9aVar.f();
            }
        }
    }

    public final void d1(boolean z, boolean z2) {
        c1(z, z2);
        int i = 0;
        while (true) {
            ce9 ce9Var = this.j1;
            if (i < ce9Var.getChildCount()) {
                View childAt = ce9Var.getChildAt(i);
                if (childAt instanceof haa) {
                    int S = RecyclerView.S(childAt) - 1;
                    if (S >= 0) {
                        ArrayList arrayList = this.U1;
                        if (S < arrayList.size()) {
                            haa haaVar = (haa) childAt;
                            haaVar.c(((p9a) arrayList.get(S)).j, z);
                            haaVar.i(z, 1.0f);
                        }
                    }
                    i++;
                }
                if (childAt instanceof y9a) {
                    y9a y9aVar = (y9a) childAt;
                    y9aVar.c(this.V1.contains(Long.valueOf(y9aVar.getCountry().default_name.hashCode())), true);
                }
                i++;
            } else {
                b1(z);
                return;
            }
        }
    }

    @Override
    public final void dismiss() {
        co0 co0Var = this.j2;
        if (co0Var != null) {
            co0Var.run();
        }
    }

    public final void e1() {
        String str;
        String H;
        byte b = this.i2;
        w95 w95Var = this.Q1;
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    H = "";
                } else {
                    H = fg6.G((int) ro0.i(), "BoostingSelectUpToCountriesPlural", new Object[0]);
                    w95Var.setLayerHeight(1);
                }
            } else {
                H = fg6.G((int) ro0.g(), "BoostingSelectUpToGroupChannelPlural", new Object[0]);
                w95Var.setLayerHeight(32);
            }
        } else {
            TLRPC.Chat chat = this.h2;
            if (se2.V(chat)) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            H = fg6.H(',', str, Math.max(0, this.f2.F(chat) - 1));
            w95Var.setLayerHeight(32);
        }
        w95Var.setText(H);
    }
}

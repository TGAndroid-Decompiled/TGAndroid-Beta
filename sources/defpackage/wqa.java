package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wqa extends gf9 {
    public int F;
    public final kra H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public bd9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final jea G = new jea(this, (byte) 11);

    public wqa(kra kraVar, Context context) {
        this.H = kraVar;
        this.c = context;
        this.d = kraVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    public final void E(bd9 bd9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            bd9 bd9Var2 = this.y;
            if (bd9Var2 == null) {
                if (bd9Var == null) {
                    return;
                }
            } else if (bd9Var2.equals(bd9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = bd9Var;
        int i = this.E;
        int i2 = this.d;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.E, true);
            this.E = -1;
        }
        this.n.clear();
        this.h.clear();
        this.f.clear();
        int i3 = 0;
        this.w = 0;
        this.s = false;
        this.r = true;
        ArrayList arrayList = this.e;
        arrayList.clear();
        if (this.y == null) {
            k1a F1 = xi7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String L3 = bm.L3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    j1a j1aVar = (j1a) arrayList2.get(i5);
                    long j2 = j1aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = kh6.M0(2131754237, null);
                    } else if (j2 == njc.h(i4).e()) {
                        str2 = kh6.M0(2131748038, null);
                        str3 = kh6.M0(2131745565, null);
                    } else if (j1aVar.a >= 0) {
                        str2 = bkc.r(xi7.s1(i4).X1(Long.valueOf(j1aVar.a)));
                    } else {
                        TLRPC.Chat M0 = xi7.s1(i4).M0(Long.valueOf(-j1aVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String L32 = bm.L3(str2.toLowerCase());
                        if (!L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                            if (str3 != null) {
                                String L33 = bm.L3(str3.toLowerCase());
                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                    arrayList3.add(j1aVar);
                                }
                            }
                        } else {
                            arrayList3.add(j1aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            eqa[] eqaVarArr = this.H.n0;
            if (i3 >= eqaVarArr.length) {
                break;
            }
            eqa eqaVar = eqaVarArr[i3];
            if (eqaVar.F == 11) {
                eqaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        jea jeaVar = this.G;
        bm.r(jeaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        bm.g3(jeaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = xi7.s1(i).j1(njc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        bd9 bd9Var = this.y;
        if (bd9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(bd9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((pa7) k10.g(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        qz8 qz8Var = new qz8(this, i2, tL_messages_search, (byte) 12);
        if (this.y != null) {
            ml7 a0 = ml7.a0(i);
            a0.a.b(new zk7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new q75(this, qz8Var, (byte) 2)));
            return;
        }
        qz8Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        eqa[] eqaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            pa7 pa7Var = (pa7) arrayList3.get(i);
            if (pa7Var != null && !hashSet.contains(Integer.valueOf(pa7Var.f1()))) {
                hashSet.add(Integer.valueOf(pa7Var.f1()));
                arrayList2.add(pa7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            pa7 pa7Var2 = (pa7) arrayList.get(i2);
            if (pa7Var2 != null && !hashSet.contains(Integer.valueOf(pa7Var2.f1()))) {
                hashSet.add(Integer.valueOf(pa7Var2.f1()));
                arrayList2.add(pa7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < eqaVarArr.length; i3++) {
                if (eqaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    dya dyaVar = eqaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = kh6.M0(2131747834, null);
                        bd9 bd9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = eqaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(bd9Var.f)) {
                            charSequence = bd9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new bn(bd9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = bm.J2(M0, charSequence, "%s");
                    } else {
                        a0 = kh6.a0(null, null, 2131747836, this.x);
                    }
                    dyaVar.setText(a0);
                    eqaVarArr[i3].w.f.setVisibility(8);
                    eqaVarArr[i3].w.e(false, true);
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final long c(int i) {
        int hash;
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                hash = Objects.hash(1, Long.valueOf(((j1a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((pa7) arrayList2.get(i)).Q1()), Integer.valueOf(((pa7) arrayList2.get(i)).f1()));
                }
            }
            return hash;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 23;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = ig9Var.a;
            if (view instanceof yh3) {
                yh3 yh3Var = (yh3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                yh3Var.s2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    j1a j1aVar = (j1a) arrayList.get(i);
                    yh3Var.d0(j1aVar.a, j1aVar.d, j1aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    pa7 pa7Var = (pa7) arrayList2.get(size);
                    yh3Var.d0(pa7Var.Q1(), pa7Var, pa7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.H;
        tn3 tn3Var = new tn3(null, this.c, true, kraVar.y1.getCurrentAccount(), kraVar.I1);
        tn3Var.setDialogCellDelegate(kraVar);
        tn3Var.r0 = true;
        lxb.h(nwb.d6, kraVar.I1, tn3Var);
        return new ig9(tn3Var);
    }
}

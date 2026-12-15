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
public final class zra extends zf9 {
    public int F;
    public final nsa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public ud9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final wea G = new wea(this, (byte) 12);

    public zra(nsa nsaVar, Context context) {
        this.H = nsaVar;
        this.c = context;
        this.d = nsaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    public final void E(ud9 ud9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            ud9 ud9Var2 = this.y;
            if (ud9Var2 == null) {
                if (ud9Var == null) {
                    return;
                }
            } else if (ud9Var2.equals(ud9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = ud9Var;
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
            h2a F1 = ij7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String L3 = bm.L3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    g2a g2aVar = (g2a) arrayList2.get(i5);
                    long j2 = g2aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = fi6.M0(2131754237, null);
                    } else if (j2 == wkc.h(i4).e()) {
                        str2 = fi6.M0(2131748014, null);
                        str3 = fi6.M0(2131745541, null);
                    } else if (g2aVar.a >= 0) {
                        str2 = klc.r(ij7.s1(i4).X1(Long.valueOf(g2aVar.a)));
                    } else {
                        TLRPC.Chat M0 = ij7.s1(i4).M0(Long.valueOf(-g2aVar.a));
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
                                    arrayList3.add(g2aVar);
                                }
                            }
                        } else {
                            arrayList3.add(g2aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            gra[] graVarArr = this.H.n0;
            if (i3 >= graVarArr.length) {
                break;
            }
            gra graVar = graVarArr[i3];
            if (graVar.F == 11) {
                graVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        wea weaVar = this.G;
        bm.r(weaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        bm.g3(weaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = ij7.s1(i).j1(wkc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        ud9 ud9Var = this.y;
        if (ud9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(ud9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((xa7) o40.h(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        i09 i09Var = new i09(this, i2, tL_messages_search, (byte) 12);
        if (this.y != null) {
            wl7 a0 = wl7.a0(i);
            a0.a.b(new il7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new f85(this, i09Var, (byte) 2)));
            return;
        }
        i09Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        gra[] graVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList3.get(i);
            if (xa7Var != null && !hashSet.contains(Integer.valueOf(xa7Var.f1()))) {
                hashSet.add(Integer.valueOf(xa7Var.f1()));
                arrayList2.add(xa7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            xa7 xa7Var2 = (xa7) arrayList.get(i2);
            if (xa7Var2 != null && !hashSet.contains(Integer.valueOf(xa7Var2.f1()))) {
                hashSet.add(Integer.valueOf(xa7Var2.f1()));
                arrayList2.add(xa7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < graVarArr.length; i3++) {
                if (graVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    hza hzaVar = graVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = fi6.M0(2131747810, null);
                        ud9 ud9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = graVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(ud9Var.f)) {
                            charSequence = ud9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new bn(ud9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = bm.J2(M0, charSequence, "%s");
                    } else {
                        a0 = fi6.a0(null, null, 2131747812, this.x);
                    }
                    hzaVar.setText(a0);
                    graVarArr[i3].w.f.setVisibility(8);
                    graVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((g2a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((xa7) arrayList2.get(i)).Q1()), Integer.valueOf(((xa7) arrayList2.get(i)).f1()));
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
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = bh9Var.a;
            if (view instanceof ji3) {
                ji3 ji3Var = (ji3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                ji3Var.s2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    g2a g2aVar = (g2a) arrayList.get(i);
                    ji3Var.d0(g2aVar.a, g2aVar.d, g2aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    xa7 xa7Var = (xa7) arrayList2.get(size);
                    ji3Var.d0(xa7Var.Q1(), xa7Var, xa7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.H;
        fo3 fo3Var = new fo3(null, this.c, true, nsaVar.y1.getCurrentAccount(), nsaVar.I1);
        fo3Var.setDialogCellDelegate(nsaVar);
        fo3Var.r0 = true;
        xyb.h(vxb.X5, nsaVar.I1, fo3Var);
        return new bh9(fo3Var);
    }
}

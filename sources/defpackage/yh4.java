package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class yh4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public rh4 M;
    public sh4 N;
    public vh4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public wj5 V;
    public boolean W;
    public f84 X;
    public int Y;
    public int Z;
    public pv a;
    public int a0;
    public f81 b;
    public soa c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final mf7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public yh4(mf7 mf7Var, ArrayList arrayList) {
        super(null);
        mf7 mf7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = mf7Var;
        if (mf7Var == null) {
            mf7 mf7Var3 = new mf7();
            this.r = mf7Var3;
            mf7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                mf7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                mf7Var2.a++;
            }
            mf7Var2.b = "";
            mf7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(pm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = z77.Q5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        en.r(this.currentAccount, z);
        mf7 mf7Var4 = this.r;
        this.H = mf7Var4.g;
        this.I = mf7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void C0(mf7 mf7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (mf7Var.g != i || z4) {
            mf7Var.e = -1;
            if (z5) {
                mf7Var.d = -1;
            }
        }
        mf7Var.g = i;
        mf7Var.b = str;
        mf7Var.c = arrayList;
        mf7Var.m = i2;
        mf7Var.i = arrayList3;
        mf7Var.h = arrayList2;
        mf7Var.n = z;
        if (z2) {
            gg7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((mf7) messagesController.L0.get(i4)).f);
                }
                mf7Var.f = i3 - 1;
                boolean d = ((mf7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, mf7Var);
                } else {
                    arrayList5.add(0, mf7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((mf7) messagesController.L0.get(i6)).f);
                }
                mf7Var.f = i5 + 1;
                messagesController.L0.add(mf7Var);
            }
            messagesController.O0.put(mf7Var.a, mf7Var);
            int i7 = mf7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.P4();
            }
            if (hashSet.contains(0)) {
                messagesController.m5(null);
            }
            if (messagesController.L0.size() == 1 && oia.m(messagesController.currentAccount) != 5) {
                oia.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", oia.n1).apply();
            }
            messagesController.t3();
        } else {
            eVar.getMessagesController().K3(mf7Var);
        }
        wi7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new pv6(messagesStorage, mf7Var, z3, (byte) 5));
        if (z3) {
            ege egeVar = new ege();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = zo6.h(((mf7) V0.get(i8)).a, i8, 1, egeVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(egeVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void E0(jxb jxbVar, e eVar, j41 j41Var) {
        if (jxbVar != null && !TextUtils.isEmpty(jxbVar.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(jxbVar.text)) {
                new z76(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(jxbVar.text)) {
                loa.v(null, 2131750571, j41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(jxbVar.text)) {
                loa.v(null, 2131750570, j41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(jxbVar.text)) {
                new z76(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(jxbVar.text)) {
                new z76(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(jxbVar.text)) {
                new z76(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(jxbVar.text)) {
                loa.v(null, 2131747745, j41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(jxbVar.text)) {
                new z76(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(jxbVar.text)) {
                new z76(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                loa.v(null, 2131743292, j41Var, null);
            }
        }
    }

    public static void H0(final mf7 mf7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        bf bfVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            bf bfVar2 = new bf(3, null, eVar.getParentActivity());
            bfVar2.m0 = false;
            bfVar2.show();
            bfVar = bfVar2;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = mf7Var.a;
        rub rubVar = new rub();
        tLMethod.filter = rubVar;
        int i5 = gg7.A5;
        rubVar.contacts = (i & 1) != 0;
        rubVar.non_contacts = (i & 2) != 0;
        rubVar.groups = (i & 4) != 0;
        rubVar.broadcasts = (i & 8) != 0;
        rubVar.bots = (i & 16) != 0;
        rubVar.exclude_muted = (i & 32) != 0;
        rubVar.exclude_read = (i & 64) != 0;
        rubVar.exclude_archived = (i & 128) != 0;
        rubVar.id = mf7Var.a;
        rubVar.title = new TLRPC.TL_textWithEntities();
        rub rubVar2 = tLMethod.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = rubVar2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        rubVar2.title_noanimate = z;
        int i6 = rubVar2.flags;
        if (i2 < 0) {
            rubVar2.flags = i6 & (-134217729);
            rubVar2.color = 0;
        } else {
            rubVar2.flags = i6 | 134217728;
            rubVar2.color = i2;
        }
        gg7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!nth.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new bh4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            rub rubVar3 = tLMethod.filter;
            if (i8 == 0) {
                arrayList4 = rubVar3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = rubVar3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = rubVar3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                bf bfVar3 = bfVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !nth.B(longValue)) {
                    if (longValue > 0) {
                        s8d b2 = messagesController.b2(l);
                        if (b2 != null) {
                            ?? tLObject = new TLObject();
                            tLObject.user_id = longValue;
                            tLObject.access_hash = b2.access_hash;
                            arrayList4.add(tLObject);
                        }
                    } else {
                        long j = -longValue;
                        iqb O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (gd2.T(O0)) {
                                ?? tLObject2 = new TLObject();
                                tLObject2.channel_id = j;
                                tLObject2.access_hash = O0.access_hash;
                                arrayList4.add(tLObject2);
                            } else {
                                ?? tLObject3 = new TLObject();
                                tLObject3.chat_id = j;
                                arrayList4.add(tLObject3);
                            }
                        }
                    }
                }
                i4++;
                bfVar = bfVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final bf bfVar4 = bfVar;
        eVar.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject4, jxb jxbVar) {
                final boolean z7 = z6;
                final bf bfVar5 = bfVar4;
                final mf7 mf7Var2 = mf7Var;
                final int i10 = i;
                final String str2 = str;
                final ArrayList arrayList8 = arrayList;
                final boolean z8 = z;
                final int i11 = i2;
                final ArrayList arrayList9 = arrayList2;
                final ArrayList arrayList10 = arrayList3;
                final boolean z9 = z2;
                final boolean z10 = z3;
                final boolean z11 = z4;
                final boolean z12 = z5;
                final e eVar2 = eVar;
                final Runnable runnable2 = runnable;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            bf bfVar6 = bfVar5;
                            if (bfVar6 != null) {
                                try {
                                    bfVar6.dismiss();
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                            }
                            yh4.C0(mf7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        } else if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        C0(mf7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = c50.e(context, 2131232284);
                    e.setBounds(0, -pm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - pm.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = c50.e(context, 2131232282);
                    Drawable e3 = c50.e(context, 2131232283);
                    int v0 = ave.v0(null, ave.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.Bi, false), mode));
                    in2 in2Var = new in2(e2, e3);
                    in2Var.setBounds(0, 0, in2Var.getIntrinsicWidth(), in2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(in2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean q0(iqb iqbVar) {
        if (!gd2.y(3, iqbVar)) {
            if (!gd2.t0(iqbVar) || iqbVar.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean u0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            pn[] pnVarArr = (pn[]) spanned.getSpans(0, spanned.length(), pn.class);
            if (pnVarArr != null && pnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(int i, boolean z) {
        mf7 mf7Var;
        if (!this.W && (mf7Var = this.r) != null && mf7Var.c() && mf7Var.e()) {
            this.W = true;
            this.X = new f84(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.X.run();
                this.X = null;
            }
        }
    }

    public final void B0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int size;
        int i;
        if (arrayList != null) {
            i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!arrayList2.contains(arrayList.get(i2))) {
                    i++;
                }
            }
            size = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (!arrayList.contains(arrayList2.get(i3))) {
                    size++;
                }
            }
        } else {
            size = arrayList2.size();
            i = 0;
        }
        if (z) {
            if (size > 0 && size > i) {
                A0(size, true);
            } else if (i > 0) {
                A0(i, false);
            }
        } else if (size > 0) {
            A0(size, false);
        }
    }

    public final void D0() {
        wj5 wj5Var = this.V;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.V = null;
        }
        F0(new fh4(this, (byte) 0), true);
    }

    public final void F0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new hh4(this, runnable, (byte) 1));
    }

    public final void I0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.J;
        } else {
            arrayList = this.K;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, arrayList, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new y51(this, z, (byte) 6);
        presentFragment(usersSelectActivity);
    }

    public final void J0(th4 th4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = rf6.M0(2131750630, null);
            if (obj instanceof String) {
                bfVar.X = rf6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof s8d) {
                bfVar.X = rf6.a0(null, null, 2131750629, charSequence);
            } else {
                bfVar.X = rf6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            bfVar.V = rf6.M0(2131750635, null);
            if (obj instanceof String) {
                bfVar.X = rf6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof s8d) {
                bfVar.X = rf6.a0(null, null, 2131750634, charSequence);
            } else {
                bfVar.X = rf6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131744273, null), new li(this, th4Var, z, (byte) 8));
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
        }
    }

    public final void K0() {
        String str;
        int i;
        String M0;
        int size;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = this.S;
        arrayList3.clear();
        ArrayList arrayList4 = this.T;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M02 = rf6.M0(2131750656, null);
        if (u0(this.x)) {
            if (this.y) {
                i2 = 2131750658;
            } else {
                i2 = 2131750657;
            }
            str = rf6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final yh4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yh4 yh4Var = this.b;
                switch (b) {
                    case 0:
                        yh4Var.x0();
                        return;
                    case 1:
                        yh4Var.I0(true);
                        return;
                    case 2:
                        yh4Var.e = true;
                        yh4Var.K0();
                        return;
                    case 3:
                        yh4Var.I0(false);
                        return;
                    case 4:
                        yh4Var.f = true;
                        yh4Var.K0();
                        return;
                    default:
                        mf7 mf7Var = yh4Var.r;
                        if (mf7Var != null && mf7Var.c()) {
                            vp4.X0(yh4Var, mf7Var.a, new eh4(yh4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh4Var.getParentActivity());
                        String M03 = rf6.M0(2131750713, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M03;
                        bfVar.X = rf6.M0(2131750712, null);
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder.j(rf6.M0(2131751521, null), new ah4(yh4Var, (byte) 2));
                        yh4Var.showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? naVar = new na(11, false);
        naVar.d = M02;
        naVar.e = str;
        naVar.c = onClickListener;
        arrayList4.add(naVar);
        this.d = arrayList4.size();
        arrayList4.add(new na(2, false));
        arrayList4.add(th4.d(null));
        String M03 = rf6.M0(2131750696, null);
        ?? naVar2 = new na(0, false);
        naVar2.d = M03;
        arrayList4.add(naVar2);
        th4 b = th4.b(2131232036, rf6.M0(2131750736, null), false);
        b.c = new View.OnClickListener(this) {
            public final yh4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                yh4 yh4Var = this.b;
                switch (b2) {
                    case 0:
                        yh4Var.x0();
                        return;
                    case 1:
                        yh4Var.I0(true);
                        return;
                    case 2:
                        yh4Var.e = true;
                        yh4Var.K0();
                        return;
                    case 3:
                        yh4Var.I0(false);
                        return;
                    case 4:
                        yh4Var.f = true;
                        yh4Var.K0();
                        return;
                    default:
                        mf7 mf7Var = yh4Var.r;
                        if (mf7Var != null && mf7Var.c()) {
                            vp4.X0(yh4Var, mf7Var.a, new eh4(yh4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh4Var.getParentActivity());
                        String M032 = rf6.M0(2131750713, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M032;
                        bfVar.X = rf6.M0(2131750712, null);
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder.j(rf6.M0(2131751521, null), new ah4(yh4Var, (byte) 2));
                        yh4Var.showDialog(bfVar);
                        TextView textView = (TextView) bfVar.d(-1);
                        if (textView != null) {
                            bwe.X(textView, ave.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.H;
        int i4 = gg7.A5;
        if ((i3 & 1) != 0) {
            arrayList4.add(th4.c(1, rf6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(th4.c(2, rf6.M0(2131750641, null), "non_contacts", true));
        }
        if ((this.H & 4) != 0) {
            arrayList4.add(th4.c(4, rf6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(th4.c(8, rf6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(th4.c(16, rf6.M0(2131750724, null), "bots", true));
        }
        int i5 = 5;
        if (!this.J.isEmpty()) {
            if (!this.e && this.J.size() >= 8) {
                size2 = Math.min(5, this.J.size());
            } else {
                size2 = this.J.size();
            }
            int i6 = 0;
            while (true) {
                arrayList2 = this.J;
                if (i6 >= size2) {
                    break;
                }
                int i7 = i5;
                long longValue = ((Long) arrayList2.get(i6)).longValue();
                ?? naVar3 = new na(1, false);
                naVar3.g = true;
                naVar3.h = longValue;
                arrayList4.add(naVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                th4 b2 = th4.b(2131230875, rf6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final yh4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        yh4 yh4Var = this.b;
                        switch (b22) {
                            case 0:
                                yh4Var.x0();
                                return;
                            case 1:
                                yh4Var.I0(true);
                                return;
                            case 2:
                                yh4Var.e = true;
                                yh4Var.K0();
                                return;
                            case 3:
                                yh4Var.I0(false);
                                return;
                            case 4:
                                yh4Var.f = true;
                                yh4Var.K0();
                                return;
                            default:
                                mf7 mf7Var = yh4Var.r;
                                if (mf7Var != null && mf7Var.c()) {
                                    vp4.X0(yh4Var, mf7Var.a, new eh4(yh4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh4Var.getParentActivity());
                                String M032 = rf6.M0(2131750713, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M032;
                                bfVar.X = rf6.M0(2131750712, null);
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new ah4(yh4Var, (byte) 2));
                                yh4Var.showDialog(bfVar);
                                TextView textView = (TextView) bfVar.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                };
                arrayList4.add(b2);
            }
        } else {
            i = 5;
        }
        arrayList4.add(th4.d(rf6.M0(2131750695, null)));
        mf7 mf7Var = this.r;
        if (!mf7Var.c()) {
            String M04 = rf6.M0(2131750701, null);
            ?? naVar4 = new na(0, false);
            naVar4.d = M04;
            arrayList4.add(naVar4);
            th4 b3 = th4.b(2131232036, rf6.M0(2131750638, null), false);
            b3.c = new View.OnClickListener(this) {
                public final yh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    yh4 yh4Var = this.b;
                    switch (b22) {
                        case 0:
                            yh4Var.x0();
                            return;
                        case 1:
                            yh4Var.I0(true);
                            return;
                        case 2:
                            yh4Var.e = true;
                            yh4Var.K0();
                            return;
                        case 3:
                            yh4Var.I0(false);
                            return;
                        case 4:
                            yh4Var.f = true;
                            yh4Var.K0();
                            return;
                        default:
                            mf7 mf7Var2 = yh4Var.r;
                            if (mf7Var2 != null && mf7Var2.c()) {
                                vp4.X0(yh4Var, mf7Var2.a, new eh4(yh4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh4Var.getParentActivity());
                            String M032 = rf6.M0(2131750713, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M032;
                            bfVar.X = rf6.M0(2131750712, null);
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.j(rf6.M0(2131751521, null), new ah4(yh4Var, (byte) 2));
                            yh4Var.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.H;
            int i9 = gg7.A5;
            if ((i8 & 32) != 0) {
                arrayList4.add(th4.c(32, rf6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(th4.c(64, rf6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(th4.c(128, rf6.M0(2131750727, null), "archived", false));
            }
            if (!this.K.isEmpty()) {
                if (!this.f && this.K.size() >= 8) {
                    size = Math.min(i, this.K.size());
                } else {
                    size = this.K.size();
                }
                int i10 = 0;
                while (true) {
                    arrayList = this.K;
                    if (i10 >= size) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i10)).longValue();
                    ?? naVar5 = new na(1, false);
                    naVar5.g = false;
                    naVar5.h = longValue2;
                    arrayList4.add(naVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    th4 b4 = th4.b(2131230875, rf6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final yh4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            yh4 yh4Var = this.b;
                            switch (b22) {
                                case 0:
                                    yh4Var.x0();
                                    return;
                                case 1:
                                    yh4Var.I0(true);
                                    return;
                                case 2:
                                    yh4Var.e = true;
                                    yh4Var.K0();
                                    return;
                                case 3:
                                    yh4Var.I0(false);
                                    return;
                                case 4:
                                    yh4Var.f = true;
                                    yh4Var.K0();
                                    return;
                                default:
                                    mf7 mf7Var2 = yh4Var.r;
                                    if (mf7Var2 != null && mf7Var2.c()) {
                                        vp4.X0(yh4Var, mf7Var2.a, new eh4(yh4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh4Var.getParentActivity());
                                    String M032 = rf6.M0(2131750713, null);
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.V = M032;
                                    bfVar.X = rf6.M0(2131750712, null);
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(rf6.M0(2131751521, null), new ah4(yh4Var, (byte) 2));
                                    yh4Var.showDialog(bfVar);
                                    TextView textView = (TextView) bfVar.d(-1);
                                    if (textView != null) {
                                        bwe.X(textView, ave.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(th4.d(rf6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new na(9, false));
            arrayList4.add(new na(10, false));
            arrayList4.add(th4.d(rf6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = rf6.M0(2131750626, null);
            ?? naVar6 = new na(0, false);
            naVar6.d = M05;
            naVar6.f = true;
            arrayList4.add(naVar6);
            arrayList4.add(th4.b(2131232045, rf6.M0(2131750625, null), false));
            arrayList4.add(th4.d(rf6.M0(2131750666, null)));
        } else {
            String M06 = rf6.M0(2131750668, null);
            ?? naVar7 = new na(0, false);
            naVar7.d = M06;
            naVar7.f = true;
            arrayList4.add(naVar7);
            arrayList4.add(new na(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? naVar8 = new na(7, false);
                naVar8.m = (oxb) arrayList5.get(i11);
                arrayList4.add(naVar8);
            }
            if (mf7Var.c()) {
                M0 = rf6.M0(2131750666, null);
            } else {
                M0 = rf6.M0(2131750667, null);
            }
            arrayList4.add(th4.d(M0));
        }
        if (!this.s) {
            th4 b5 = th4.b(0, rf6.M0(2131750713, null), true);
            b5.c = new View.OnClickListener(this) {
                public final yh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    yh4 yh4Var = this.b;
                    switch (b22) {
                        case 0:
                            yh4Var.x0();
                            return;
                        case 1:
                            yh4Var.I0(true);
                            return;
                        case 2:
                            yh4Var.e = true;
                            yh4Var.K0();
                            return;
                        case 3:
                            yh4Var.I0(false);
                            return;
                        case 4:
                            yh4Var.f = true;
                            yh4Var.K0();
                            return;
                        default:
                            mf7 mf7Var2 = yh4Var.r;
                            if (mf7Var2 != null && mf7Var2.c()) {
                                vp4.X0(yh4Var, mf7Var2.a, new eh4(yh4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh4Var.getParentActivity());
                            String M032 = rf6.M0(2131750713, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M032;
                            bfVar.X = rf6.M0(2131750712, null);
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder.j(rf6.M0(2131751521, null), new ah4(yh4Var, (byte) 2));
                            yh4Var.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(th4.d(null));
        }
        f81 f81Var = this.b;
        if (f81Var != null) {
            f81Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.Rl, false);
                if (v0 != this.Z || v02 != this.a0) {
                    this.Z = v0;
                    this.a0 = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            pv pvVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = pvVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = pvVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = pvVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.a.getChildAt(i2);
                            } else {
                                pv pvVar2 = this.a;
                                if (i == 1) {
                                    R = pvVar2.Z(i2);
                                } else if (i == 2) {
                                    R = pvVar2.S(i2);
                                } else {
                                    R = pvVar2.R(i2);
                                }
                            }
                            if (R instanceof whf) {
                                whf whfVar = (whf) R;
                                whfVar.e0 = true;
                                whfVar.U = v0;
                                whfVar.V = v02;
                                if (i != 0) {
                                    ((whf) R).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.di));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return r0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.s;
        poa poaVar = this.simpleActionBar;
        mf7 mf7Var = this.r;
        if (z) {
            poaVar.setTitle(rf6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = poaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(z77.Q5(wx3.m(mf7Var.b, titleFontMetricsInt, false, null, 0), mf7Var.c, titleFontMetricsInt, false));
            poa poaVar2 = this.simpleActionBar;
            if (poaVar2 != null) {
                int i3 = 26;
                if (poaVar2.getTitleTextView() != null) {
                    kpa titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    kpa titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 17));
        poa poaVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751676;
        } else {
            i2 = 2131745475;
        }
        this.c = poaVar3.D(1, rf6.M0(i2, null), null, null);
        ca1 ca1Var = new ca1((byte) 2, context, this);
        this.fragmentView = ca1Var;
        pv pvVar = new pv((byte) 17, context, this);
        this.a = pvVar;
        pvVar.z1();
        this.a.setLayoutManager(new l86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ca1Var.addView(this.a, g2i.c(-1.0f, -1));
        pv pvVar2 = this.a;
        f81 f81Var = new f81(this, context, (byte) 1);
        this.b = f81Var;
        pvVar2.setAdapter(f81Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new ah4(this, (byte) 1));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.a.setItemAnimator(ad3Var);
        this.a.setOnScrollListener(new qo2(this, (byte) 12));
        s0(false);
        if (!this.R && mf7Var != null && mf7Var.c()) {
            this.R = true;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.chatlist = tLObject;
            tLObject.filter_id = mf7Var.a;
            this.Q = getConnectionsManager().sendRequest(tLMethod, new gh4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 4);
        arrayList.add(new dwe(this.a, 16, new Class[]{xi5.class, rre.class, whf.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.j7));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.k6));
        arrayList.add(new dwe(this.a, 262144, new Class[]{rre.class}, new String[]{"ImageView"}, (Drawable[]) null, (cwe) null, ave.H6));
        arrayList.add(new dwe(this.a, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        lv3 lv3Var;
        vh4 vh4Var = this.O;
        if (vh4Var != null && (lv3Var = vh4Var.b) != null && lv3Var.e) {
            if (z) {
                lv3Var.m(true);
                return false;
            }
            return false;
        }
        return r0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        K0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Q != 0) {
            getConnectionsManager().cancelRequest(this.Q, true);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        vh4 vh4Var;
        View view = this.fragmentView;
        if (view != null && (vh4Var = this.O) != null && vh4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        K0();
        f84 f84Var = this.X;
        if (f84Var != null) {
            f84Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        lv3 lv3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                vh4 vh4Var = this.O;
                if (vh4Var != null && (lv3Var = vh4Var.b) != null && lv3Var.getEditText() != null && (themedColor = getThemedColor(ave.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public final boolean r0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                bf bfVar = alertDialog$Builder.a;
                if (z2) {
                    bfVar.V = rf6.M0(2131750706, null);
                    bfVar.X = rf6.M0(2131750708, null);
                    alertDialog$Builder.j(rf6.M0(2131750707, null), new ah4(this, (byte) 0));
                } else {
                    bfVar.V = rf6.M0(2131750705, null);
                    bfVar.X = rf6.M0(2131750709, null);
                    alertDialog$Builder.j(rf6.M0(2131754169, null), new ah4(this, (byte) 3));
                }
                alertDialog$Builder.g(rf6.M0(2131747112, null), new ah4(this, (byte) 4));
                showDialog(bfVar);
            }
            return false;
        }
        return true;
    }

    public final void s0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.H & gg7.B5) == 0 && this.J.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                mf7 mf7Var = this.r;
                if (mf7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (mf7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (mf7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(mf7Var.h);
                    Collections.sort(this.J);
                    if (!mf7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(mf7Var.i);
                    Collections.sort(this.K);
                    if (!mf7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (mf7Var.n == (!this.y) && TextUtils.equals(mf7Var.b, this.x) && mf7Var.g == this.H) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void t0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = gg7.B5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = rf6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = rf6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = rf6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = rf6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = rf6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = rf6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = rf6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                rh4 rh4Var = this.M;
                if (rh4Var != null) {
                    rh4Var.e(pn.cloneSpans(str, -1, rh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                rc9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        qs2 qs2Var;
        gg7 messagesController = getMessagesController();
        mf7 mf7Var = this.r;
        messagesController.D5(mf7Var);
        ArrayList<h4c> arrayList = new ArrayList<>();
        for (int i = 0; i < mf7Var.h.size(); i++) {
            long longValue = ((Long) mf7Var.h.get(i)).longValue();
            if (longValue < 0 && q0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (getUserConfig().p()) {
            qs2Var = getMessagesController().r4.u1;
        } else {
            qs2Var = getMessagesController().r4.t1;
        }
        if (arrayList.size() > qs2Var.f()) {
            showDialog(new z76(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            f4e f4eVar = new f4e();
            ?? tLObject = new TLObject();
            f4eVar.chatlist = tLObject;
            tLObject.filter_id = mf7Var.a;
            f4eVar.peers = arrayList;
            f4eVar.title = "";
            getConnectionsManager().sendRequest(f4eVar, new gh4(this, (byte) 1));
        } else {
            zg4 zg4Var = new zg4(mf7Var, null);
            zg4Var.y = new eh4(this, (byte) 3);
            zg4Var.x = new eh4(this, (byte) 4);
            presentFragment(zg4Var);
        }
    }

    public final void w0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            mf7 mf7Var = this.r;
            Spannable Q5 = z77.Q5(wx3.m(mf7Var.b, titleFontMetricsInt, false, null, 0), mf7Var.c, titleFontMetricsInt, false);
            poa poaVar = this.simpleActionBar;
            poaVar.getClass();
            t43 t43Var = t43.h;
            if (!poaVar.N()) {
                poaVar.setTitle(Q5);
                return;
            } else {
                poaVar.c.f(Q5, true, 220L, t43Var);
                return;
            }
        }
        finishFragment();
    }

    public final void x0() {
        int i;
        int i2;
        this.y = !this.y;
        sh4 sh4Var = this.N;
        if (sh4Var != null) {
            ek ekVar = sh4Var.r;
            String str = null;
            if (u0(this.x)) {
                if (this.y) {
                    i2 = 2131750658;
                } else {
                    i2 = 2131750657;
                }
                str = rf6.M0(i2, null);
            }
            ekVar.setText(str);
        }
        en.r(this.currentAccount, this.y);
        s0(true);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            int i3 = 26;
            if (poaVar.getTitleTextView() != null) {
                kpa titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                kpa titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void y0(oxb oxbVar) {
        ArrayList arrayList;
        if (oxbVar != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
                if (i < arrayList.size()) {
                    if (TextUtils.equals(((oxb) arrayList.get(i)).url, oxbVar.url)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    mf7 mf7Var = this.r;
                    int i2 = mf7Var.g;
                    int i3 = gg7.A5;
                    mf7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }

    public final void z0(oxb oxbVar) {
        ArrayList arrayList;
        if (oxbVar == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
            if (i < arrayList.size()) {
                if (TextUtils.equals(((oxb) arrayList.get(i)).url, oxbVar.url)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            arrayList.add(oxbVar);
        } else {
            arrayList.set(i, oxbVar);
        }
        K0();
    }
}

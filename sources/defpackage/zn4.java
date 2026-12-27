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
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class zn4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public pn4 M;
    public qn4 N;
    public un4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public ns5 V;
    public boolean W;
    public ud4 X;
    public int Y;
    public int Z;
    public cw a;
    public int a0;
    public wn4 b;
    public q4b c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final qp7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public zn4(qp7 qp7Var, ArrayList arrayList) {
        super(null);
        qp7 qp7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = qp7Var;
        if (qp7Var == null) {
            qp7 qp7Var3 = new qp7();
            this.r = qp7Var3;
            qp7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                qp7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                qp7Var2.a++;
            }
            qp7Var2.b = "";
            qp7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(an.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = p24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = vh7.O5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        pn.r(this.currentAccount, z);
        qp7 qp7Var4 = this.r;
        this.H = qp7Var4.g;
        this.I = qp7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(qp7 qp7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (qp7Var.g != i || z4) {
            qp7Var.e = -1;
            if (z5) {
                qp7Var.d = -1;
            }
        }
        qp7Var.g = i;
        qp7Var.b = str;
        qp7Var.c = arrayList;
        qp7Var.m = i2;
        qp7Var.i = arrayList3;
        qp7Var.h = arrayList2;
        qp7Var.n = z;
        if (z2) {
            kq7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((qp7) messagesController.L0.get(i4)).f);
                }
                qp7Var.f = i3 - 1;
                boolean d = ((qp7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, qp7Var);
                } else {
                    arrayList5.add(0, qp7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((qp7) messagesController.L0.get(i6)).f);
                }
                qp7Var.f = i5 + 1;
                messagesController.L0.add(qp7Var);
            }
            messagesController.O0.put(qp7Var.a, qp7Var);
            int i7 = qp7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.R4();
            }
            if (hashSet.contains(0)) {
                messagesController.o5(null);
            }
            if (messagesController.L0.size() == 1 && pxa.m(messagesController.currentAccount) != 5) {
                pxa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", pxa.n1).apply();
            }
            messagesController.v3();
        } else {
            eVar.getMessagesController().M3(qp7Var);
        }
        at7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new y47(messagesStorage, qp7Var, z3, (byte) 6));
        if (z3) {
            icd icdVar = new icd();
            ArrayList V0 = eVar.getMessagesController().V0();
            int size3 = V0.size();
            for (int i8 = 0; i8 < size3; i8 = qz6.f(((qp7) V0.get(i8)).a, i8, 1, icdVar.order)) {
            }
            eVar.getConnectionsManager().sendRequest(icdVar, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, x51 x51Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new kh6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                ayb.v(null, 2131750571, x51Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                ayb.v(null, 2131750570, x51Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new kh6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new kh6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new kh6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                ayb.v(null, 2131747778, x51Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new kh6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new kh6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                ayb.v(null, 2131743328, x51Var, null);
            }
        }
    }

    public static void H0(final qp7 qp7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        df dfVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            df dfVar2 = new df(3, null, eVar.getParentActivity());
            dfVar2.m0 = false;
            dfVar2.show();
            dfVar = dfVar2;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.id = qp7Var.a;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tLMethod.filter = tL_dialogFilter;
        int i5 = kq7.A5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = qp7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.DialogFilter dialogFilter = tLMethod.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        dialogFilter.title_noanimate = z;
        int i6 = dialogFilter.flags;
        if (i2 < 0) {
            dialogFilter.flags = i6 & (-134217729);
            dialogFilter.color = 0;
        } else {
            dialogFilter.flags = i6 | 134217728;
            dialogFilter.color = i2;
        }
        kq7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!dm3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new ym4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.DialogFilter dialogFilter2 = tLMethod.filter;
            if (i8 == 0) {
                arrayList4 = dialogFilter2.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = dialogFilter2.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = dialogFilter2.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                df dfVar3 = dfVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !dm3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User b2 = messagesController.b2(l);
                        if (b2 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = b2.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
                        if (O0 != null) {
                            if (yg2.T(O0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = O0.access_hash;
                                arrayList4.add(tL_inputPeerChannel);
                            } else {
                                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerChat.chat_id = j;
                                arrayList4.add(tL_inputPeerChat);
                            }
                        }
                    }
                }
                i4++;
                dfVar = dfVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final df dfVar4 = dfVar;
        eVar.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final df dfVar5 = dfVar4;
                final qp7 qp7Var2 = qp7Var;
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
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            df dfVar6 = dfVar5;
                            if (dfVar6 != null) {
                                try {
                                    dfVar6.dismiss();
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                }
                            }
                            zn4.D0(qp7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        D0(qp7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences g1 = kq7.g1();
            if (!g1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = w50.e(context, 2131232284);
                    e.setBounds(0, -an.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - an.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = w50.e(context, 2131232282);
                    Drawable e3 = w50.e(context, 2131232283);
                    int v0 = ord.v0(null, ord.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(ord.v0(null, ord.Bi, false), mode));
                    kr2 kr2Var = new kr2(e2, e3);
                    kr2Var.setBounds(0, 0, kr2Var.getIntrinsicWidth(), kr2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(kr2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static krd j0(zn4 zn4Var) {
        return zn4Var.resourceProvider;
    }

    public static boolean r0(TLRPC.Chat chat) {
        if (!yg2.y(3, chat)) {
            if (!yg2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean v0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            ao[] aoVarArr = (ao[]) spanned.getSpans(0, spanned.length(), ao.class);
            if (aoVarArr != null && aoVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
            if (i < arrayList.size()) {
                if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            arrayList.add(tL_exportedChatlistInvite);
        } else {
            arrayList.set(i, tL_exportedChatlistInvite);
        }
        K0();
    }

    public final void B0(int i, boolean z) {
        qp7 qp7Var;
        if (!this.W && (qp7Var = this.r) != null && qp7Var.c() && qp7Var.e()) {
            this.W = true;
            this.X = new ud4(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.X.run();
                this.X = null;
            }
        }
    }

    public final void C0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                B0(size, true);
            } else if (i > 0) {
                B0(i, false);
            }
        } else if (size > 0) {
            B0(size, false);
        }
    }

    public final void E0() {
        ns5 ns5Var = this.V;
        if (ns5Var != null) {
            ns5Var.f(true);
            this.V = null;
        }
        G0(new bn4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new en4(this, runnable, (byte) 1));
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
        usersSelectActivity.n = new n71((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void J0(rn4 rn4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        df dfVar = alertDialog$Builder.a;
        if (z) {
            dfVar.V = qo6.M0(2131750630, null);
            if (obj instanceof String) {
                dfVar.X = qo6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof TLRPC.User) {
                dfVar.X = qo6.a0(null, null, 2131750629, charSequence);
            } else {
                dfVar.X = qo6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            dfVar.V = qo6.M0(2131750635, null);
            if (obj instanceof String) {
                dfVar.X = qo6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof TLRPC.User) {
                dfVar.X = qo6.a0(null, null, 2131750634, charSequence);
            } else {
                dfVar.X = qo6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131744308, null), new vi(this, rn4Var, z, (byte) 8));
        showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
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
        String M02 = qo6.M0(2131750656, null);
        if (v0(this.x)) {
            if (this.y) {
                i2 = 2131750658;
            } else {
                i2 = 2131750657;
            }
            str = qo6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final zn4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zn4 zn4Var = this.b;
                switch (b) {
                    case 0:
                        zn4Var.y0();
                        return;
                    case 1:
                        zn4Var.I0(true);
                        return;
                    case 2:
                        zn4Var.e = true;
                        zn4Var.K0();
                        return;
                    case 3:
                        zn4Var.I0(false);
                        return;
                    case 4:
                        zn4Var.f = true;
                        zn4Var.K0();
                        return;
                    default:
                        qp7 qp7Var = zn4Var.r;
                        if (qp7Var != null && qp7Var.c()) {
                            hw4.X0(zn4Var, qp7Var.a, new an4(zn4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zn4Var.getParentActivity());
                        String M03 = qo6.M0(2131750713, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M03;
                        dfVar.X = qo6.M0(2131750712, null);
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(qo6.M0(2131751521, null), new xm4(zn4Var, (byte) 2));
                        zn4Var.showDialog(dfVar);
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            qsd.X(textView, ord.k7, null);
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
        arrayList4.add(rn4.d(null));
        String M03 = qo6.M0(2131750696, null);
        ?? naVar2 = new na(0, false);
        naVar2.d = M03;
        arrayList4.add(naVar2);
        rn4 b = rn4.b(2131232036, qo6.M0(2131750736, null), false);
        b.c = new View.OnClickListener(this) {
            public final zn4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                zn4 zn4Var = this.b;
                switch (b2) {
                    case 0:
                        zn4Var.y0();
                        return;
                    case 1:
                        zn4Var.I0(true);
                        return;
                    case 2:
                        zn4Var.e = true;
                        zn4Var.K0();
                        return;
                    case 3:
                        zn4Var.I0(false);
                        return;
                    case 4:
                        zn4Var.f = true;
                        zn4Var.K0();
                        return;
                    default:
                        qp7 qp7Var = zn4Var.r;
                        if (qp7Var != null && qp7Var.c()) {
                            hw4.X0(zn4Var, qp7Var.a, new an4(zn4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zn4Var.getParentActivity());
                        String M032 = qo6.M0(2131750713, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M032;
                        dfVar.X = qo6.M0(2131750712, null);
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(qo6.M0(2131751521, null), new xm4(zn4Var, (byte) 2));
                        zn4Var.showDialog(dfVar);
                        TextView textView = (TextView) dfVar.d(-1);
                        if (textView != null) {
                            qsd.X(textView, ord.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.H;
        int i4 = kq7.A5;
        if ((i3 & 1) != 0) {
            arrayList4.add(rn4.c(1, qo6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(rn4.c(2, qo6.M0(2131750641, null), "non_contacts", true));
        }
        if ((this.H & 4) != 0) {
            arrayList4.add(rn4.c(4, qo6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(rn4.c(8, qo6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(rn4.c(16, qo6.M0(2131750724, null), "bots", true));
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
                rn4 b2 = rn4.b(2131230875, qo6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final zn4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        zn4 zn4Var = this.b;
                        switch (b22) {
                            case 0:
                                zn4Var.y0();
                                return;
                            case 1:
                                zn4Var.I0(true);
                                return;
                            case 2:
                                zn4Var.e = true;
                                zn4Var.K0();
                                return;
                            case 3:
                                zn4Var.I0(false);
                                return;
                            case 4:
                                zn4Var.f = true;
                                zn4Var.K0();
                                return;
                            default:
                                qp7 qp7Var = zn4Var.r;
                                if (qp7Var != null && qp7Var.c()) {
                                    hw4.X0(zn4Var, qp7Var.a, new an4(zn4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zn4Var.getParentActivity());
                                String M032 = qo6.M0(2131750713, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M032;
                                dfVar.X = qo6.M0(2131750712, null);
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(qo6.M0(2131751521, null), new xm4(zn4Var, (byte) 2));
                                zn4Var.showDialog(dfVar);
                                TextView textView = (TextView) dfVar.d(-1);
                                if (textView != null) {
                                    qsd.X(textView, ord.k7, null);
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
        arrayList4.add(rn4.d(qo6.M0(2131750695, null)));
        qp7 qp7Var = this.r;
        if (!qp7Var.c()) {
            String M04 = qo6.M0(2131750701, null);
            ?? naVar4 = new na(0, false);
            naVar4.d = M04;
            arrayList4.add(naVar4);
            rn4 b3 = rn4.b(2131232036, qo6.M0(2131750638, null), false);
            b3.c = new View.OnClickListener(this) {
                public final zn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    zn4 zn4Var = this.b;
                    switch (b22) {
                        case 0:
                            zn4Var.y0();
                            return;
                        case 1:
                            zn4Var.I0(true);
                            return;
                        case 2:
                            zn4Var.e = true;
                            zn4Var.K0();
                            return;
                        case 3:
                            zn4Var.I0(false);
                            return;
                        case 4:
                            zn4Var.f = true;
                            zn4Var.K0();
                            return;
                        default:
                            qp7 qp7Var2 = zn4Var.r;
                            if (qp7Var2 != null && qp7Var2.c()) {
                                hw4.X0(zn4Var, qp7Var2.a, new an4(zn4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zn4Var.getParentActivity());
                            String M032 = qo6.M0(2131750713, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M032;
                            dfVar.X = qo6.M0(2131750712, null);
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.j(qo6.M0(2131751521, null), new xm4(zn4Var, (byte) 2));
                            zn4Var.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.H;
            int i9 = kq7.A5;
            if ((i8 & 32) != 0) {
                arrayList4.add(rn4.c(32, qo6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(rn4.c(64, qo6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(rn4.c(128, qo6.M0(2131750727, null), "archived", false));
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
                    rn4 b4 = rn4.b(2131230875, qo6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final zn4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            zn4 zn4Var = this.b;
                            switch (b22) {
                                case 0:
                                    zn4Var.y0();
                                    return;
                                case 1:
                                    zn4Var.I0(true);
                                    return;
                                case 2:
                                    zn4Var.e = true;
                                    zn4Var.K0();
                                    return;
                                case 3:
                                    zn4Var.I0(false);
                                    return;
                                case 4:
                                    zn4Var.f = true;
                                    zn4Var.K0();
                                    return;
                                default:
                                    qp7 qp7Var2 = zn4Var.r;
                                    if (qp7Var2 != null && qp7Var2.c()) {
                                        hw4.X0(zn4Var, qp7Var2.a, new an4(zn4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zn4Var.getParentActivity());
                                    String M032 = qo6.M0(2131750713, null);
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.V = M032;
                                    dfVar.X = qo6.M0(2131750712, null);
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(qo6.M0(2131751521, null), new xm4(zn4Var, (byte) 2));
                                    zn4Var.showDialog(dfVar);
                                    TextView textView = (TextView) dfVar.d(-1);
                                    if (textView != null) {
                                        qsd.X(textView, ord.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(rn4.d(qo6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new na(9, false));
            arrayList4.add(new na(10, false));
            arrayList4.add(rn4.d(qo6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = qo6.M0(2131750626, null);
            ?? naVar6 = new na(0, false);
            naVar6.d = M05;
            naVar6.f = true;
            arrayList4.add(naVar6);
            arrayList4.add(rn4.b(2131232045, qo6.M0(2131750625, null), false));
            arrayList4.add(rn4.d(qo6.M0(2131750666, null)));
        } else {
            String M06 = qo6.M0(2131750668, null);
            ?? naVar7 = new na(0, false);
            naVar7.d = M06;
            naVar7.f = true;
            arrayList4.add(naVar7);
            arrayList4.add(new na(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? naVar8 = new na(7, false);
                naVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(naVar8);
            }
            if (qp7Var.c()) {
                M0 = qo6.M0(2131750666, null);
            } else {
                M0 = qo6.M0(2131750667, null);
            }
            arrayList4.add(rn4.d(M0));
        }
        if (!this.s) {
            rn4 b5 = rn4.b(0, qo6.M0(2131750713, null), true);
            b5.c = new View.OnClickListener(this) {
                public final zn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    zn4 zn4Var = this.b;
                    switch (b22) {
                        case 0:
                            zn4Var.y0();
                            return;
                        case 1:
                            zn4Var.I0(true);
                            return;
                        case 2:
                            zn4Var.e = true;
                            zn4Var.K0();
                            return;
                        case 3:
                            zn4Var.I0(false);
                            return;
                        case 4:
                            zn4Var.f = true;
                            zn4Var.K0();
                            return;
                        default:
                            qp7 qp7Var2 = zn4Var.r;
                            if (qp7Var2 != null && qp7Var2.c()) {
                                hw4.X0(zn4Var, qp7Var2.a, new an4(zn4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zn4Var.getParentActivity());
                            String M032 = qo6.M0(2131750713, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M032;
                            dfVar.X = qo6.M0(2131750712, null);
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            alertDialog$Builder.j(qo6.M0(2131751521, null), new xm4(zn4Var, (byte) 2));
                            zn4Var.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(rn4.d(null));
        }
        wn4 wn4Var = this.b;
        if (wn4Var != null) {
            wn4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = ord.v0(null, ord.s6, false);
                int v02 = ord.v0(null, ord.Rl, false);
                if (v0 != this.Z || v02 != this.a0) {
                    this.Z = v0;
                    this.a0 = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            cw cwVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = cwVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = cwVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = cwVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.a.getChildAt(i2);
                            } else {
                                cw cwVar2 = this.a;
                                if (i == 1) {
                                    R = cwVar2.Z(i2);
                                } else if (i == 2) {
                                    R = cwVar2.S(i2);
                                } else {
                                    R = cwVar2.R(i2);
                                }
                            }
                            if (R instanceof jfe) {
                                jfe jfeVar = (jfe) R;
                                jfeVar.e0 = true;
                                jfeVar.U = v0;
                                jfeVar.V = v02;
                                if (i != 0) {
                                    ((jfe) R).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.di));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return s0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.s;
        n4b n4bVar = this.simpleActionBar;
        qp7 qp7Var = this.r;
        if (z) {
            n4bVar.setTitle(qo6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = n4bVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(vh7.O5(p24.m(qp7Var.b, titleFontMetricsInt, false, null, 0), qp7Var.c, titleFontMetricsInt, false));
            n4b n4bVar2 = this.simpleActionBar;
            if (n4bVar2 != null) {
                int i3 = 26;
                if (n4bVar2.getTitleTextView() != null) {
                    i5b titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    i5b titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 17));
        n4b n4bVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751676;
        } else {
            i2 = 2131745508;
        }
        this.c = n4bVar3.D(1, qo6.M0(i2, null), null, null);
        ub1 ub1Var = new ub1((byte) 2, context, this);
        this.fragmentView = ub1Var;
        cw cwVar = new cw((byte) 17, context, this);
        this.a = cwVar;
        cwVar.z1();
        this.a.setLayoutManager(new xh6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ub1Var.addView(this.a, tzg.c(-1.0f, -1));
        cw cwVar2 = this.a;
        wn4 wn4Var = new wn4(this, context);
        this.b = wn4Var;
        cwVar2.setAdapter(wn4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new xm4(this, (byte) 1));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.a.setItemAnimator(lh3Var);
        this.a.setOnScrollListener(new ts2(this, (byte) 12));
        t0(false);
        if (!this.R && qp7Var != null && qp7Var.c()) {
            this.R = true;
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLMethod.chatlist = tLObject;
            tLObject.filter_id = qp7Var.a;
            this.Q = getConnectionsManager().sendRequest(tLMethod, new cn4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 4);
        arrayList.add(new ssd(this.a, 16, new Class[]{or5.class, hod.class, jfe.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.j7));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.k6));
        arrayList.add(new ssd(this.a, 262144, new Class[]{hod.class}, new String[]{"ImageView"}, (Drawable[]) null, (rsd) null, ord.H6));
        arrayList.add(new ssd(this.a, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        b04 b04Var;
        un4 un4Var = this.O;
        if (un4Var != null && (b04Var = un4Var.b) != null && b04Var.e) {
            if (z) {
                b04Var.m(true);
                return false;
            }
            return false;
        }
        return s0(z);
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
        un4 un4Var;
        View view = this.fragmentView;
        if (view != null && (un4Var = this.O) != null && un4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        K0();
        ud4 ud4Var = this.X;
        if (ud4Var != null) {
            ud4Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        b04 b04Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                un4 un4Var = this.O;
                if (un4Var != null && (b04Var = un4Var.b) != null && b04Var.getEditText() != null && (themedColor = getThemedColor(ord.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final boolean s0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                df dfVar = alertDialog$Builder.a;
                if (z2) {
                    dfVar.V = qo6.M0(2131750706, null);
                    dfVar.X = qo6.M0(2131750708, null);
                    alertDialog$Builder.j(qo6.M0(2131750707, null), new xm4(this, (byte) 0));
                } else {
                    dfVar.V = qo6.M0(2131750705, null);
                    dfVar.X = qo6.M0(2131750709, null);
                    alertDialog$Builder.j(qo6.M0(2131754169, null), new xm4(this, (byte) 3));
                }
                alertDialog$Builder.g(qo6.M0(2131747145, null), new xm4(this, (byte) 4));
                showDialog(dfVar);
            }
            return false;
        }
        return true;
    }

    public final void t0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.H & kq7.B5) == 0 && this.J.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                qp7 qp7Var = this.r;
                if (qp7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (qp7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (qp7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(qp7Var.h);
                    Collections.sort(this.J);
                    if (!qp7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(qp7Var.i);
                    Collections.sort(this.K);
                    if (!qp7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (qp7Var.n == (!this.y) && TextUtils.equals(qp7Var.b, this.x) && qp7Var.g == this.H) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void u0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = kq7.B5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = qo6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = qo6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = qo6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = qo6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = qo6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = qo6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = qo6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                pn4 pn4Var = this.M;
                if (pn4Var != null) {
                    pn4Var.e(ao.cloneSpans(str, -1, pn4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                pp9 N = this.a.N(this.d);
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

    public final void w0() {
        uw2 uw2Var;
        kq7 messagesController = getMessagesController();
        qp7 qp7Var = this.r;
        messagesController.F5(qp7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < qp7Var.h.size(); i++) {
            long longValue = ((Long) qp7Var.h.get(i)).longValue();
            if (longValue < 0 && r0(getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().n1(longValue));
            }
        }
        if (getUserConfig().p()) {
            uw2Var = getMessagesController().r4.t1;
        } else {
            uw2Var = getMessagesController().r4.s1;
        }
        if (arrayList.size() > uw2Var.f()) {
            showDialog(new kh6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            f0d f0dVar = new f0d();
            ?? tLObject = new TLObject();
            f0dVar.chatlist = tLObject;
            tLObject.filter_id = qp7Var.a;
            f0dVar.peers = arrayList;
            f0dVar.title = "";
            getConnectionsManager().sendRequest(f0dVar, new cn4(this, (byte) 1));
        } else {
            wm4 wm4Var = new wm4(qp7Var, null);
            wm4Var.y = new an4(this, (byte) 3);
            wm4Var.x = new an4(this, (byte) 4);
            presentFragment(wm4Var);
        }
    }

    public final void x0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            qp7 qp7Var = this.r;
            Spannable O5 = vh7.O5(p24.m(qp7Var.b, titleFontMetricsInt, false, null, 0), qp7Var.c, titleFontMetricsInt, false);
            n4b n4bVar = this.simpleActionBar;
            n4bVar.getClass();
            d93 d93Var = d93.h;
            if (!n4bVar.N()) {
                n4bVar.setTitle(O5);
                return;
            } else {
                n4bVar.c.f(O5, true, 220L, d93Var);
                return;
            }
        }
        finishFragment();
    }

    public final void y0() {
        int i;
        int i2;
        this.y = !this.y;
        qn4 qn4Var = this.N;
        if (qn4Var != null) {
            mk mkVar = qn4Var.r;
            String str = null;
            if (v0(this.x)) {
                if (this.y) {
                    i2 = 2131750658;
                } else {
                    i2 = 2131750657;
                }
                str = qo6.M0(i2, null);
            }
            mkVar.setText(str);
        }
        pn.r(this.currentAccount, this.y);
        t0(true);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            int i3 = 26;
            if (n4bVar.getTitleTextView() != null) {
                i5b titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                i5b titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void z0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
                if (i < arrayList.size()) {
                    if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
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
                    qp7 qp7Var = this.r;
                    int i2 = qp7Var.g;
                    int i3 = kq7.A5;
                    qp7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}

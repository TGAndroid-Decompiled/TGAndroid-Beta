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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class yi4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public mi4 J;
    public ni4 K;
    public ti4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public xl5 S;
    public boolean T;
    public b94 U;
    public int V;
    public int W;
    public int X;
    public bv a;
    public vi4 b;
    public tta c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final qh7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public yi4(qh7 qh7Var, ArrayList arrayList) {
        super(null);
        qh7 qh7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = qh7Var;
        if (qh7Var == null) {
            qh7 qh7Var3 = new qh7();
            this.r = qh7Var3;
            qh7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().L0.get(this.r.a);
                qh7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                qh7Var2.a++;
            }
            qh7Var2.b = "";
            qh7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(am.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = ay3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = ca7.D5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        pm.r(this.currentAccount, z);
        qh7 qh7Var4 = this.r;
        this.E = qh7Var4.g;
        this.F = qh7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static void A0(final qh7 qh7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        ce ceVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            ce ceVar2 = new ce(3, null, eVar.getParentActivity());
            ceVar2.j0 = false;
            ceVar2.show();
            ceVar = ceVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = qh7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = li7.w5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = qh7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.TL_dialogFilter tL_dialogFilter2 = tL_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_dialogFilter2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        tL_dialogFilter2.title_noanimate = z;
        int i6 = tL_dialogFilter2.flags;
        if (i2 < 0) {
            tL_dialogFilter2.flags = i6 & (-134217729);
            tL_dialogFilter2.color = 0;
        } else {
            tL_dialogFilter2.flags = i6 | 134217728;
            tL_dialogFilter2.color = i2;
        }
        li7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!fi3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new wh4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.TL_dialogFilter tL_dialogFilter3 = tL_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = tL_dialogFilter3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = tL_dialogFilter3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = tL_dialogFilter3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                ce ceVar3 = ceVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !fi3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User X1 = messagesController.X1(l);
                        if (X1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = X1.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                        if (M0 != null) {
                            if (ve2.T(M0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = M0.access_hash;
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
                ceVar = ceVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final ce ceVar4 = ceVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final ce ceVar5 = ceVar4;
                final qh7 qh7Var2 = qh7Var;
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
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            ce ceVar6 = ceVar5;
                            if (ceVar6 != null) {
                                try {
                                    ceVar6.dismiss();
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                            }
                            yi4.w0(qh7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        w0(qh7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence F0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences e1 = li7.e1();
            if (!e1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = j10.e(context, 2131232279);
                    e.setBounds(0, -am.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - am.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = j10.e(context, 2131232277);
                    Drawable e3 = j10.e(context, 2131232278);
                    int x0 = jwb.x0(null, jwb.Ii, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(x0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.Hi, false), mode));
                    zo2 zo2Var = new zo2(e2, e3);
                    zo2Var.setBounds(0, 0, zo2Var.getIntrinsicWidth(), zo2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(zo2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static ewb c0(yi4 yi4Var) {
        return yi4Var.resourceProvider;
    }

    public static boolean k0(TLRPC.Chat chat) {
        if (!ve2.y(3, chat)) {
            if (!ve2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean o0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            an[] anVarArr = (an[]) spanned.getSpans(0, spanned.length(), an.class);
            if (anVarArr != null && anVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void w0(qh7 qh7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (qh7Var.g != i || z4) {
            qh7Var.e = -1;
            if (z5) {
                qh7Var.d = -1;
            }
        }
        qh7Var.g = i;
        qh7Var.b = str;
        qh7Var.c = arrayList;
        qh7Var.m = i2;
        qh7Var.i = arrayList3;
        qh7Var.h = arrayList2;
        qh7Var.n = z;
        if (z2) {
            li7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.q4;
            ArrayList arrayList4 = messagesController.I0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((qh7) messagesController.I0.get(i4)).f);
                }
                qh7Var.f = i3 - 1;
                boolean d = ((qh7) messagesController.I0.get(0)).d();
                ArrayList arrayList5 = messagesController.I0;
                if (d) {
                    arrayList5.add(1, qh7Var);
                } else {
                    arrayList5.add(0, qh7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((qh7) messagesController.I0.get(i6)).f);
                }
                qh7Var.f = i5 + 1;
                messagesController.I0.add(qh7Var);
            }
            messagesController.L0.put(qh7Var.a, qh7Var);
            int i7 = qh7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.I0.size() == 1 && uma.m(messagesController.currentAccount) != 5) {
                uma.m1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", uma.m1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().G3(qh7Var);
        }
        zk7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new jx6(messagesStorage, qh7Var, z3, (byte) 5));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = ah4.g(((qh7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void y0(TLRPC.TL_error tL_error, e eVar, m41 m41Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new da6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                gwb.x(null, 2131750607, m41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                gwb.x(null, 2131750606, m41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new da6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new da6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new da6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                gwb.x(null, 2131747871, m41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new da6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new da6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                gwb.x(null, 2131743453, m41Var, null);
            }
        }
    }

    public final void B0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.G;
        } else {
            arrayList = this.H;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, arrayList, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new c61((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void C0(oi4 oi4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ce ceVar = alertDialog$Builder.a;
        if (z) {
            ceVar.S = jh6.M0(2131750666, null);
            if (obj instanceof String) {
                ceVar.U = jh6.a0(null, null, 2131750667, charSequence);
            } else if (obj instanceof TLRPC.User) {
                ceVar.U = jh6.a0(null, null, 2131750665, charSequence);
            } else {
                ceVar.U = jh6.a0(null, null, 2131750668, charSequence);
            }
        } else {
            ceVar.S = jh6.M0(2131750671, null);
            if (obj instanceof String) {
                ceVar.U = jh6.a0(null, null, 2131750672, charSequence);
            } else if (obj instanceof TLRPC.User) {
                ceVar.U = jh6.a0(null, null, 2131750670, charSequence);
            } else {
                ceVar.U = jh6.a0(null, null, 2131750673, charSequence);
            }
        }
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131744431, null), new uh(this, oi4Var, z, (byte) 8));
        showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    public final void D0() {
        String str;
        int i;
        String M0;
        int size;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M02 = jh6.M0(2131750692, null);
        if (o0(this.x)) {
            if (this.y) {
                i2 = 2131750694;
            } else {
                i2 = 2131750693;
            }
            str = jh6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final yi4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yi4 yi4Var = this.b;
                switch (b) {
                    case 0:
                        yi4Var.r0();
                        return;
                    case 1:
                        yi4Var.B0(true);
                        return;
                    case 2:
                        yi4Var.e = true;
                        yi4Var.D0();
                        return;
                    case 3:
                        yi4Var.B0(false);
                        return;
                    case 4:
                        yi4Var.f = true;
                        yi4Var.D0();
                        return;
                    default:
                        qh7 qh7Var = yi4Var.r;
                        if (qh7Var != null && qh7Var.c()) {
                            xq4.W0(yi4Var, qh7Var.a, new yh4(yi4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi4Var.getParentActivity());
                        String M03 = jh6.M0(2131750749, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M03;
                        ceVar.U = jh6.M0(2131750748, null);
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        alertDialog$Builder.j(jh6.M0(2131751557, null), new vh4(yi4Var, (byte) 2));
                        yi4Var.showDialog(ceVar);
                        TextView textView = (TextView) ceVar.d(-1);
                        if (textView != null) {
                            hxb.X(textView, jwb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? maVar = new ma(11, false);
        maVar.d = M02;
        maVar.e = str;
        maVar.c = onClickListener;
        arrayList4.add(maVar);
        this.d = arrayList4.size();
        arrayList4.add(new ma(2, false));
        arrayList4.add(oi4.d(null));
        String M03 = jh6.M0(2131750732, null);
        ?? maVar2 = new ma(0, false);
        maVar2.d = M03;
        arrayList4.add(maVar2);
        oi4 b = oi4.b(2131232031, jh6.M0(2131750772, null), false);
        b.c = new View.OnClickListener(this) {
            public final yi4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                yi4 yi4Var = this.b;
                switch (b2) {
                    case 0:
                        yi4Var.r0();
                        return;
                    case 1:
                        yi4Var.B0(true);
                        return;
                    case 2:
                        yi4Var.e = true;
                        yi4Var.D0();
                        return;
                    case 3:
                        yi4Var.B0(false);
                        return;
                    case 4:
                        yi4Var.f = true;
                        yi4Var.D0();
                        return;
                    default:
                        qh7 qh7Var = yi4Var.r;
                        if (qh7Var != null && qh7Var.c()) {
                            xq4.W0(yi4Var, qh7Var.a, new yh4(yi4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi4Var.getParentActivity());
                        String M032 = jh6.M0(2131750749, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M032;
                        ceVar.U = jh6.M0(2131750748, null);
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        alertDialog$Builder.j(jh6.M0(2131751557, null), new vh4(yi4Var, (byte) 2));
                        yi4Var.showDialog(ceVar);
                        TextView textView = (TextView) ceVar.d(-1);
                        if (textView != null) {
                            hxb.X(textView, jwb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.E;
        int i4 = li7.w5;
        if ((i3 & 1) != 0) {
            arrayList4.add(oi4.c(1, jh6.M0(2131750750, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(oi4.c(2, jh6.M0(2131750677, null), "non_contacts", true));
        }
        if ((this.E & 4) != 0) {
            arrayList4.add(oi4.c(4, jh6.M0(2131750733, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(oi4.c(8, jh6.M0(2131750759, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(oi4.c(16, jh6.M0(2131750760, null), "bots", true));
        }
        int i5 = 5;
        if (!this.G.isEmpty()) {
            if (!this.e && this.G.size() >= 8) {
                size2 = Math.min(5, this.G.size());
            } else {
                size2 = this.G.size();
            }
            int i6 = 0;
            while (true) {
                arrayList2 = this.G;
                if (i6 >= size2) {
                    break;
                }
                int i7 = i5;
                long longValue = ((Long) arrayList2.get(i6)).longValue();
                ?? maVar3 = new ma(1, false);
                maVar3.g = true;
                maVar3.h = longValue;
                arrayList4.add(maVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                oi4 b2 = oi4.b(2131230874, jh6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final yi4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        yi4 yi4Var = this.b;
                        switch (b22) {
                            case 0:
                                yi4Var.r0();
                                return;
                            case 1:
                                yi4Var.B0(true);
                                return;
                            case 2:
                                yi4Var.e = true;
                                yi4Var.D0();
                                return;
                            case 3:
                                yi4Var.B0(false);
                                return;
                            case 4:
                                yi4Var.f = true;
                                yi4Var.D0();
                                return;
                            default:
                                qh7 qh7Var = yi4Var.r;
                                if (qh7Var != null && qh7Var.c()) {
                                    xq4.W0(yi4Var, qh7Var.a, new yh4(yi4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi4Var.getParentActivity());
                                String M032 = jh6.M0(2131750749, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M032;
                                ceVar.U = jh6.M0(2131750748, null);
                                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder.j(jh6.M0(2131751557, null), new vh4(yi4Var, (byte) 2));
                                yi4Var.showDialog(ceVar);
                                TextView textView = (TextView) ceVar.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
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
        arrayList4.add(oi4.d(jh6.M0(2131750731, null)));
        qh7 qh7Var = this.r;
        if (!qh7Var.c()) {
            String M04 = jh6.M0(2131750737, null);
            ?? maVar4 = new ma(0, false);
            maVar4.d = M04;
            arrayList4.add(maVar4);
            oi4 b3 = oi4.b(2131232031, jh6.M0(2131750674, null), false);
            b3.c = new View.OnClickListener(this) {
                public final yi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    yi4 yi4Var = this.b;
                    switch (b22) {
                        case 0:
                            yi4Var.r0();
                            return;
                        case 1:
                            yi4Var.B0(true);
                            return;
                        case 2:
                            yi4Var.e = true;
                            yi4Var.D0();
                            return;
                        case 3:
                            yi4Var.B0(false);
                            return;
                        case 4:
                            yi4Var.f = true;
                            yi4Var.D0();
                            return;
                        default:
                            qh7 qh7Var2 = yi4Var.r;
                            if (qh7Var2 != null && qh7Var2.c()) {
                                xq4.W0(yi4Var, qh7Var2.a, new yh4(yi4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi4Var.getParentActivity());
                            String M032 = jh6.M0(2131750749, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M032;
                            ceVar.U = jh6.M0(2131750748, null);
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.j(jh6.M0(2131751557, null), new vh4(yi4Var, (byte) 2));
                            yi4Var.showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.E;
            int i9 = li7.w5;
            if ((i8 & 32) != 0) {
                arrayList4.add(oi4.c(32, jh6.M0(2131750695, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(oi4.c(64, jh6.M0(2131750676, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(oi4.c(128, jh6.M0(2131750763, null), "archived", false));
            }
            if (!this.H.isEmpty()) {
                if (!this.f && this.H.size() >= 8) {
                    size = Math.min(i, this.H.size());
                } else {
                    size = this.H.size();
                }
                int i10 = 0;
                while (true) {
                    arrayList = this.H;
                    if (i10 >= size) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i10)).longValue();
                    ?? maVar5 = new ma(1, false);
                    maVar5.g = false;
                    maVar5.h = longValue2;
                    arrayList4.add(maVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    oi4 b4 = oi4.b(2131230874, jh6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final yi4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            yi4 yi4Var = this.b;
                            switch (b22) {
                                case 0:
                                    yi4Var.r0();
                                    return;
                                case 1:
                                    yi4Var.B0(true);
                                    return;
                                case 2:
                                    yi4Var.e = true;
                                    yi4Var.D0();
                                    return;
                                case 3:
                                    yi4Var.B0(false);
                                    return;
                                case 4:
                                    yi4Var.f = true;
                                    yi4Var.D0();
                                    return;
                                default:
                                    qh7 qh7Var2 = yi4Var.r;
                                    if (qh7Var2 != null && qh7Var2.c()) {
                                        xq4.W0(yi4Var, qh7Var2.a, new yh4(yi4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi4Var.getParentActivity());
                                    String M032 = jh6.M0(2131750749, null);
                                    ce ceVar = alertDialog$Builder.a;
                                    ceVar.S = M032;
                                    ceVar.U = jh6.M0(2131750748, null);
                                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(jh6.M0(2131751557, null), new vh4(yi4Var, (byte) 2));
                                    yi4Var.showDialog(ceVar);
                                    TextView textView = (TextView) ceVar.d(-1);
                                    if (textView != null) {
                                        hxb.X(textView, jwb.q7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(oi4.d(jh6.M0(2131750736, null)));
        }
        if (getMessagesController().o4 || !getUserConfig().p()) {
            arrayList4.add(new ma(9, false));
            arrayList4.add(new ma(10, false));
            arrayList4.add(oi4.d(jh6.M0(2131750575, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = jh6.M0(2131750662, null);
            ?? maVar6 = new ma(0, false);
            maVar6.d = M05;
            maVar6.f = true;
            arrayList4.add(maVar6);
            arrayList4.add(oi4.b(2131232040, jh6.M0(2131750661, null), false));
            arrayList4.add(oi4.d(jh6.M0(2131750702, null)));
        } else {
            String M06 = jh6.M0(2131750704, null);
            ?? maVar7 = new ma(0, false);
            maVar7.d = M06;
            maVar7.f = true;
            arrayList4.add(maVar7);
            arrayList4.add(new ma(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? maVar8 = new ma(7, false);
                maVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(maVar8);
            }
            if (qh7Var.c()) {
                M0 = jh6.M0(2131750702, null);
            } else {
                M0 = jh6.M0(2131750703, null);
            }
            arrayList4.add(oi4.d(M0));
        }
        if (!this.s) {
            oi4 b5 = oi4.b(0, jh6.M0(2131750749, null), true);
            b5.c = new View.OnClickListener(this) {
                public final yi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    yi4 yi4Var = this.b;
                    switch (b22) {
                        case 0:
                            yi4Var.r0();
                            return;
                        case 1:
                            yi4Var.B0(true);
                            return;
                        case 2:
                            yi4Var.e = true;
                            yi4Var.D0();
                            return;
                        case 3:
                            yi4Var.B0(false);
                            return;
                        case 4:
                            yi4Var.f = true;
                            yi4Var.D0();
                            return;
                        default:
                            qh7 qh7Var2 = yi4Var.r;
                            if (qh7Var2 != null && qh7Var2.c()) {
                                xq4.W0(yi4Var, qh7Var2.a, new yh4(yi4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi4Var.getParentActivity());
                            String M032 = jh6.M0(2131750749, null);
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = M032;
                            ceVar.U = jh6.M0(2131750748, null);
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            alertDialog$Builder.j(jh6.M0(2131751557, null), new vh4(yi4Var, (byte) 2));
                            yi4Var.showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(oi4.d(null));
        }
        vi4 vi4Var = this.b;
        if (vi4Var != null) {
            vi4Var.E(arrayList3, arrayList4);
        }
    }

    public final void E0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int x0 = jwb.x0(null, jwb.y6, false);
                int x02 = jwb.x0(null, jwb.Xl, false);
                if (x0 != this.W || x02 != this.X) {
                    this.W = x0;
                    this.X = x02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            bv bvVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = bvVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = bvVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = bvVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.a.getChildAt(i2);
                            } else {
                                bv bvVar2 = this.a;
                                if (i == 1) {
                                    P = bvVar2.X(i2);
                                } else if (i == 2) {
                                    P = bvVar2.Q(i2);
                                } else {
                                    P = bvVar2.P(i2);
                                }
                            }
                            if (P instanceof ajc) {
                                ajc ajcVar = (ajc) P;
                                ajcVar.b0 = true;
                                ajcVar.R = x0;
                                ajcVar.S = x02;
                                if (i != 0) {
                                    ((ajc) P).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.ji));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    @Override
    public final boolean canBeginSlide() {
        return l0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.s;
        qta qtaVar = this.simpleActionBar;
        qh7 qh7Var = this.r;
        if (z) {
            qtaVar.setTitle(jh6.M0(2131750687, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = qtaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(ca7.D5(ay3.m(qh7Var.b, titleFontMetricsInt, false, null, 0), qh7Var.c, titleFontMetricsInt, false));
            qta qtaVar2 = this.simpleActionBar;
            if (qtaVar2 != null) {
                int i3 = 26;
                if (qtaVar2.getTitleTextView() != null) {
                    kua titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    kua titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 17));
        qta qtaVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751712;
        } else {
            i2 = 2131745602;
        }
        this.c = qtaVar3.C(1, jh6.M0(i2, null), null, null);
        ha1 ha1Var = new ha1((byte) 2, context, this);
        this.fragmentView = ha1Var;
        bv bvVar = new bv((byte) 17, context, this);
        this.a = bvVar;
        bvVar.y1();
        this.a.setLayoutManager(new pa6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ha1Var.addView(this.a, b1f.c(-1.0f, -1));
        bv bvVar2 = this.a;
        vi4 vi4Var = new vi4(this, context);
        this.b = vi4Var;
        bvVar2.setAdapter(vi4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new vh4(this, (byte) 1));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.a.setItemAnimator(he3Var);
        this.a.setOnScrollListener(new pq2(this, (byte) 11));
        m0(false);
        if (!this.O && qh7Var != null && qh7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = qh7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new ai4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 4);
        arrayList.add(new jxb(this.a, 16, new Class[]{yk5.class, btb.class, ajc.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.q6));
        arrayList.add(new jxb(this.a, 262144, new Class[]{btb.class}, new String[]{"ImageView"}, (Drawable[]) null, (ixb) null, jwb.N6));
        arrayList.add(new jxb(this.a, 0, new Class[]{ajc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean l0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                ce ceVar = alertDialog$Builder.a;
                if (z2) {
                    ceVar.S = jh6.M0(2131750742, null);
                    ceVar.U = jh6.M0(2131750744, null);
                    alertDialog$Builder.j(jh6.M0(2131750743, null), new vh4(this, (byte) 0));
                } else {
                    ceVar.S = jh6.M0(2131750741, null);
                    ceVar.U = jh6.M0(2131750745, null);
                    alertDialog$Builder.j(jh6.M0(2131754201, null), new vh4(this, (byte) 3));
                }
                alertDialog$Builder.g(jh6.M0(2131747238, null), new vh4(this, (byte) 4));
                showDialog(ceVar);
            }
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.E & li7.x5) == 0 && this.G.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                qh7 qh7Var = this.r;
                if (qh7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (qh7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (qh7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(qh7Var.h);
                    Collections.sort(this.G);
                    if (!qh7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(qh7Var.i);
                    Collections.sort(this.H);
                    if (!qh7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (qh7Var.n == (!this.y) && TextUtils.equals(qh7Var.b, this.x) && qh7Var.g == this.E) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void n0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = li7.x5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = jh6.M0(2131750689, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = jh6.M0(2131750690, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = jh6.M0(2131750750, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = jh6.M0(2131750677, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = jh6.M0(2131750733, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = jh6.M0(2131750760, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = jh6.M0(2131750759, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                mi4 mi4Var = this.J;
                if (mi4Var != null) {
                    mi4Var.e(an.cloneSpans(str, -1, mi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                zf9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        vv3 vv3Var;
        ti4 ti4Var = this.L;
        if (ti4Var != null && (vv3Var = ti4Var.b) != null && vv3Var.e) {
            if (z) {
                vv3Var.m(true);
                return false;
            }
            return false;
        }
        return l0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        D0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.N != 0) {
            getConnectionsManager().cancelRequest(this.N, true);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        ti4 ti4Var;
        View view = this.fragmentView;
        if (view != null && (ti4Var = this.L) != null && ti4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        D0();
        b94 b94Var = this.U;
        if (b94Var != null) {
            b94Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        vv3 vv3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            E0();
            try {
                ti4 ti4Var = this.L;
                if (ti4Var != null && (vv3Var = ti4Var.b) != null && vv3Var.getEditText() != null && (themedColor = getThemedColor(jwb.Di)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void p0() {
        gu2 gu2Var;
        li7 messagesController = getMessagesController();
        qh7 qh7Var = this.r;
        messagesController.z5(qh7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < qh7Var.h.size(); i++) {
            long longValue = ((Long) qh7Var.h.get(i)).longValue();
            if (longValue < 0 && k0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (getUserConfig().p()) {
            gu2Var = getMessagesController().n4.m1;
        } else {
            gu2Var = getMessagesController().n4.l1;
        }
        if (arrayList.size() > gu2Var.f()) {
            showDialog(new da6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = qh7Var.a;
            tL_chatlists_exportChatlistInvite.peers = arrayList;
            tL_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new ai4(this, (byte) 1));
        } else {
            uh4 uh4Var = new uh4(qh7Var, null);
            uh4Var.y = new yh4(this, (byte) 3);
            uh4Var.x = new yh4(this, (byte) 4);
            presentFragment(uh4Var);
        }
    }

    public final void q0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            qh7 qh7Var = this.r;
            Spannable D5 = ca7.D5(ay3.m(qh7Var.b, titleFontMetricsInt, false, null, 0), qh7Var.c, titleFontMetricsInt, false);
            qta qtaVar = this.simpleActionBar;
            qtaVar.getClass();
            r63 r63Var = r63.h;
            if (!qtaVar.N()) {
                qtaVar.setTitle(D5);
                return;
            } else {
                qtaVar.c.e(D5, true, 220L, r63Var);
                return;
            }
        }
        finishFragment();
    }

    public final void r0() {
        int i;
        int i2;
        this.y = !this.y;
        ni4 ni4Var = this.K;
        if (ni4Var != null) {
            lj ljVar = ni4Var.r;
            String str = null;
            if (o0(this.x)) {
                if (this.y) {
                    i2 = 2131750694;
                } else {
                    i2 = 2131750693;
                }
                str = jh6.M0(i2, null);
            }
            ljVar.setText(str);
        }
        pm.r(this.currentAccount, this.y);
        m0(true);
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            int i3 = 26;
            if (qtaVar.getTitleTextView() != null) {
                kua titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                kua titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void s0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.M;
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
                    qh7 qh7Var = this.r;
                    int i2 = qh7Var.g;
                    int i3 = li7.w5;
                    qh7Var.g = i2 & (-513);
                }
                D0();
            }
        }
    }

    public final void t0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.M;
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
        D0();
    }

    public final void u0(int i, boolean z) {
        qh7 qh7Var;
        if (!this.T && (qh7Var = this.r) != null && qh7Var.c() && qh7Var.e()) {
            this.T = true;
            this.U = new b94(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.U.run();
                this.U = null;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                u0(size, true);
            } else if (i > 0) {
                u0(i, false);
            }
        } else if (size > 0) {
            u0(size, false);
        }
    }

    public final void x0() {
        xl5 xl5Var = this.S;
        if (xl5Var != null) {
            xl5Var.f(true);
            this.S = null;
        }
        z0(new zh4(this, (byte) 0), true);
    }

    public final void z0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        A0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new g04(this, runnable, (byte) 29));
    }
}

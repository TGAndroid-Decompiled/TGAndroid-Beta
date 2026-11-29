package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class ya2 extends e implements kp7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public g76 H;
    public tnb I;
    public job J;
    public kfa K;
    public xa2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public rf1 P;
    public ArrayList Q;
    public LinearLayout R;
    public fh5 S;
    public xnb T;
    public job U;
    public ua2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public qa2 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public job d;
    public boolean d0;
    public fh5 e;
    public boolean e0;
    public fh5 f;
    public kfa f0;
    public ArrayList g0;
    public sa2 h;
    public tc6 h0;
    public int i0;
    public String j0;
    public zy1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public wu5 q0;
    public hoa r;
    public la2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public w49 w;
    public w49 x;
    public LinearLayout y;

    public static wqb Z(ya2 ya2Var) {
        return ya2Var.resourceProvider;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.h7));
        hashSet.add(Integer.valueOf(brb.g7));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.w6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
    }

    public final void b0() {
        boolean z;
        hoa hoaVar = this.r;
        if (!this.W && this.b.length() <= 0) {
            ArrayList arrayList = this.O;
            z = false;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList.get(i);
                    if (tL_username == null || !tL_username.active || TextUtils.isEmpty(tL_username.username)) {
                    }
                }
            }
            hoaVar.a(z, true);
        }
        z = true;
        hoaVar.a(z, true);
    }

    public final void c0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        zy1 zy1Var = this.k0;
        if (zy1Var != null) {
            hm.r(zy1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        boolean z = this.b0;
                        sa2 sa2Var = this.h;
                        if (z) {
                            sa2Var.setText(nd6.M0(2131748627, null));
                        } else {
                            sa2Var.setText(nd6.M0(2131748626, null));
                        }
                        this.h.setTextColorByKey(brb.p7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(nd6.M0(2131748631, null));
                        this.h.setTextColorByKey(brb.p7);
                        return;
                    }
                }
            } else {
                this.h.setText(nd6.M0(2131748631, null));
                this.h.setTextColorByKey(brb.p7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            sa2 sa2Var2 = this.h;
            if (length > 32) {
                sa2Var2.setText(nd6.M0(2131748630, null));
                this.h.setTextColorByKey(brb.p7);
                return;
            }
            sa2Var2.setText(nd6.M0(2131748644, null));
            this.h.setTextColorByKey(brb.F6);
            this.j0 = str;
            zy1 zy1Var2 = new zy1(this, str, (byte) 28);
            this.k0 = zy1Var2;
            hm.d3(zy1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        sa2 sa2Var3 = this.h;
        if (z2) {
            sa2Var3.setText(nd6.M0(2131748629, null));
        } else {
            sa2Var3.setText(nd6.M0(2131748628, null));
        }
        this.h.setTextColorByKey(brb.p7);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setActionBarMenuOnItemClick(new pa2(this, context));
        this.r = this.simpleActionBar.u(nd6.M0(2131745642, null));
        this.n = new u1(context, (byte) 9);
        this.a = new qa2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, dve.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(nd6.M0(2131743553, null));
        } else {
            boolean z3 = this.b0;
            eoa eoaVar = this.simpleActionBar;
            if (z3) {
                eoaVar.setTitle(nd6.M0(2131752231, null));
            } else {
                eoaVar.setTitle(nd6.M0(2131749122, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, dve.o(-1, -2));
        fh5 fh5Var = new fh5(context, 23);
        this.f = fh5Var;
        fh5Var.setHeight(46);
        boolean z4 = this.b0;
        fh5 fh5Var2 = this.f;
        if (z4) {
            fh5Var2.setText(nd6.M0(2131752209, null));
        } else {
            fh5Var2.setText(nd6.M0(2131749113, null));
        }
        this.s.addView(this.f);
        w49 w49Var = new w49(context, false);
        this.x = w49Var;
        if (this.b0) {
            w49Var.b(nd6.M0(2131752267, null), nd6.M0(2131752266, null), false, this.W);
        } else {
            w49Var.b(nd6.M0(2131748363, null), nd6.M0(2131748362, null), false, this.W);
        }
        this.s.addView(this.x, dve.o(-1, -2));
        this.x.setOnClickListener(new oa2(this, (byte) 1));
        w49 w49Var2 = new w49(context, false);
        this.w = w49Var2;
        if (this.b0) {
            w49Var2.b(nd6.M0(2131752256, null), nd6.M0(2131752253, null), false, !this.W);
        } else {
            w49Var2.b(nd6.M0(2131748360, null), nd6.M0(2131748359, null), false, !this.W);
        }
        this.s.addView(this.w, dve.o(-1, -2));
        this.w.setOnClickListener(new oa2(this, (byte) 2));
        kfa kfaVar = new kfa(context, (mk9) null);
        this.K = kfaVar;
        this.n.addView(kfaVar, dve.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, dve.o(-1, -2));
        fh5 fh5Var3 = new fh5(context, 23);
        this.e = fh5Var3;
        this.E.addView(fh5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, dve.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = brb.H6;
        asb.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = brb.G6;
        asb.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, dve.o(-2, 36));
        l7 l7Var = new l7((byte) 1, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        asb.D(this.b, i4, null);
        asb.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(nd6.M0(2131752199, null));
        asb.v(this.b, i5, null);
        this.b.setCursorSize(hm.L(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, dve.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 12));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, dve.o(-1, -2));
        g76 g76Var = new g76(context, this, null, true, de2.T(this.Y));
        this.H = g76Var;
        g76Var.setDelegate(new ra2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        sa2 sa2Var = new sa2(this, context, this.resourceProvider);
        this.h = sa2Var;
        sa2Var.setBottomPadding(6);
        this.n.addView(this.h, dve.o(-2, -2));
        job jobVar = new job(12, this.resourceProvider, context);
        this.d = jobVar;
        jobVar.setImportantForAccessibility(1);
        this.n.addView(this.d, dve.o(-1, -2));
        tc6 tc6Var = new tc6(context);
        this.h0 = tc6Var;
        this.n.addView(tc6Var, dve.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, dve.o(-1, -2));
        kfa kfaVar2 = new kfa(context, (mk9) null);
        this.f0 = kfaVar2;
        this.n.addView(kfaVar2, dve.o(-1, -2));
        u1 u1Var = this.n;
        xa2 xa2Var = new xa2(this, context);
        this.L = xa2Var;
        u1Var.addView(xa2Var, dve.o(-1, -2));
        xa2 xa2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        xa2Var2.setVisibility(i);
        tnb tnbVar = new tnb(context);
        this.I = tnbVar;
        tnbVar.o(2131232210, nd6.M0(2131748417, null), false);
        this.I.setOnClickListener(new oa2(this, (byte) 3));
        this.n.addView(this.I, dve.o(-1, -2));
        job jobVar2 = new job(12, this.resourceProvider, context);
        this.J = jobVar2;
        this.n.addView(jobVar2, dve.o(-1, -2));
        ua2 ua2Var = new ua2(this, context, this.Y, context);
        this.V = ua2Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        ua2Var.c(z);
        ua2 ua2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        job jobVar3 = ua2Var2.e;
        boolean V = de2.V(ua2Var2.n);
        boolean t0 = de2.t0(ua2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + fh3.q(ye7.t1(aec.t0).Y1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752235;
            } else if (t0) {
                i3 = 2131749124;
            } else {
                i3 = 2131749127;
            }
            jobVar3.setText(hm.M2(nd6.a0(null, null, i3, str), brb.Zl, null, new hi5(chatFull2, this, (byte) 15), false));
        } else {
            if (V) {
                i2 = 2131752236;
            } else if (t0) {
                i2 = 2131749125;
            } else {
                i2 = 2131749128;
            }
            jobVar3.setText(nd6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        fh5 fh5Var4 = new fh5(context, 23);
        this.S = fh5Var4;
        fh5Var4.setHeight(46);
        this.S.setText(nd6.M0(2131745559, null));
        this.R.addView(this.S, dve.o(-1, -2));
        xnb xnbVar = new xnb(context);
        this.T = xnbVar;
        xnbVar.f(nd6.M0(2131745757, null), this.c0, false);
        this.T.setOnClickListener(new oa2(this, (byte) 4));
        this.R.addView(this.T, dve.o(-1, -2));
        this.U = new job(12, this.resourceProvider, context);
        if (this.b0 && !de2.n0(this.Y)) {
            this.U.setText(nd6.M0(2131745756, null));
        } else {
            this.U.setText(nd6.M0(2131745755, null));
        }
        this.R.addView(this.U, dve.o(-1, -2));
        String K = de2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        h0();
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().k1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new t91((byte) 3, this, z)), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                h0();
            }
        } else if (i == op7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                qm5 qm5Var = this.parentLayout;
                if (qm5Var != null && qm5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        hm.d3(this.r0, 200L);
        if (getParentActivity() != null) {
            String K = de2.K(this.Y, true);
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        hm.z3(this.h);
                        g0(false);
                        return;
                    }
                }
            }
            String str = "";
            if (K == null) {
                K = "";
            }
            if (!this.W) {
                str = this.b.getText().toString();
            }
            if (!K.equals(str)) {
                if (!de2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new ih7(this) {
                        public final ya2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            ya2 ya2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        ya2Var.a0 = j;
                                        ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j));
                                        ya2Var.e0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        ya2Var.a0 = j;
                                        ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j));
                                        ya2Var.e0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        ya2Var.a0 = j;
                                        ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j));
                                        ye7 messagesController = ya2Var.getMessagesController();
                                        long j2 = -ya2Var.a0;
                                        TLRPC.Chat chat = ya2Var.Y;
                                        boolean z2 = ya2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        ya2Var.e0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                ye7 messagesController = getMessagesController();
                long j = this.a0;
                la2 la2Var = new la2(this, (byte) 1);
                la2 la2Var2 = new la2(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.i1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new zb7(messagesController, j, str, la2Var, this, tL_channels_updateUsername, la2Var2), 64);
                return;
            }
            if (this.W && (arrayList = this.Y.usernames) != null && !arrayList.isEmpty()) {
                if (this.t0) {
                    z = false;
                } else {
                    this.t0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.Y.usernames.size(); i++) {
                        TLRPC.TL_username tL_username = this.Y.usernames.get(i);
                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        TLRPC.TL_channels_deactivateAllUsernames tL_channels_deactivateAllUsernames = new TLRPC.TL_channels_deactivateAllUsernames();
                        tL_channels_deactivateAllUsernames.channel = ye7.j1(this.Y);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new ka2(this, (byte) 2));
                    } else {
                        this.t0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!de2.T(chat)) {
                        g0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new ih7(this) {
                            public final ya2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                ya2 ya2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            ya2Var.a0 = j2;
                                            ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j2));
                                            ya2Var.e0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            ya2Var.a0 = j2;
                                            ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j2));
                                            ya2Var.e0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            ya2Var.a0 = j2;
                                            ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j2));
                                            ye7 messagesController2 = ya2Var.getMessagesController();
                                            long j22 = -ya2Var.a0;
                                            TLRPC.Chat chat2 = ya2Var.Y;
                                            boolean z22 = ya2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            ya2Var.e0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    ye7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.s5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !de2.T(this.Y)) {
                        ua2 ua2Var = this.V;
                        if (ua2Var.f || ua2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new ih7(this) {
                                public final ya2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    ya2 ya2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                ya2Var.a0 = j22;
                                                ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j22));
                                                ya2Var.e0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                ya2Var.a0 = j22;
                                                ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j22));
                                                ya2Var.e0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                ya2Var.a0 = j22;
                                                ya2Var.Y = ya2Var.getMessagesController().N0(Long.valueOf(j22));
                                                ye7 messagesController22 = ya2Var.getMessagesController();
                                                long j222 = -ya2Var.a0;
                                                TLRPC.Chat chat22 = ya2Var.Y;
                                                boolean z22 = ya2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                ya2Var.e0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            }, null);
                            return;
                        }
                    }
                    if (this.Y.join_to_send != this.V.f) {
                        ye7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.i1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new e85(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        ye7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.r5(j4, 0L, z5, this.X, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void f0() {
        if (getParentActivity() == null) {
            return;
        }
        j66 j66Var = new j66(2, this.currentAccount, null, getParentActivity(), this);
        j66Var.q2 = this.b0;
        j66Var.C2 = new la2(this, (byte) 0);
        showDialog(j66Var);
    }

    public final void g0(boolean z) {
        if (!z) {
            hm.r(this.r0);
        }
        hoa hoaVar = this.r;
        if (hoaVar != null) {
            hoaVar.b(z);
        }
    }

    @Override
    public final g1a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = brb.i6;
        arrayList.add(new csb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb((View) null, 4, new Class[]{rpb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = brb.d6;
        arrayList.add(new csb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.T, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        arrayList.add(new csb(this.T, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.N6));
        arrayList.add(new csb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.h0, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, brb.h6));
        arrayList.add(new csb(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        return arrayList;
    }

    public final void h0() {
        int i;
        String M0;
        int i2;
        int i3;
        int L;
        String str;
        int i4;
        int i5;
        int i6;
        String M02;
        int i7;
        if (this.K == null) {
            return;
        }
        int i8 = 8;
        if (!this.W && !this.d0 && getUserConfig().p()) {
            this.d.setText(nd6.M0(2131752482, null));
            job jobVar = this.d;
            int i9 = brb.p7;
            jobVar.setTag(Integer.valueOf(i9));
            asb.X(this.d.getTextView(), i9, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            tc6 tc6Var = this.h0;
            if (z) {
                tc6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                tc6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            job jobVar2 = this.d;
            int i10 = brb.B6;
            jobVar2.setTag(Integer.valueOf(i10));
            asb.X(this.d.getTextView(), i10, null);
            boolean z2 = this.o0;
            kfa kfaVar = this.K;
            if (z2) {
                kfaVar.setVisibility(8);
            } else {
                kfaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z3 = this.b0;
            job jobVar3 = this.d;
            boolean z4 = this.W;
            if (z3) {
                if (z4) {
                    i6 = 2131752265;
                } else {
                    i6 = 2131752200;
                }
                jobVar3.setText(nd6.M0(i6, null));
                fh5 fh5Var = this.e;
                if (this.W) {
                    M02 = nd6.M0(2131752343, null);
                } else {
                    M02 = nd6.M0(2131752325, null);
                }
                fh5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748361;
                } else {
                    i = 2131748358;
                }
                jobVar3.setText(nd6.M0(i, null));
                fh5 fh5Var2 = this.e;
                if (this.W) {
                    M0 = nd6.M0(2131752343, null);
                } else {
                    M0 = nd6.M0(2131752325, null);
                }
                fh5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.F;
            if (this.W) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.G;
            if (this.W) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            LinearLayout linearLayout3 = this.E;
            if (this.W) {
                L = 0;
            } else {
                L = hm.L(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, L);
            g76 g76Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            g76Var.setLink(str);
            this.H.c(this.m0, this.a0);
            sa2 sa2Var = this.h;
            if (!this.W && sa2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            sa2Var.setVisibility(i4);
            TLRPC.ChatFull O0 = getMessagesController().O0(this.a0);
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.a0));
            job jobVar4 = this.J;
            if (O0 != null && O0.paid_media_allowed && de2.V(N0)) {
                i5 = 2131748415;
            } else {
                i5 = 2131748416;
            }
            jobVar4.setText(nd6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        ua2 ua2Var = this.V;
        if (ua2Var != null) {
            if (this.b0 && !this.W) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            ua2Var.setVisibility(i7);
            ua2 ua2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.b0) {
                z5 = false;
            }
            ua2Var2.c(z5);
        }
        xa2 xa2Var = this.L;
        if (xa2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            }
            xa2Var.setVisibility(i8);
        }
        b0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        l7 l7Var;
        super.onBecomeFullyVisible();
        if (this.o0 && (l7Var = this.b) != null) {
            l7Var.requestFocus();
            hm.E3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.T);
        getNotificationCenter().n(this, op7.y1);
        hm.y2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        hm.V2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            g76 g76Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            g76Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            tc6 tc6Var = this.h0;
            if (tc6Var != null && tc6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(brb.w0(null, brb.h6, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof kb) {
                        kb kbVar = (kb) childAt;
                        kbVar.d.p(kbVar.f);
                        kbVar.a.invalidate();
                    }
                }
            }
            wu5 wu5Var = this.q0;
            if (wu5Var != null) {
                wu5Var.updateColors();
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

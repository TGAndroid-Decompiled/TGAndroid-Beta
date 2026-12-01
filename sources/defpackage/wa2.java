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
public final class wa2 extends e implements gr7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public l86 H;
    public spb I;
    public iqb J;
    public lha K;
    public va2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public ff1 P;
    public ArrayList Q;
    public LinearLayout R;
    public li5 S;
    public wpb T;
    public iqb U;
    public sa2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public oa2 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public iqb d;
    public boolean d0;
    public li5 e;
    public boolean e0;
    public li5 f;
    public lha f0;
    public ArrayList g0;
    public qa2 h;
    public zd6 h0;
    public int i0;
    public String j0;
    public sy1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public cw5 q0;
    public kqa r;
    public ja2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public u69 w;
    public u69 x;
    public LinearLayout y;

    public static vsb Y(wa2 wa2Var) {
        return wa2Var.resourceProvider;
    }

    public final void a0() {
        boolean z;
        kqa kqaVar = this.r;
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
            kqaVar.a(z, true);
        }
        z = true;
        kqaVar.a(z, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.m6));
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.y6));
        hashSet.add(Integer.valueOf(zsb.J6));
        hashSet.add(Integer.valueOf(zsb.z6));
        hashSet.add(Integer.valueOf(zsb.h7));
        hashSet.add(Integer.valueOf(zsb.g7));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.w6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
    }

    public final void b0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        sy1 sy1Var = this.k0;
        if (sy1Var != null) {
            gl.r(sy1Var);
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
                        qa2 qa2Var = this.h;
                        if (z) {
                            qa2Var.setText(ue6.M0(2131748651, null));
                        } else {
                            qa2Var.setText(ue6.M0(2131748650, null));
                        }
                        this.h.setTextColorByKey(zsb.p7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(ue6.M0(2131748655, null));
                        this.h.setTextColorByKey(zsb.p7);
                        return;
                    }
                }
            } else {
                this.h.setText(ue6.M0(2131748655, null));
                this.h.setTextColorByKey(zsb.p7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            qa2 qa2Var2 = this.h;
            if (length > 32) {
                qa2Var2.setText(ue6.M0(2131748654, null));
                this.h.setTextColorByKey(zsb.p7);
                return;
            }
            qa2Var2.setText(ue6.M0(2131748668, null));
            this.h.setTextColorByKey(zsb.F6);
            this.j0 = str;
            sy1 sy1Var2 = new sy1(this, str, (byte) 26);
            this.k0 = sy1Var2;
            gl.e3(sy1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        qa2 qa2Var3 = this.h;
        if (z2) {
            qa2Var3.setText(ue6.M0(2131748653, null));
        } else {
            qa2Var3.setText(ue6.M0(2131748652, null));
        }
        this.h.setTextColorByKey(zsb.p7);
    }

    public final void c0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new e91((byte) 3, this, z)), this.classGuid);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new na2(this, context));
        this.r = this.simpleActionBar.C(1, ue6.M0(2131745666, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new oa2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, rxe.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(ue6.M0(2131743577, null));
        } else {
            boolean z3 = this.b0;
            hqa hqaVar = this.simpleActionBar;
            if (z3) {
                hqaVar.setTitle(ue6.M0(2131752255, null));
            } else {
                hqaVar.setTitle(ue6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, rxe.o(-1, -2));
        li5 li5Var = new li5(context, 23);
        this.f = li5Var;
        li5Var.setHeight(46);
        boolean z4 = this.b0;
        li5 li5Var2 = this.f;
        if (z4) {
            li5Var2.setText(ue6.M0(2131752233, null));
        } else {
            li5Var2.setText(ue6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        u69 u69Var = new u69(context, false);
        this.x = u69Var;
        if (this.b0) {
            u69Var.b(ue6.M0(2131752291, null), ue6.M0(2131752290, null), false, this.W);
        } else {
            u69Var.b(ue6.M0(2131748387, null), ue6.M0(2131748386, null), false, this.W);
        }
        this.s.addView(this.x, rxe.o(-1, -2));
        this.x.setOnClickListener(new ma2(this, (byte) 1));
        u69 u69Var2 = new u69(context, false);
        this.w = u69Var2;
        if (this.b0) {
            u69Var2.b(ue6.M0(2131752280, null), ue6.M0(2131752277, null), false, !this.W);
        } else {
            u69Var2.b(ue6.M0(2131748384, null), ue6.M0(2131748383, null), false, !this.W);
        }
        this.s.addView(this.w, rxe.o(-1, -2));
        this.w.setOnClickListener(new ma2(this, (byte) 2));
        lha lhaVar = new lha(context, (jm9) null);
        this.K = lhaVar;
        this.n.addView(lhaVar, rxe.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, rxe.o(-1, -2));
        li5 li5Var3 = new li5(context, 23);
        this.e = li5Var3;
        this.E.addView(li5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, rxe.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = zsb.H6;
        xtb.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = zsb.G6;
        xtb.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, rxe.o(-2, 36));
        l7 l7Var = new l7((byte) 1, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        xtb.D(this.b, i4, null);
        xtb.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(ue6.M0(2131752223, null));
        xtb.v(this.b, i5, null);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, rxe.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, rxe.o(-1, -2));
        l86 l86Var = new l86(context, this, null, true, ae2.T(this.Y));
        this.H = l86Var;
        l86Var.setDelegate(new pa2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        qa2 qa2Var = new qa2(this, context, this.resourceProvider);
        this.h = qa2Var;
        qa2Var.setBottomPadding(6);
        this.n.addView(this.h, rxe.o(-2, -2));
        iqb iqbVar = new iqb(12, this.resourceProvider, context);
        this.d = iqbVar;
        iqbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, rxe.o(-1, -2));
        zd6 zd6Var = new zd6(context);
        this.h0 = zd6Var;
        this.n.addView(zd6Var, rxe.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, rxe.o(-1, -2));
        lha lhaVar2 = new lha(context, (jm9) null);
        this.f0 = lhaVar2;
        this.n.addView(lhaVar2, rxe.o(-1, -2));
        u1 u1Var = this.n;
        va2 va2Var = new va2(this, context);
        this.L = va2Var;
        u1Var.addView(va2Var, rxe.o(-1, -2));
        va2 va2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        va2Var2.setVisibility(i);
        spb spbVar = new spb(context);
        this.I = spbVar;
        spbVar.o(2131232212, ue6.M0(2131748441, null), false);
        this.I.setOnClickListener(new ma2(this, (byte) 3));
        this.n.addView(this.I, rxe.o(-1, -2));
        iqb iqbVar2 = new iqb(12, this.resourceProvider, context);
        this.J = iqbVar2;
        this.n.addView(iqbVar2, rxe.o(-1, -2));
        sa2 sa2Var = new sa2(this, context, this.Y, context);
        this.V = sa2Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        sa2Var.c(z);
        sa2 sa2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        iqb iqbVar3 = sa2Var2.e;
        boolean V = ae2.V(sa2Var2.n);
        boolean t0 = ae2.t0(sa2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + bh3.q(fg7.s1(yfc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752259;
            } else if (t0) {
                i3 = 2131749148;
            } else {
                i3 = 2131749151;
            }
            iqbVar3.setText(gl.N2(ue6.a0(null, null, i3, str), zsb.Zl, null, new tj5(chatFull2, this, (byte) 14), false));
        } else {
            if (V) {
                i2 = 2131752260;
            } else if (t0) {
                i2 = 2131749149;
            } else {
                i2 = 2131749152;
            }
            iqbVar3.setText(ue6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        li5 li5Var4 = new li5(context, 23);
        this.S = li5Var4;
        li5Var4.setHeight(46);
        this.S.setText(ue6.M0(2131745583, null));
        this.R.addView(this.S, rxe.o(-1, -2));
        wpb wpbVar = new wpb(context);
        this.T = wpbVar;
        wpbVar.f(ue6.M0(2131745781, null), this.c0, false);
        this.T.setOnClickListener(new ma2(this, (byte) 4));
        this.R.addView(this.T, rxe.o(-1, -2));
        this.U = new iqb(12, this.resourceProvider, context);
        if (this.b0 && !ae2.n0(this.Y)) {
            this.U.setText(ue6.M0(2131745780, null));
        } else {
            this.U.setText(ue6.M0(2131745779, null));
        }
        this.R.addView(this.U, rxe.o(-1, -2));
        String K = ae2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        g0();
        return this.fragmentView;
    }

    public final void d0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        gl.e3(this.r0, 200L);
        if (getParentActivity() != null) {
            String K = ae2.K(this.Y, true);
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        gl.A3(this.h);
                        f0(false);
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
                if (!ae2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new pi7(this) {
                        public final wa2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            wa2 wa2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        wa2Var.a0 = j;
                                        wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j));
                                        wa2Var.d0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        wa2Var.a0 = j;
                                        wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j));
                                        wa2Var.d0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        wa2Var.a0 = j;
                                        wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j));
                                        fg7 messagesController = wa2Var.getMessagesController();
                                        long j2 = -wa2Var.a0;
                                        TLRPC.Chat chat = wa2Var.Y;
                                        boolean z2 = wa2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.r5(j2, 0, z2, null);
                                        wa2Var.d0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                fg7 messagesController = getMessagesController();
                long j = this.a0;
                ja2 ja2Var = new ja2(this, (byte) 1);
                ja2 ja2Var2 = new ja2(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new fd7(messagesController, j, str, ja2Var, this, tL_channels_updateUsername, ja2Var2), 64);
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
                        tL_channels_deactivateAllUsernames.channel = fg7.i1(this.Y);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new ia2(this, (byte) 2));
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
                    if (!ae2.T(chat)) {
                        f0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new pi7(this) {
                            public final wa2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                wa2 wa2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            wa2Var.a0 = j2;
                                            wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j2));
                                            wa2Var.d0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            wa2Var.a0 = j2;
                                            wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j2));
                                            wa2Var.d0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            wa2Var.a0 = j2;
                                            wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j2));
                                            fg7 messagesController2 = wa2Var.getMessagesController();
                                            long j22 = -wa2Var.a0;
                                            TLRPC.Chat chat2 = wa2Var.Y;
                                            boolean z22 = wa2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.r5(j22, 0, z22, null);
                                            wa2Var.d0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    fg7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.r5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !ae2.T(this.Y)) {
                        sa2 sa2Var = this.V;
                        if (sa2Var.f || sa2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new pi7(this) {
                                public final wa2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    wa2 wa2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                wa2Var.a0 = j22;
                                                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j22));
                                                wa2Var.d0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                wa2Var.a0 = j22;
                                                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j22));
                                                wa2Var.d0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                wa2Var.a0 = j22;
                                                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j22));
                                                fg7 messagesController22 = wa2Var.getMessagesController();
                                                long j222 = -wa2Var.a0;
                                                TLRPC.Chat chat22 = wa2Var.Y;
                                                boolean z22 = wa2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.r5(j222, 0, z22, null);
                                                wa2Var.d0();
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
                        fg7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new k95(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        fg7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.q5(j4, 0L, z5, this.X, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == kr7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                g0();
            }
        } else if (i == kr7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                wn5 wn5Var = this.parentLayout;
                if (wn5Var != null && wn5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0() {
        if (getParentActivity() == null) {
            return;
        }
        o76 o76Var = new o76(2, this.currentAccount, null, getParentActivity(), this);
        o76Var.m2 = this.b0;
        o76Var.y2 = new ja2(this, (byte) 0);
        showDialog(o76Var);
    }

    public final void f0(boolean z) {
        if (!z) {
            gl.r(this.r0);
        }
        kqa kqaVar = this.r;
        if (kqaVar != null) {
            kqaVar.b(z);
        }
    }

    public final void g0() {
        int i;
        String M0;
        int i2;
        int i3;
        int M;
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
            this.d.setText(ue6.M0(2131752506, null));
            iqb iqbVar = this.d;
            int i9 = zsb.p7;
            iqbVar.setTag(Integer.valueOf(i9));
            xtb.X(this.d.getTextView(), i9, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            zd6 zd6Var = this.h0;
            if (z) {
                zd6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                zd6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            iqb iqbVar2 = this.d;
            int i10 = zsb.B6;
            iqbVar2.setTag(Integer.valueOf(i10));
            xtb.X(this.d.getTextView(), i10, null);
            boolean z2 = this.o0;
            lha lhaVar = this.K;
            if (z2) {
                lhaVar.setVisibility(8);
            } else {
                lhaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z3 = this.b0;
            iqb iqbVar3 = this.d;
            boolean z4 = this.W;
            if (z3) {
                if (z4) {
                    i6 = 2131752289;
                } else {
                    i6 = 2131752224;
                }
                iqbVar3.setText(ue6.M0(i6, null));
                li5 li5Var = this.e;
                if (this.W) {
                    M02 = ue6.M0(2131752367, null);
                } else {
                    M02 = ue6.M0(2131752349, null);
                }
                li5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748385;
                } else {
                    i = 2131748382;
                }
                iqbVar3.setText(ue6.M0(i, null));
                li5 li5Var2 = this.e;
                if (this.W) {
                    M0 = ue6.M0(2131752367, null);
                } else {
                    M0 = ue6.M0(2131752349, null);
                }
                li5Var2.setText(M0);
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
                M = 0;
            } else {
                M = gl.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            l86 l86Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            l86Var.setLink(str);
            this.H.c(this.m0, this.a0);
            qa2 qa2Var = this.h;
            if (!this.W && qa2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            qa2Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.a0));
            iqb iqbVar4 = this.J;
            if (N0 != null && N0.paid_media_allowed && ae2.V(M03)) {
                i5 = 2131748439;
            } else {
                i5 = 2131748440;
            }
            iqbVar4.setText(ue6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        sa2 sa2Var = this.V;
        if (sa2Var != null) {
            if (this.b0 && !this.W) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            sa2Var.setVisibility(i7);
            sa2 sa2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.b0) {
                z5 = false;
            }
            sa2Var2.c(z5);
        }
        va2 va2Var = this.L;
        if (va2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            }
            va2Var.setVisibility(i8);
        }
        a0();
    }

    @Override
    public final e3a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = zsb.i6;
        arrayList.add(new ztb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb((View) null, 4, new Class[]{qrb.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, zsb.p7));
        arrayList.add(new ztb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = zsb.d6;
        arrayList.add(new ztb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(this.T, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.M6));
        arrayList.add(new ztb(this.T, 0, new Class[]{wpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, zsb.N6));
        arrayList.add(new ztb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(this.h0, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ytb) null, zsb.h6));
        arrayList.add(new ztb(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i));
        return arrayList;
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
            gl.F3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, kr7.T);
        getNotificationCenter().n(this, kr7.y1);
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            l86 l86Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            l86Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            zd6 zd6Var = this.h0;
            if (zd6Var != null && zd6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(zsb.w0(null, zsb.h6, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof jb) {
                        jb jbVar = (jb) childAt;
                        jbVar.d.p(jbVar.f);
                        jbVar.a.invalidate();
                    }
                }
            }
            cw5 cw5Var = this.q0;
            if (cw5Var != null) {
                cw5Var.updateColors();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

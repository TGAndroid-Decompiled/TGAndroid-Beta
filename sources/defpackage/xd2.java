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
import org.telegram.tlgen.TLMethod_channels_deactivateAllUsernames;
import org.telegram.tlgen.TLMethod_channels_toggleJoinToSend;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class xd2 extends e implements r28 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public ni6 K;
    public w3c L;
    public m4c M;
    public qua N;
    public wd2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public uh1 S;
    public final ArrayList T;
    public LinearLayout U;
    public tr5 V;
    public a4c W;
    public m4c X;
    public td2 Y;
    public boolean Z;
    public pd2 a;
    public boolean a0;
    public n7 b;
    public TLRPC.Chat b0;
    public EditTextBoldCursor c;
    public TLRPC.ChatFull c0;
    public m4c d;
    public long d0;
    public tr5 e;
    public boolean e0;
    public tr5 f;
    public boolean f0;
    public boolean g0;
    public rd2 h;
    public boolean h0;
    public qua i0;
    public final ArrayList j0;
    public zn6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public a12 n0;
    public boolean o0;
    public TLRPC.TL_chatInviteExported p0;
    public boolean q0;
    public y3b r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public x56 t0;
    public boolean u0;
    public final kd2 v0;
    public bj9 w;
    public Boolean w0;
    public bj9 x;
    public boolean x0;
    public LinearLayout y;

    public xd2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new kd2(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static z6c g0(xd2 xd2Var) {
        return xd2Var.resourceProvider;
    }

    public static boolean l0(TLRPC.Chat chat) {
        ArrayList<TLRPC.TL_username> arrayList;
        if (chat != null && (arrayList = chat.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.TL_username tL_username = arrayList.get(i);
                i++;
                TLRPC.TL_username tL_username2 = tL_username;
                if (tL_username2 != null && !tL_username2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.g6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.D6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.q6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new od2(this, context));
        if (!this.u0) {
            this.r = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        }
        this.n = new t1(context, (byte) 9);
        this.a = new pd2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, eff.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.u0;
        boolean z3 = this.r0;
        if (z2) {
            this.simpleActionBar.setTitle(uo6.M0(2131752372, null));
        } else if (z3) {
            this.simpleActionBar.setTitle(uo6.M0(2131743379, null));
        } else {
            boolean z4 = this.e0;
            v3b v3bVar = this.simpleActionBar;
            if (z4) {
                v3bVar.setTitle(uo6.M0(2131752222, null));
            } else {
                v3bVar.setTitle(uo6.M0(2131749042, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, eff.o(-1, -2));
        tr5 tr5Var = new tr5(context, 23);
        this.f = tr5Var;
        tr5Var.setHeight(46);
        boolean z5 = this.e0;
        tr5 tr5Var2 = this.f;
        if (z5) {
            tr5Var2.setText(uo6.M0(2131752200, null));
        } else {
            tr5Var2.setText(uo6.M0(2131749033, null));
        }
        this.s.addView(this.f);
        bj9 bj9Var = new bj9(context, false);
        this.x = bj9Var;
        if (this.e0) {
            bj9Var.b(uo6.M0(2131752258, null), uo6.M0(2131752257, null), false, this.Z);
        } else {
            bj9Var.b(uo6.M0(2131748280, null), uo6.M0(2131748279, null), false, this.Z);
        }
        this.s.addView(this.x, eff.o(-1, -2));
        this.x.setOnClickListener(new nd2(this, (byte) 1));
        bj9 bj9Var2 = new bj9(context, false);
        this.w = bj9Var2;
        if (this.e0) {
            bj9Var2.b(uo6.M0(2131752247, null), uo6.M0(2131752244, null), false, !this.Z);
        } else {
            bj9Var2.b(uo6.M0(2131748277, null), uo6.M0(2131748276, null), false, !this.Z);
        }
        this.s.addView(this.w, eff.o(-1, -2));
        this.w.setOnClickListener(new nd2(this, (byte) 2));
        qua quaVar = new qua(context, (hd9) null);
        this.N = quaVar;
        this.n.addView(quaVar, eff.o(-1, -2));
        if (z3) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, eff.o(-1, -2));
        tr5 tr5Var3 = new tr5(context, 23);
        this.e = tr5Var3;
        this.H.addView(tr5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, eff.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = d7c.B6;
        f8c.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = d7c.A6;
        f8c.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, eff.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        f8c.D(this.b, i4, null);
        f8c.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(uo6.M0(2131752190, null));
        f8c.v(this.b, i5, null);
        this.b.setCursorSize(cn.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, eff.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, eff.o(-1, -2));
        ni6 ni6Var = new ni6(context, this, null, true, fh2.T(this.b0));
        this.K = ni6Var;
        ni6Var.setDelegate(new qd2(this, context));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        rd2 rd2Var = new rd2(this, context, this.resourceProvider);
        this.h = rd2Var;
        rd2Var.setBottomPadding(6);
        this.n.addView(this.h, eff.o(-2, -2));
        m4c m4cVar = new m4c(12, this.resourceProvider, context);
        this.d = m4cVar;
        m4cVar.setImportantForAccessibility(1);
        this.n.addView(this.d, eff.o(-1, -2));
        zn6 zn6Var = new zn6(context);
        this.k0 = zn6Var;
        this.n.addView(zn6Var, eff.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, eff.o(-1, -2));
        qua quaVar2 = new qua(context, (hd9) null);
        this.i0 = quaVar2;
        this.n.addView(quaVar2, eff.o(-1, -2));
        t1 t1Var = this.n;
        wd2 wd2Var = new wd2(this, context);
        this.O = wd2Var;
        t1Var.addView(wd2Var, eff.o(-1, -2));
        wd2 wd2Var2 = this.O;
        if (!this.Z && !this.R.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        wd2Var2.setVisibility(i);
        w3c w3cVar = new w3c(context);
        this.L = w3cVar;
        w3cVar.o(2131232219, uo6.M0(2131748334, null), false);
        this.L.setOnClickListener(new nd2(this, (byte) 3));
        this.n.addView(this.L, eff.o(-1, -2));
        m4c m4cVar2 = new m4c(12, this.resourceProvider, context);
        this.M = m4cVar2;
        this.n.addView(m4cVar2, eff.o(-1, -2));
        td2 td2Var = new td2(this, context, this.b0, context);
        this.Y = td2Var;
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.e0) {
            z = true;
        } else {
            z = false;
        }
        td2Var.c(z);
        td2 td2Var2 = this.Y;
        TLRPC.ChatFull chatFull2 = this.c0;
        m4c m4cVar3 = td2Var2.e;
        boolean V = fh2.V(td2Var2.n);
        boolean t0 = fh2.t0(td2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + im3.q(cq7.w1(yuc.w0).b2(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752226;
            } else if (t0) {
                i3 = 2131749044;
            } else {
                i3 = 2131749047;
            }
            m4cVar3.setText(cn.Q2(uo6.a0(null, null, i3, str), d7c.Rl, null, new af5(chatFull2, this, (byte) 27), false));
        } else {
            if (V) {
                i2 = 2131752227;
            } else if (t0) {
                i2 = 2131749045;
            } else {
                i2 = 2131749048;
            }
            m4cVar3.setText(uo6.M0(i2, null));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        tr5 tr5Var4 = new tr5(context, 23);
        this.V = tr5Var4;
        tr5Var4.setHeight(46);
        this.V.setText(uo6.M0(2131745425, null));
        this.U.addView(this.V, eff.o(-1, -2));
        a4c a4cVar = new a4c(context);
        this.W = a4cVar;
        a4cVar.f(uo6.M0(2131745623, null), this.f0, false);
        this.W.setOnClickListener(new nd2(this, (byte) 4));
        this.U.addView(this.W, eff.o(-1, -2));
        this.X = new m4c(12, this.resourceProvider, context);
        if (this.e0 && !fh2.n0(this.b0)) {
            this.X.setText(uo6.M0(2131745622, null));
        } else {
            this.X.setText(uo6.M0(2131745621, null));
        }
        this.U.addView(this.X, eff.o(-1, -2));
        String K = fh2.K(this.b0, true);
        if (!this.Z && K != null) {
            this.q0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.q0 = false;
        }
        p0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.d0) {
                this.c0 = chatFull;
                this.p0 = chatFull.exported_invite;
                p0();
            }
        } else if (i == v28.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                dx5 dx5Var = this.parentLayout;
                if (dx5Var != null && dx5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final tfa getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = d7c.c6;
        arrayList.add(new h8c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c((View) null, 4, new Class[]{u5c.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.j7));
        arrayList.add(new h8c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = d7c.X5;
        arrayList.add(new h8c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.W, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.G6));
        arrayList.add(new h8c(this.W, 0, new Class[]{a4c.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.H6));
        arrayList.add(new h8c(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.k0, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        return arrayList;
    }

    public final void i0() {
        boolean z;
        y3b y3bVar = this.r;
        if (y3bVar == null) {
            return;
        }
        if (!this.Z && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.R;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList.get(i);
                    if (tL_username == null || !tL_username.active || TextUtils.isEmpty(tL_username.username)) {
                    }
                }
            }
            y3bVar.a(z, true);
        }
        z = true;
        y3bVar.a(z, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        a12 a12Var = this.n0;
        if (a12Var != null) {
            cn.r(a12Var);
            this.n0 = null;
            this.m0 = null;
            if (this.l0 != 0) {
                getConnectionsManager().cancelRequest(this.l0, true);
            }
        }
        this.o0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        boolean z = this.e0;
                        rd2 rd2Var = this.h;
                        if (z) {
                            rd2Var.setText(uo6.M0(2131748544, null));
                        } else {
                            rd2Var.setText(uo6.M0(2131748543, null));
                        }
                        this.h.setTextColorByKey(d7c.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(uo6.M0(2131748548, null));
                        this.h.setTextColorByKey(d7c.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(uo6.M0(2131748548, null));
                this.h.setTextColorByKey(d7c.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            rd2 rd2Var2 = this.h;
            if (length > 32) {
                rd2Var2.setText(uo6.M0(2131748547, null));
                this.h.setTextColorByKey(d7c.j7);
                return;
            }
            rd2Var2.setText(uo6.M0(2131748561, null));
            this.h.setTextColorByKey(d7c.z6);
            this.m0 = str;
            a12 a12Var2 = new a12(this, str, (byte) 27);
            this.n0 = a12Var2;
            cn.h3(a12Var2, 300L);
            return;
        }
        boolean z2 = this.e0;
        rd2 rd2Var3 = this.h;
        if (z2) {
            rd2Var3.setText(uo6.M0(2131748546, null));
        } else {
            rd2Var3.setText(uo6.M0(2131748545, null));
        }
        this.h.setTextColorByKey(d7c.j7);
    }

    public final void k0(boolean z) {
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
        tLMethod_messages_exportChatInvite.peer = getMessagesController().n1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new tb1((byte) 3, this, z)), this.classGuid);
    }

    public final void m0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        cn.h3(this.v0, 200L);
        if (getParentActivity() != null) {
            String K = fh2.K(this.b0, true);
            if (!this.Z) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cn.D3(this.h);
                        o0(false);
                        return;
                    }
                }
            }
            String str = "";
            if (K == null) {
                K = "";
            }
            if (!this.Z) {
                str = this.b.getText().toString();
            }
            if (!K.equals(str)) {
                if (!fh2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new ks7(this) {
                        public final xd2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            xd2 xd2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        xd2Var.d0 = j;
                                        xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j));
                                        xd2Var.m0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        xd2Var.d0 = j;
                                        xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j));
                                        xd2Var.m0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        xd2Var.d0 = j;
                                        xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j));
                                        cq7 messagesController = xd2Var.getMessagesController();
                                        long j2 = -xd2Var.d0;
                                        TLRPC.Chat chat = xd2Var.b0;
                                        boolean z2 = xd2Var.f0;
                                        chat.noforwards = z2;
                                        messagesController.x5(j2, 0, z2, null);
                                        xd2Var.m0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                cq7 messagesController = getMessagesController();
                long j = this.d0;
                kd2 kd2Var = new kd2(this, (byte) 1);
                kd2 kd2Var2 = new kd2(this, (byte) 2);
                messagesController.getClass();
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                tLMethod_channels_updateUsername.channel = messagesController.j1(j);
                tLMethod_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new zm7(messagesController, j, str, kd2Var, this, tLMethod_channels_updateUsername, kd2Var2), 64);
                return;
            }
            if (this.Z && (arrayList = this.b0.usernames) != null && !arrayList.isEmpty()) {
                if (this.x0) {
                    z = false;
                } else {
                    this.x0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.b0.usernames.size(); i++) {
                        TLRPC.TL_username tL_username = this.b0.usernames.get(i);
                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        TLMethod_channels_deactivateAllUsernames tLMethod_channels_deactivateAllUsernames = new TLMethod_channels_deactivateAllUsernames();
                        tLMethod_channels_deactivateAllUsernames.channel = cq7.k1(this.b0);
                        getConnectionsManager().sendRequest(tLMethod_channels_deactivateAllUsernames, new jd2(this, (byte) 2));
                    } else {
                        this.x0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                TLRPC.Chat chat = this.b0;
                if (chat.noforwards != this.f0) {
                    if (!fh2.T(chat)) {
                        o0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new ks7(this) {
                            public final xd2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                xd2 xd2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            xd2Var.d0 = j2;
                                            xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            xd2Var.m0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            xd2Var.d0 = j2;
                                            xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            xd2Var.m0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            xd2Var.d0 = j2;
                                            xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j2));
                                            cq7 messagesController2 = xd2Var.getMessagesController();
                                            long j22 = -xd2Var.d0;
                                            TLRPC.Chat chat2 = xd2Var.b0;
                                            boolean z22 = xd2Var.f0;
                                            chat2.noforwards = z22;
                                            messagesController2.x5(j22, 0, z22, null);
                                            xd2Var.m0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    cq7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    TLRPC.Chat chat2 = this.b0;
                    boolean z3 = this.f0;
                    chat2.noforwards = z3;
                    messagesController2.x5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !fh2.T(this.b0)) {
                        td2 td2Var = this.Y;
                        if (td2Var.f || td2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new ks7(this) {
                                public final xd2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    xd2 xd2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                xd2Var.d0 = j22;
                                                xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                xd2Var.m0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                xd2Var.d0 = j22;
                                                xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                xd2Var.m0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                xd2Var.d0 = j22;
                                                xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(j22));
                                                cq7 messagesController22 = xd2Var.getMessagesController();
                                                long j222 = -xd2Var.d0;
                                                TLRPC.Chat chat22 = xd2Var.b0;
                                                boolean z22 = xd2Var.f0;
                                                chat22.noforwards = z22;
                                                messagesController22.x5(j222, 0, z22, null);
                                                xd2Var.m0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            }, null);
                            return;
                        }
                    }
                    if (this.b0.join_to_send != this.Y.f) {
                        cq7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        TLRPC.Chat chat3 = this.b0;
                        boolean z4 = this.Y.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                        tLMethod_channels_toggleJoinToSend.channel = messagesController3.j1(j3);
                        tLMethod_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new vi5(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        cq7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        TLRPC.Chat chat4 = this.b0;
                        boolean z5 = this.Y.h;
                        chat4.join_request = z5;
                        messagesController4.w5(j4, 0L, z5, this.a0, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void n0() {
        if (getParentActivity() == null) {
            return;
        }
        ph6 ph6Var = new ph6(2, this.currentAccount, null, getParentActivity(), this);
        ph6Var.p2 = this.e0;
        ph6Var.B2 = new kd2(this, (byte) 0);
        showDialog(ph6Var);
    }

    public final void o0(boolean z) {
        if (!z) {
            cn.r(this.v0);
        }
        y3b y3bVar = this.r;
        if (y3bVar != null) {
            y3bVar.b(z);
        }
    }

    @Override
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (this.r0 && (n7Var = this.b) != null) {
            n7Var.requestFocus();
            cn.I3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.V);
        getNotificationCenter().n(this, v28.A1);
        cn.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        cn.Z2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.p0 = tL_chatInviteExported;
            ni6 ni6Var = this.K;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            ni6Var.setLink(str);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            zn6 zn6Var = this.k0;
            if (zn6Var != null && zn6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(d7c.v0(null, d7c.b6, false));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
            x56 x56Var = this.t0;
            if (x56Var != null) {
                x56Var.updateColors();
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void p0() {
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
        int i8;
        int i9;
        if (this.N == null) {
            return;
        }
        if (!this.Z && !this.g0 && getUserConfig().p()) {
            this.d.setText(uo6.M0(2131752476, null));
            m4c m4cVar = this.d;
            int i10 = d7c.j7;
            m4cVar.setTag(Integer.valueOf(i10));
            f8c.X(this.d.getTextView(), i10, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z = this.h0;
            zn6 zn6Var = this.k0;
            if (z) {
                zn6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                zn6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            m4c m4cVar2 = this.d;
            int i11 = d7c.v6;
            m4cVar2.setTag(Integer.valueOf(i11));
            f8c.X(this.d.getTextView(), i11, null);
            qua quaVar = this.N;
            if (this.r0) {
                quaVar.setVisibility(8);
            } else {
                quaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.e0;
            m4c m4cVar3 = this.d;
            boolean z3 = this.Z;
            if (z2) {
                if (z3) {
                    i6 = 2131752256;
                } else {
                    i6 = 2131752191;
                }
                m4cVar3.setText(uo6.M0(i6, null));
                tr5 tr5Var = this.e;
                if (this.Z) {
                    M02 = uo6.M0(2131752334, null);
                } else {
                    M02 = uo6.M0(2131752316, null);
                }
                tr5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131748278;
                } else {
                    i = 2131748275;
                }
                m4cVar3.setText(uo6.M0(i, null));
                tr5 tr5Var2 = this.e;
                if (this.Z) {
                    M0 = uo6.M0(2131752334, null);
                } else {
                    M0 = uo6.M0(2131752316, null);
                }
                tr5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.I;
            if (this.Z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.J;
            if (this.Z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            this.U.setVisibility(0);
            this.L.setVisibility(0);
            this.M.setVisibility(0);
            LinearLayout linearLayout3 = this.H;
            if (this.Z) {
                M = 0;
            } else {
                M = cn.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            ni6 ni6Var = this.K;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.p0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            ni6Var.setLink(str);
            this.K.c(this.p0, this.d0);
            rd2 rd2Var = this.h;
            if (!this.Z && rd2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            rd2Var.setVisibility(i4);
            TLRPC.ChatFull P0 = getMessagesController().P0(this.d0);
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.d0));
            m4c m4cVar4 = this.M;
            if (P0 != null && P0.paid_media_allowed && fh2.V(O0)) {
                i5 = 2131748332;
            } else {
                i5 = 2131748333;
            }
            m4cVar4.setText(uo6.M0(i5, null));
        }
        boolean z4 = true;
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        td2 td2Var = this.Y;
        if (td2Var != null) {
            if (this.e0 && !this.Z) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            td2Var.setVisibility(i9);
            td2 td2Var2 = this.Y;
            TLRPC.ChatFull chatFull = this.c0;
            td2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.e0) ? false : false);
        }
        wd2 wd2Var = this.O;
        if (wd2Var != null) {
            if (!this.Z && !this.R.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            wd2Var.setVisibility(i8);
        }
        if (this.u0) {
            for (int i12 = 0; i12 < this.n.getChildCount(); i12++) {
                View childAt = this.n.getChildAt(i12);
                if (childAt == this.O) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                childAt.setVisibility(i7);
            }
        }
        i0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

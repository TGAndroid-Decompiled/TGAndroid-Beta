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
public final class xc2 extends e implements r18 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public gh6 K;
    public b3c L;
    public r3c M;
    public aua N;
    public wc2 O;
    public boolean P;
    public ArrayList Q;
    public ArrayList R;
    public yg1 S;
    public ArrayList T;
    public LinearLayout U;
    public qq5 V;
    public f3c W;
    public r3c X;
    public tc2 Y;
    public boolean Z;
    public pc2 a;
    public boolean a0;
    public n7 b;
    public TLRPC.Chat b0;
    public EditTextBoldCursor c;
    public TLRPC.ChatFull c0;
    public r3c d;
    public long d0;
    public qq5 e;
    public boolean e0;
    public qq5 f;
    public boolean f0;
    public boolean g0;
    public rc2 h;
    public boolean h0;
    public aua i0;
    public ArrayList j0;
    public tm6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public e02 n0;
    public boolean o0;
    public TLRPC.TL_chatInviteExported p0;
    public boolean q0;
    public c3b r;
    public boolean r0;
    public LinearLayout s;
    public HashMap s0;
    public r46 t0;
    public kc2 u0;
    public Boolean v0;
    public hi9 w;
    public boolean w0;
    public hi9 x;
    public LinearLayout y;

    public static f6c g0(xc2 xc2Var) {
        return xc2Var.resourceProvider;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.q6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new oc2(this, context));
        this.r = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        this.n = new t1(context, (byte) 9);
        this.a = new pc2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, zdf.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.r0;
        if (z2) {
            this.simpleActionBar.setTitle(on6.M0(2131743452, null));
        } else {
            boolean z3 = this.e0;
            z2b z2bVar = this.simpleActionBar;
            if (z3) {
                z2bVar.setTitle(on6.M0(2131752257, null));
            } else {
                z2bVar.setTitle(on6.M0(2131749085, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, zdf.o(-1, -2));
        qq5 qq5Var = new qq5(context, 23);
        this.f = qq5Var;
        qq5Var.setHeight(46);
        boolean z4 = this.e0;
        qq5 qq5Var2 = this.f;
        if (z4) {
            qq5Var2.setText(on6.M0(2131752235, null));
        } else {
            qq5Var2.setText(on6.M0(2131749076, null));
        }
        this.s.addView(this.f);
        hi9 hi9Var = new hi9(context, false);
        this.x = hi9Var;
        if (this.e0) {
            hi9Var.b(on6.M0(2131752293, null), on6.M0(2131752292, null), false, this.Z);
        } else {
            hi9Var.b(on6.M0(2131748323, null), on6.M0(2131748322, null), false, this.Z);
        }
        this.s.addView(this.x, zdf.o(-1, -2));
        this.x.setOnClickListener(new nc2(this, (byte) 1));
        hi9 hi9Var2 = new hi9(context, false);
        this.w = hi9Var2;
        if (this.e0) {
            hi9Var2.b(on6.M0(2131752282, null), on6.M0(2131752279, null), false, !this.Z);
        } else {
            hi9Var2.b(on6.M0(2131748320, null), on6.M0(2131748319, null), false, !this.Z);
        }
        this.s.addView(this.w, zdf.o(-1, -2));
        this.w.setOnClickListener(new nc2(this, (byte) 2));
        aua auaVar = new aua(context, (le9) null);
        this.N = auaVar;
        this.n.addView(auaVar, zdf.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, zdf.o(-1, -2));
        qq5 qq5Var3 = new qq5(context, 23);
        this.e = qq5Var3;
        this.H.addView(qq5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, zdf.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = j6c.B6;
        m7c.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = j6c.A6;
        m7c.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, zdf.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        m7c.D(this.b, i4, null);
        m7c.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(on6.M0(2131752225, null));
        m7c.v(this.b, i5, null);
        this.b.setCursorSize(cm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, zdf.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 10));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, zdf.o(-1, -2));
        gh6 gh6Var = new gh6(context, this, null, true, dg2.T(this.b0));
        this.K = gh6Var;
        gh6Var.setDelegate(new qc2(this, context));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        rc2 rc2Var = new rc2(this, context, this.resourceProvider);
        this.h = rc2Var;
        rc2Var.setBottomPadding(6);
        this.n.addView(this.h, zdf.o(-2, -2));
        r3c r3cVar = new r3c(12, this.resourceProvider, context);
        this.d = r3cVar;
        r3cVar.setImportantForAccessibility(1);
        this.n.addView(this.d, zdf.o(-1, -2));
        tm6 tm6Var = new tm6(context);
        this.k0 = tm6Var;
        this.n.addView(tm6Var, zdf.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, zdf.o(-1, -2));
        aua auaVar2 = new aua(context, (le9) null);
        this.i0 = auaVar2;
        this.n.addView(auaVar2, zdf.o(-1, -2));
        t1 t1Var = this.n;
        wc2 wc2Var = new wc2(this, context);
        this.O = wc2Var;
        t1Var.addView(wc2Var, zdf.o(-1, -2));
        wc2 wc2Var2 = this.O;
        if (!this.Z && !this.R.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        wc2Var2.setVisibility(i);
        b3c b3cVar = new b3c(context);
        this.L = b3cVar;
        b3cVar.o(2131232218, on6.M0(2131748377, null), false);
        this.L.setOnClickListener(new nc2(this, (byte) 3));
        this.n.addView(this.L, zdf.o(-1, -2));
        r3c r3cVar2 = new r3c(12, this.resourceProvider, context);
        this.M = r3cVar2;
        this.n.addView(r3cVar2, zdf.o(-1, -2));
        tc2 tc2Var = new tc2(this, context, this.b0, context);
        this.Y = tc2Var;
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.e0) {
            z = true;
        } else {
            z = false;
        }
        tc2Var.c(z);
        tc2 tc2Var2 = this.Y;
        TLRPC.ChatFull chatFull2 = this.c0;
        r3c r3cVar3 = tc2Var2.e;
        boolean V = dg2.V(tc2Var2.n);
        boolean t0 = dg2.t0(tc2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + gl3.q(ep7.s1(ztc.w0).X1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752261;
            } else if (t0) {
                i3 = 2131749087;
            } else {
                i3 = 2131749090;
            }
            r3cVar3.setText(cm.P2(on6.a0(null, null, i3, str), j6c.Rl, null, new dg5(chatFull2, this, (byte) 25), false));
        } else {
            if (V) {
                i2 = 2131752262;
            } else if (t0) {
                i2 = 2131749088;
            } else {
                i2 = 2131749091;
            }
            r3cVar3.setText(on6.M0(i2, null));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        qq5 qq5Var4 = new qq5(context, 23);
        this.V = qq5Var4;
        qq5Var4.setHeight(46);
        this.V.setText(on6.M0(2131745467, null));
        this.U.addView(this.V, zdf.o(-1, -2));
        f3c f3cVar = new f3c(context);
        this.W = f3cVar;
        f3cVar.f(on6.M0(2131745665, null), this.f0, false);
        this.W.setOnClickListener(new nc2(this, (byte) 4));
        this.U.addView(this.W, zdf.o(-1, -2));
        this.X = new r3c(12, this.resourceProvider, context);
        if (this.e0 && !dg2.n0(this.b0)) {
            this.X.setText(on6.M0(2131745664, null));
        } else {
            this.X.setText(on6.M0(2131745663, null));
        }
        this.U.addView(this.X, zdf.o(-1, -2));
        String K = dg2.K(this.b0, true);
        if (!this.Z && K != null) {
            this.q0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.q0 = false;
        }
        o0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.d0) {
                this.c0 = chatFull;
                this.p0 = chatFull.exported_invite;
                o0();
            }
        } else if (i == v18.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                aw5 aw5Var = this.parentLayout;
                if (aw5Var != null && aw5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final cfa getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = j6c.c6;
        arrayList.add(new o7c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c((View) null, 4, new Class[]{z4c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = j6c.X5;
        arrayList.add(new o7c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.W, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.W, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        arrayList.add(new o7c(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.k0, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        return arrayList;
    }

    public final void i0() {
        boolean z;
        c3b c3bVar = this.r;
        if (!this.Z && this.b.length() <= 0) {
            ArrayList arrayList = this.R;
            z = false;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList.get(i);
                    if (tL_username == null || !tL_username.active || TextUtils.isEmpty(tL_username.username)) {
                    }
                }
            }
            c3bVar.a(z, true);
        }
        z = true;
        c3bVar.a(z, true);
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
        e02 e02Var = this.n0;
        if (e02Var != null) {
            cm.r(e02Var);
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
                        rc2 rc2Var = this.h;
                        if (z) {
                            rc2Var.setText(on6.M0(2131748587, null));
                        } else {
                            rc2Var.setText(on6.M0(2131748586, null));
                        }
                        this.h.setTextColorByKey(j6c.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(on6.M0(2131748591, null));
                        this.h.setTextColorByKey(j6c.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(on6.M0(2131748591, null));
                this.h.setTextColorByKey(j6c.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            rc2 rc2Var2 = this.h;
            if (length > 32) {
                rc2Var2.setText(on6.M0(2131748590, null));
                this.h.setTextColorByKey(j6c.j7);
                return;
            }
            rc2Var2.setText(on6.M0(2131748604, null));
            this.h.setTextColorByKey(j6c.z6);
            this.m0 = str;
            e02 e02Var2 = new e02(this, str, (byte) 26);
            this.n0 = e02Var2;
            cm.g3(e02Var2, 300L);
            return;
        }
        boolean z2 = this.e0;
        rc2 rc2Var3 = this.h;
        if (z2) {
            rc2Var3.setText(on6.M0(2131748589, null));
        } else {
            rc2Var3.setText(on6.M0(2131748588, null));
        }
        this.h.setTextColorByKey(j6c.j7);
    }

    public final void k0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new wa1((byte) 3, this, z)), this.classGuid);
    }

    public final void l0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        cm.g3(this.u0, 200L);
        if (getParentActivity() != null) {
            String K = dg2.K(this.b0, true);
            if (!this.Z) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.o0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        cm.C3(this.h);
                        n0(false);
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
                if (!dg2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new mr7(this) {
                        public final xc2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            xc2 xc2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        xc2Var.d0 = j;
                                        xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j));
                                        xc2Var.l0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        xc2Var.d0 = j;
                                        xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j));
                                        xc2Var.l0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        xc2Var.d0 = j;
                                        xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j));
                                        ep7 messagesController = xc2Var.getMessagesController();
                                        long j2 = -xc2Var.d0;
                                        TLRPC.Chat chat = xc2Var.b0;
                                        boolean z2 = xc2Var.f0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        xc2Var.l0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                ep7 messagesController = getMessagesController();
                long j = this.d0;
                kc2 kc2Var = new kc2(this, (byte) 1);
                kc2 kc2Var2 = new kc2(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new dm7(messagesController, j, str, kc2Var, this, tL_channels_updateUsername, kc2Var2), 64);
                return;
            }
            if (this.Z && (arrayList = this.b0.usernames) != null && !arrayList.isEmpty()) {
                if (this.w0) {
                    z = false;
                } else {
                    this.w0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.b0.usernames.size(); i++) {
                        TLRPC.TL_username tL_username = this.b0.usernames.get(i);
                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        TLRPC.TL_channels_deactivateAllUsernames tL_channels_deactivateAllUsernames = new TLRPC.TL_channels_deactivateAllUsernames();
                        tL_channels_deactivateAllUsernames.channel = ep7.i1(this.b0);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new jc2(this, (byte) 2));
                    } else {
                        this.w0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                TLRPC.Chat chat = this.b0;
                if (chat.noforwards != this.f0) {
                    if (!dg2.T(chat)) {
                        n0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new mr7(this) {
                            public final xc2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                xc2 xc2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            xc2Var.d0 = j2;
                                            xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j2));
                                            xc2Var.l0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            xc2Var.d0 = j2;
                                            xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j2));
                                            xc2Var.l0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            xc2Var.d0 = j2;
                                            xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ep7 messagesController2 = xc2Var.getMessagesController();
                                            long j22 = -xc2Var.d0;
                                            TLRPC.Chat chat2 = xc2Var.b0;
                                            boolean z22 = xc2Var.f0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            xc2Var.l0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    ep7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    TLRPC.Chat chat2 = this.b0;
                    boolean z3 = this.f0;
                    chat2.noforwards = z3;
                    messagesController2.s5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !dg2.T(this.b0)) {
                        tc2 tc2Var = this.Y;
                        if (tc2Var.f || tc2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new mr7(this) {
                                public final xc2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    xc2 xc2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                xc2Var.d0 = j22;
                                                xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j22));
                                                xc2Var.l0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                xc2Var.d0 = j22;
                                                xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j22));
                                                xc2Var.l0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                xc2Var.d0 = j22;
                                                xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ep7 messagesController22 = xc2Var.getMessagesController();
                                                long j222 = -xc2Var.d0;
                                                TLRPC.Chat chat22 = xc2Var.b0;
                                                boolean z22 = xc2Var.f0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                xc2Var.l0();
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
                        ep7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        TLRPC.Chat chat3 = this.b0;
                        boolean z4 = this.Y.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new sh5(messagesController3, null, null, (byte) 25), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        ep7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        TLRPC.Chat chat4 = this.b0;
                        boolean z5 = this.Y.h;
                        chat4.join_request = z5;
                        messagesController4.r5(j4, 0L, z5, this.a0, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void m0() {
        if (getParentActivity() == null) {
            return;
        }
        ig6 ig6Var = new ig6(2, this.currentAccount, null, getParentActivity(), this);
        ig6Var.p2 = this.e0;
        ig6Var.B2 = new kc2(this, (byte) 0);
        showDialog(ig6Var);
    }

    public final void n0(boolean z) {
        if (!z) {
            cm.r(this.u0);
        }
        c3b c3bVar = this.r;
        if (c3bVar != null) {
            c3bVar.b(z);
        }
    }

    public final void o0() {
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
        if (this.N == null) {
            return;
        }
        int i8 = 8;
        if (!this.Z && !this.g0 && getUserConfig().p()) {
            this.d.setText(on6.M0(2131752508, null));
            r3c r3cVar = this.d;
            int i9 = j6c.j7;
            r3cVar.setTag(Integer.valueOf(i9));
            m7c.X(this.d.getTextView(), i9, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z = this.h0;
            tm6 tm6Var = this.k0;
            if (z) {
                tm6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                tm6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            r3c r3cVar2 = this.d;
            int i10 = j6c.v6;
            r3cVar2.setTag(Integer.valueOf(i10));
            m7c.X(this.d.getTextView(), i10, null);
            boolean z2 = this.r0;
            aua auaVar = this.N;
            if (z2) {
                auaVar.setVisibility(8);
            } else {
                auaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z3 = this.e0;
            r3c r3cVar3 = this.d;
            boolean z4 = this.Z;
            if (z3) {
                if (z4) {
                    i6 = 2131752291;
                } else {
                    i6 = 2131752226;
                }
                r3cVar3.setText(on6.M0(i6, null));
                qq5 qq5Var = this.e;
                if (this.Z) {
                    M02 = on6.M0(2131752369, null);
                } else {
                    M02 = on6.M0(2131752351, null);
                }
                qq5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748321;
                } else {
                    i = 2131748318;
                }
                r3cVar3.setText(on6.M0(i, null));
                qq5 qq5Var2 = this.e;
                if (this.Z) {
                    M0 = on6.M0(2131752369, null);
                } else {
                    M0 = on6.M0(2131752351, null);
                }
                qq5Var2.setText(M0);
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
                M = cm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            gh6 gh6Var = this.K;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.p0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            gh6Var.setLink(str);
            this.K.c(this.p0, this.d0);
            rc2 rc2Var = this.h;
            if (!this.Z && rc2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            rc2Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.d0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.d0));
            r3c r3cVar4 = this.M;
            if (N0 != null && N0.paid_media_allowed && dg2.V(M03)) {
                i5 = 2131748375;
            } else {
                i5 = 2131748376;
            }
            r3cVar4.setText(on6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        tc2 tc2Var = this.Y;
        if (tc2Var != null) {
            if (this.e0 && !this.Z) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            tc2Var.setVisibility(i7);
            tc2 tc2Var2 = this.Y;
            TLRPC.ChatFull chatFull = this.c0;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.e0) {
                z5 = false;
            }
            tc2Var2.c(z5);
        }
        wc2 wc2Var = this.O;
        if (wc2Var != null) {
            if (!this.Z && !this.R.isEmpty()) {
                i8 = 0;
            }
            wc2Var.setVisibility(i8);
        }
        i0();
    }

    @Override
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (this.r0 && (n7Var = this.b) != null) {
            n7Var.requestFocus();
            cm.H3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.V);
        getNotificationCenter().n(this, v18.A1);
        cm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        cm.Y2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.p0 = tL_chatInviteExported;
            gh6 gh6Var = this.K;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            gh6Var.setLink(str);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            tm6 tm6Var = this.k0;
            if (tm6Var != null && tm6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(j6c.v0(null, j6c.b6, false));
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
            r46 r46Var = this.t0;
            if (r46Var != null) {
                r46Var.updateColors();
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

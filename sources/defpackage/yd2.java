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
public final class yd2 extends e implements f38 {
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public pi6 K;
    public c5c L;
    public s5c M;
    public qva N;
    public xd2 O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public wh1 S;
    public final ArrayList T;
    public LinearLayout U;
    public xr5 V;
    public g5c W;
    public s5c X;
    public ud2 Y;
    public boolean Z;
    public qd2 a;
    public boolean a0;
    public n7 b;
    public TLRPC.Chat b0;
    public EditTextBoldCursor c;
    public TLRPC.ChatFull c0;
    public s5c d;
    public long d0;
    public xr5 e;
    public boolean e0;
    public xr5 f;
    public boolean f0;
    public boolean g0;
    public sd2 h;
    public boolean h0;
    public qva i0;
    public final ArrayList j0;
    public co6 k0;
    public int l0;
    public String m0;
    public t1 n;
    public c12 n0;
    public boolean o0;
    public TLRPC.TL_chatInviteExported p0;
    public boolean q0;
    public y4b r;
    public final boolean r0;
    public LinearLayout s;
    public final HashMap s0;
    public a66 t0;
    public boolean u0;
    public final ld2 v0;
    public bk9 w;
    public Boolean w0;
    public bk9 x;
    public boolean x0;
    public LinearLayout y;

    public yd2(long j, boolean z) {
        super(null);
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.T = new ArrayList();
        this.g0 = true;
        this.j0 = new ArrayList();
        this.s0 = new HashMap();
        this.v0 = new ld2(this, (byte) 5);
        this.x0 = false;
        this.d0 = j;
        this.r0 = z;
    }

    public static h8c g0(yd2 yd2Var) {
        return yd2Var.resourceProvider;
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
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.b7));
        hashSet.add(Integer.valueOf(l8c.a7));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.q6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new pd2(this, context));
        if (!this.u0) {
            this.r = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        }
        this.n = new t1(context, (byte) 9);
        this.a = new qd2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, mgf.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.u0;
        boolean z3 = this.r0;
        if (z2) {
            this.simpleActionBar.setTitle(xo6.M0(2131752372, null));
        } else if (z3) {
            this.simpleActionBar.setTitle(xo6.M0(2131743376, null));
        } else {
            boolean z4 = this.e0;
            v4b v4bVar = this.simpleActionBar;
            if (z4) {
                v4bVar.setTitle(xo6.M0(2131752222, null));
            } else {
                v4bVar.setTitle(xo6.M0(2131749039, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, mgf.o(-1, -2));
        xr5 xr5Var = new xr5(context, 23);
        this.f = xr5Var;
        xr5Var.setHeight(46);
        boolean z5 = this.e0;
        xr5 xr5Var2 = this.f;
        if (z5) {
            xr5Var2.setText(xo6.M0(2131752200, null));
        } else {
            xr5Var2.setText(xo6.M0(2131749030, null));
        }
        this.s.addView(this.f);
        bk9 bk9Var = new bk9(context, false);
        this.x = bk9Var;
        if (this.e0) {
            bk9Var.b(xo6.M0(2131752258, null), xo6.M0(2131752257, null), false, this.Z);
        } else {
            bk9Var.b(xo6.M0(2131748277, null), xo6.M0(2131748276, null), false, this.Z);
        }
        this.s.addView(this.x, mgf.o(-1, -2));
        this.x.setOnClickListener(new od2(this, (byte) 1));
        bk9 bk9Var2 = new bk9(context, false);
        this.w = bk9Var2;
        if (this.e0) {
            bk9Var2.b(xo6.M0(2131752247, null), xo6.M0(2131752244, null), false, !this.Z);
        } else {
            bk9Var2.b(xo6.M0(2131748274, null), xo6.M0(2131748273, null), false, !this.Z);
        }
        this.s.addView(this.w, mgf.o(-1, -2));
        this.w.setOnClickListener(new od2(this, (byte) 2));
        qva qvaVar = new qva(context, (dg9) null);
        this.N = qvaVar;
        this.n.addView(qvaVar, mgf.o(-1, -2));
        if (z3) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.N.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.H, mgf.o(-1, -2));
        xr5 xr5Var3 = new xr5(context, 23);
        this.e = xr5Var3;
        this.H.addView(xr5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.I = linearLayout3;
        linearLayout3.setOrientation(0);
        this.H.addView(this.I, mgf.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().S2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = l8c.B6;
        n9c.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = l8c.A6;
        n9c.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.I.addView(this.c, mgf.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        n9c.D(this.b, i4, null);
        n9c.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(xo6.M0(2131752190, null));
        n9c.v(this.b, i5, null);
        this.b.setCursorSize(cn.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.I.addView(this.b, mgf.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.J = linearLayout4;
        linearLayout4.setOrientation(1);
        this.H.addView(this.J, mgf.o(-1, -2));
        pi6 pi6Var = new pi6(context, this, null, true, hh2.T(this.b0));
        this.K = pi6Var;
        pi6Var.setDelegate(new rd2(this, context));
        this.K.e(0, null, false);
        this.J.addView(this.K);
        sd2 sd2Var = new sd2(this, context, this.resourceProvider);
        this.h = sd2Var;
        sd2Var.setBottomPadding(6);
        this.n.addView(this.h, mgf.o(-2, -2));
        s5c s5cVar = new s5c(12, this.resourceProvider, context);
        this.d = s5cVar;
        s5cVar.setImportantForAccessibility(1);
        this.n.addView(this.d, mgf.o(-1, -2));
        co6 co6Var = new co6(context);
        this.k0 = co6Var;
        this.n.addView(co6Var, mgf.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, mgf.o(-1, -2));
        qva qvaVar2 = new qva(context, (dg9) null);
        this.i0 = qvaVar2;
        this.n.addView(qvaVar2, mgf.o(-1, -2));
        t1 t1Var = this.n;
        xd2 xd2Var = new xd2(this, context);
        this.O = xd2Var;
        t1Var.addView(xd2Var, mgf.o(-1, -2));
        xd2 xd2Var2 = this.O;
        if (!this.Z && !this.R.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        xd2Var2.setVisibility(i);
        c5c c5cVar = new c5c(context);
        this.L = c5cVar;
        c5cVar.o(2131232219, xo6.M0(2131748331, null), false);
        this.L.setOnClickListener(new od2(this, (byte) 3));
        this.n.addView(this.L, mgf.o(-1, -2));
        s5c s5cVar2 = new s5c(12, this.resourceProvider, context);
        this.M = s5cVar2;
        this.n.addView(s5cVar2, mgf.o(-1, -2));
        ud2 ud2Var = new ud2(this, context, this.b0, context);
        this.Y = ud2Var;
        TLRPC.ChatFull chatFull = this.c0;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.e0) {
            z = true;
        } else {
            z = false;
        }
        ud2Var.c(z);
        ud2 ud2Var2 = this.Y;
        TLRPC.ChatFull chatFull2 = this.c0;
        s5c s5cVar3 = ud2Var2.e;
        boolean V = hh2.V(ud2Var2.n);
        boolean t0 = hh2.t0(ud2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + km3.q(pq7.v1(hwc.w0).a2(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752226;
            } else if (t0) {
                i3 = 2131749041;
            } else {
                i3 = 2131749044;
            }
            s5cVar3.setText(cn.Q2(xo6.a0(null, null, i3, str), l8c.Rl, null, new ef5(chatFull2, this, (byte) 27), false));
        } else {
            if (V) {
                i2 = 2131752227;
            } else if (t0) {
                i2 = 2131749042;
            } else {
                i2 = 2131749045;
            }
            s5cVar3.setText(xo6.M0(i2, null));
        }
        this.n.addView(this.Y);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.U = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.U);
        xr5 xr5Var4 = new xr5(context, 23);
        this.V = xr5Var4;
        xr5Var4.setHeight(46);
        this.V.setText(xo6.M0(2131745422, null));
        this.U.addView(this.V, mgf.o(-1, -2));
        g5c g5cVar = new g5c(context);
        this.W = g5cVar;
        g5cVar.f(xo6.M0(2131745620, null), this.f0, false);
        this.W.setOnClickListener(new od2(this, (byte) 4));
        this.U.addView(this.W, mgf.o(-1, -2));
        this.X = new s5c(12, this.resourceProvider, context);
        if (this.e0 && !hh2.n0(this.b0)) {
            this.X.setText(xo6.M0(2131745619, null));
        } else {
            this.X.setText(xo6.M0(2131745618, null));
        }
        this.U.addView(this.X, mgf.o(-1, -2));
        String K = hh2.K(this.b0, true);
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
        if (i == j38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.d0) {
                this.c0 = chatFull;
                this.p0 = chatFull.exported_invite;
                p0();
            }
        } else if (i == j38.A1) {
            if ((-this.d0) == ((Long) objArr[0]).longValue()) {
                hx5 hx5Var = this.parentLayout;
                if (hx5Var != null && hx5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final sga getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = l8c.c6;
        arrayList.add(new p9c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c((View) null, 4, new Class[]{b7c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = l8c.X5;
        arrayList.add(new p9c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.H, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.W, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.G6));
        arrayList.add(new p9c(this.W, 0, new Class[]{g5c.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.k0, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.L, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        return arrayList;
    }

    public final void i0() {
        boolean z;
        y4b y4bVar = this.r;
        if (y4bVar == null) {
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
            y4bVar.a(z, true);
        }
        z = true;
        y4bVar.a(z, true);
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
        c12 c12Var = this.n0;
        if (c12Var != null) {
            cn.r(c12Var);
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
                        sd2 sd2Var = this.h;
                        if (z) {
                            sd2Var.setText(xo6.M0(2131748541, null));
                        } else {
                            sd2Var.setText(xo6.M0(2131748540, null));
                        }
                        this.h.setTextColorByKey(l8c.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(xo6.M0(2131748545, null));
                        this.h.setTextColorByKey(l8c.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(xo6.M0(2131748545, null));
                this.h.setTextColorByKey(l8c.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            sd2 sd2Var2 = this.h;
            if (length > 32) {
                sd2Var2.setText(xo6.M0(2131748544, null));
                this.h.setTextColorByKey(l8c.j7);
                return;
            }
            sd2Var2.setText(xo6.M0(2131748558, null));
            this.h.setTextColorByKey(l8c.z6);
            this.m0 = str;
            c12 c12Var2 = new c12(this, str, (byte) 27);
            this.n0 = c12Var2;
            cn.h3(c12Var2, 300L);
            return;
        }
        boolean z2 = this.e0;
        sd2 sd2Var3 = this.h;
        if (z2) {
            sd2Var3.setText(xo6.M0(2131748543, null));
        } else {
            sd2Var3.setText(xo6.M0(2131748542, null));
        }
        this.h.setTextColorByKey(l8c.j7);
    }

    public final void k0(boolean z) {
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
        tLMethod_messages_exportChatInvite.peer = getMessagesController().m1(-this.d0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new vb1((byte) 3, this, z)), this.classGuid);
    }

    public final void m0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        cn.h3(this.v0, 200L);
        if (getParentActivity() != null) {
            String K = hh2.K(this.b0, true);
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
                if (!hh2.T(this.b0)) {
                    getMessagesController().R(getParentActivity(), this.d0, this, new ys7(this) {
                        public final yd2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            yd2 yd2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        yd2Var.d0 = j;
                                        yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j));
                                        yd2Var.m0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        yd2Var.d0 = j;
                                        yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j));
                                        yd2Var.m0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        yd2Var.d0 = j;
                                        yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j));
                                        pq7 messagesController = yd2Var.getMessagesController();
                                        long j2 = -yd2Var.d0;
                                        TLRPC.Chat chat = yd2Var.b0;
                                        boolean z2 = yd2Var.f0;
                                        chat.noforwards = z2;
                                        messagesController.w5(j2, 0, z2, null);
                                        yd2Var.m0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                pq7 messagesController = getMessagesController();
                long j = this.d0;
                ld2 ld2Var = new ld2(this, (byte) 1);
                ld2 ld2Var2 = new ld2(this, (byte) 2);
                messagesController.getClass();
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                tLMethod_channels_updateUsername.channel = messagesController.i1(j);
                tLMethod_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new on7(messagesController, j, str, ld2Var, this, tLMethod_channels_updateUsername, ld2Var2), 64);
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
                        tLMethod_channels_deactivateAllUsernames.channel = pq7.j1(this.b0);
                        getConnectionsManager().sendRequest(tLMethod_channels_deactivateAllUsernames, new kd2(this, (byte) 2));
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
                    if (!hh2.T(chat)) {
                        o0(true);
                        getMessagesController().R(getParentActivity(), this.d0, this, new ys7(this) {
                            public final yd2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                yd2 yd2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            yd2Var.d0 = j2;
                                            yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j2));
                                            yd2Var.m0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            yd2Var.d0 = j2;
                                            yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j2));
                                            yd2Var.m0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            yd2Var.d0 = j2;
                                            yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j2));
                                            pq7 messagesController2 = yd2Var.getMessagesController();
                                            long j22 = -yd2Var.d0;
                                            TLRPC.Chat chat2 = yd2Var.b0;
                                            boolean z22 = yd2Var.f0;
                                            chat2.noforwards = z22;
                                            messagesController2.w5(j22, 0, z22, null);
                                            yd2Var.m0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    pq7 messagesController2 = getMessagesController();
                    long j2 = -this.d0;
                    TLRPC.Chat chat2 = this.b0;
                    boolean z3 = this.f0;
                    chat2.noforwards = z3;
                    messagesController2.w5(j2, 0, z3, null);
                }
                if (this.Y != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.e0 && !hh2.T(this.b0)) {
                        ud2 ud2Var = this.Y;
                        if (ud2Var.f || ud2Var.h) {
                            getMessagesController().R(getParentActivity(), this.d0, this, new ys7(this) {
                                public final yd2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    yd2 yd2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                yd2Var.d0 = j22;
                                                yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j22));
                                                yd2Var.m0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                yd2Var.d0 = j22;
                                                yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j22));
                                                yd2Var.m0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                yd2Var.d0 = j22;
                                                yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(j22));
                                                pq7 messagesController22 = yd2Var.getMessagesController();
                                                long j222 = -yd2Var.d0;
                                                TLRPC.Chat chat22 = yd2Var.b0;
                                                boolean z22 = yd2Var.f0;
                                                chat22.noforwards = z22;
                                                messagesController22.w5(j222, 0, z22, null);
                                                yd2Var.m0();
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
                        pq7 messagesController3 = getMessagesController();
                        long j3 = this.d0;
                        TLRPC.Chat chat3 = this.b0;
                        boolean z4 = this.Y.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                        tLMethod_channels_toggleJoinToSend.channel = messagesController3.i1(j3);
                        tLMethod_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new zi5(messagesController3, null, null, (byte) 25), 64);
                    }
                    if (this.b0.join_request != this.Y.h || this.a0) {
                        pq7 messagesController4 = getMessagesController();
                        long j4 = this.d0;
                        TLRPC.Chat chat4 = this.b0;
                        boolean z5 = this.Y.h;
                        chat4.join_request = z5;
                        messagesController4.v5(j4, 0L, z5, this.a0, false, null, null);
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
        rh6 rh6Var = new rh6(2, this.currentAccount, null, getParentActivity(), this);
        rh6Var.p2 = this.e0;
        rh6Var.B2 = new ld2(this, (byte) 0);
        showDialog(rh6Var);
    }

    public final void o0(boolean z) {
        if (!z) {
            cn.r(this.v0);
        }
        y4b y4bVar = this.r;
        if (y4bVar != null) {
            y4bVar.b(z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.V);
        getNotificationCenter().n(this, j38.A1);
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
            pi6 pi6Var = this.K;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            pi6Var.setLink(str);
            this.K.c(this.p0, this.d0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            co6 co6Var = this.k0;
            if (co6Var != null && co6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(l8c.v0(null, l8c.b6, false));
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
            a66 a66Var = this.t0;
            if (a66Var != null) {
                a66Var.updateColors();
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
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
            this.d.setText(xo6.M0(2131752476, null));
            s5c s5cVar = this.d;
            int i10 = l8c.j7;
            s5cVar.setTag(Integer.valueOf(i10));
            n9c.X(this.d.getTextView(), i10, null);
            this.H.setVisibility(8);
            this.h.setVisibility(8);
            this.N.setVisibility(8);
            this.i0.setVisibility(0);
            boolean z = this.h0;
            co6 co6Var = this.k0;
            if (z) {
                co6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                co6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            s5c s5cVar2 = this.d;
            int i11 = l8c.v6;
            s5cVar2.setTag(Integer.valueOf(i11));
            n9c.X(this.d.getTextView(), i11, null);
            qva qvaVar = this.N;
            if (this.r0) {
                qvaVar.setVisibility(8);
            } else {
                qvaVar.setVisibility(0);
            }
            this.i0.setVisibility(8);
            this.y.setVisibility(8);
            this.H.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.e0;
            s5c s5cVar3 = this.d;
            boolean z3 = this.Z;
            if (z2) {
                if (z3) {
                    i6 = 2131752256;
                } else {
                    i6 = 2131752191;
                }
                s5cVar3.setText(xo6.M0(i6, null));
                xr5 xr5Var = this.e;
                if (this.Z) {
                    M02 = xo6.M0(2131752334, null);
                } else {
                    M02 = xo6.M0(2131752316, null);
                }
                xr5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131748275;
                } else {
                    i = 2131748272;
                }
                s5cVar3.setText(xo6.M0(i, null));
                xr5 xr5Var2 = this.e;
                if (this.Z) {
                    M0 = xo6.M0(2131752334, null);
                } else {
                    M0 = xo6.M0(2131752316, null);
                }
                xr5Var2.setText(M0);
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
            pi6 pi6Var = this.K;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.p0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            pi6Var.setLink(str);
            this.K.c(this.p0, this.d0);
            sd2 sd2Var = this.h;
            if (!this.Z && sd2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            sd2Var.setVisibility(i4);
            TLRPC.ChatFull O0 = getMessagesController().O0(this.d0);
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.d0));
            s5c s5cVar4 = this.M;
            if (O0 != null && O0.paid_media_allowed && hh2.V(N0)) {
                i5 = 2131748329;
            } else {
                i5 = 2131748330;
            }
            s5cVar4.setText(xo6.M0(i5, null));
        }
        boolean z4 = true;
        this.w.a(!this.Z);
        this.x.a(this.Z);
        this.b.clearFocus();
        ud2 ud2Var = this.Y;
        if (ud2Var != null) {
            if (this.e0 && !this.Z) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            ud2Var.setVisibility(i9);
            ud2 ud2Var2 = this.Y;
            TLRPC.ChatFull chatFull = this.c0;
            ud2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.e0) ? false : false);
        }
        xd2 xd2Var = this.O;
        if (xd2Var != null) {
            if (!this.Z && !this.R.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            xd2Var.setVisibility(i8);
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

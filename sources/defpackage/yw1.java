package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;
public final class yw1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public yw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.U7;
        SharedPreferences.Editor edit = oj7.s1(chatActivityEnterView.R).a4.edit();
        if (zk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (oj7.s1(chatActivityEnterView.R).n4.L0.f && oj7.s1(chatActivityEnterView.R).n4.K0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = oj7.s1(chatActivityEnterView.R).Y1(ilc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            bm.U3(chatActivityEnterView.z2, false);
        }
        TLRPC.User h = chatActivityEnterView.getParentFragment().h();
        if (h == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().t8 != null && zk0.e(chatActivityEnterView.getParentFragment().t8.birthday)) {
            z = true;
        } else {
            z = false;
        }
        de deVar = new de(3, null, chatActivityEnterView.getContext());
        deVar.r(200L);
        deVar.setOnCancelListener(new pu0(chatActivityEnterView, xo0.l(chatActivityEnterView.R, null, new ex1(chatActivityEnterView, deVar, h, z, (byte) 0)), (byte) 3));
    }

    @Override
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        TLRPC.Peer peer;
        int i;
        int i2;
        int i3;
        int i4;
        byte b;
        char c;
        char c2;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        FrameLayout frameLayout;
        float f;
        tz1 tz1Var;
        az1 az1Var;
        String str;
        e02 e02Var;
        af9 af9Var;
        jb9 jb9Var;
        boolean z4;
        float f2;
        float f3;
        float f4;
        int i6;
        int i7;
        float f5;
        float f6;
        float f7;
        float f8;
        ayc aycVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    zp3 zp3Var = chatActivityEnterView.j1;
                    if (zp3Var != null && zp3Var.s()) {
                        zp3 zp3Var2 = chatActivityEnterView.j1;
                        if (zp3Var2.p0 && zp3Var2.s()) {
                            zp3Var2.v();
                        }
                    } else {
                        zp3 zp3Var3 = chatActivityEnterView.j1;
                        if (zp3Var3 != null && zp3Var3.r()) {
                            az1 az1Var2 = chatActivityEnterView.F0;
                            if (az1Var2 != null) {
                                az1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.B2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                int i10 = ChatActivityEnterView.U7;
                kb kbVar = chatActivityEnterView.V;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.L0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                gw1 gw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.Q7 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.T0()) {
                    chatActivityEnterView2.s0 = new vw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.Q7) {
                        chatActivityEnterView2.N0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.N0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.f() > bm.M(20.0f)) {
                    int p0 = chatActivityEnterView2.O3.p0();
                    int f9 = chatActivityEnterView2.O3.f();
                    if (f9 <= bm.M(20.0f)) {
                        p0 += f9;
                    }
                    if (chatActivityEnterView2.X0) {
                        p0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (p0 < bm.M(200.0f)) {
                        chatActivityEnterView2.v0 = new vw1(chatActivityEnterView2, (byte) 17);
                        chatActivityEnterView2.V();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.s() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    qy1 qy1Var = chatActivityEnterView2.r0;
                    if (qy1Var != null) {
                        qy1Var.e = false;
                        qy1Var.l(new pza[0]);
                        return;
                    }
                    oj7 s1 = oj7.s1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.Q7) {
                        peer = chatActivityEnterView2.O3.g();
                    } else {
                        oj7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull N0 = oj7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                        if (N0 != null) {
                            peer2 = N0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = N0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.O3.s() != null && !chatActivityEnterView2.O3.s().peers.isEmpty()) {
                        peer = chatActivityEnterView2.O3.s().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = bf2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.Q7) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        gw1Var.getParentLayout().getOverlayContainerView();
                    }
                    qy1 qy1Var2 = new qy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer4, chatActivityEnterView2.O3.s(), new cf(chatActivityEnterView2, peer2, s1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = qy1Var2;
                    qy1Var2.e = true;
                    qy1Var2.c = (short) 220;
                    qy1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i12 = -bm.M(4.0f);
                    int[] iArr = new int[2];
                    if (bm.R1() && gw1Var != null) {
                        gw1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i12;
                    } else {
                        i = i12;
                    }
                    int p02 = chatActivityEnterView2.O3.p0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int f10 = chatActivityEnterView2.O3.f();
                    if (f10 <= bm.M(20.0f)) {
                        p02 += f10;
                    }
                    if (chatActivityEnterView2.X0) {
                        p02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i13 = (i12 << 1) + p02;
                    if (gw1Var != null && gw1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = bm.m;
                    }
                    if (measuredHeight < (i13 - i2) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i12) - bm.M(2.0f);
                    } else {
                        if (gw1Var != null && gw1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = bm.m;
                        }
                        chatActivityEnterView2.r0.p.getLayoutParams().height = ((p02 - i3) - bm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final qy1 qy1Var3 = chatActivityEnterView2.r0;
                    View view2 = qy1Var3.v;
                    gg9 gg9Var = qy1Var3.w;
                    TLRPC.Peer peer5 = qy1Var3.s;
                    xga xgaVar = qy1Var3.p;
                    v86 v86Var = qy1Var3.u;
                    ArrayList arrayList = qy1Var3.A;
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        ((pza) obj).d();
                    }
                    arrayList.clear();
                    v86Var.setPivotX(bm.M(8.0f));
                    v86Var.setPivotY(v86Var.getMeasuredHeight() - bm.M(8.0f));
                    xgaVar.setPivotX(0.0f);
                    xgaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = qy1Var3.t.peers;
                    if (peer5 != null) {
                        int M = bm.M(54.0f);
                        c = 3;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        c2 = 2;
                        int i15 = 0;
                        while (i15 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i15).peer;
                            View view3 = view2;
                            gg9 gg9Var2 = gg9Var;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i15++;
                                        view2 = view3;
                                        gg9Var = gg9Var2;
                                    }
                                }
                            }
                            if (i15 != arrayList2.size() - 1 && gg9Var2.getMeasuredHeight() < size2) {
                                i5 = gg9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            qy1Var3.x.g1(i15, (size2 - ((arrayList2.size() - 2) * M)) + bm.M(7.0f) + i5);
                            if (gg9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 3;
                        c2 = 2;
                    }
                    v86Var.setScaleX(0.25f);
                    v86Var.setScaleY(0.25f);
                    xgaVar.setAlpha(0.25f);
                    pza pzaVar = new pza(v86Var, pza.q);
                    pzaVar.m = ds1.n(1.0f, 750.0f, 1.0f);
                    pzaVar.b(new rv3() {
                        @Override
                        public final void a(pza pzaVar2, float f11, float f12) {
                            byte b3 = r2;
                            qy1 qy1Var4 = qy1Var3;
                            switch (b3) {
                                case 0:
                                    qy1Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    qy1Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    pza pzaVar2 = new pza(v86Var, pza.r);
                    pzaVar2.m = ds1.n(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    pzaVar2.b(new rv3() {
                        @Override
                        public final void a(pza pzaVar22, float f11, float f12) {
                            byte b32 = b3;
                            qy1 qy1Var4 = qy1Var3;
                            switch (b32) {
                                case 0:
                                    qy1Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    qy1Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    pv3 pv3Var = pza.v;
                    pza pzaVar3 = new pza(v86Var, pv3Var);
                    pzaVar3.m = ds1.n(1.0f, 750.0f, 1.0f);
                    pza pzaVar4 = new pza(xgaVar, pv3Var);
                    pzaVar4.m = ds1.n(1.0f, 750.0f, 1.0f);
                    pza[] pzaVarArr = new pza[4];
                    pzaVarArr[0] = pzaVar;
                    pzaVarArr[1] = pzaVar2;
                    pzaVarArr[c2] = pzaVar3;
                    pzaVarArr[c] = pzaVar4;
                    for (pza pzaVar5 : Arrays.asList(pzaVarArr)) {
                        arrayList.add(pzaVar5);
                        pzaVar5.a(new g31(qy1Var3, pzaVar5, (byte) 6));
                        pzaVar5.h();
                    }
                    qy1 qy1Var4 = chatActivityEnterView2.r0;
                    chatActivityEnterView2.t0 = i;
                    chatActivityEnterView2.u0 = i4;
                    qy1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.q0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                int i16 = ChatActivityEnterView.U7;
                gw1 gw1Var2 = chatActivityEnterView.E3;
                by1 by1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.Y6 == null) {
                        chatActivityEnterView.Z6 = true;
                        if (chatActivityEnterView.B0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.Y6 = ofFloat;
                        ofFloat.addUpdateListener(new yn1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.Y6.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.Y6.setDuration(180L);
                        chatActivityEnterView.Y6.setInterpolator(f73.i);
                        chatActivityEnterView.Y6.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.V;
                if (kbVar2 == null || !kbVar2.f) {
                    if (by1Var.x) {
                        v06 v06Var = chatActivityEnterView.u7;
                        if (v06Var != null) {
                            v06Var.v();
                            chatActivityEnterView.u7 = null;
                            return;
                        }
                        az1 az1Var3 = chatActivityEnterView.F0;
                        if (az1Var3 != null && gw1Var2 != null) {
                            az1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.b2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            v06 v06Var2 = new v06(frameLayout, chatActivityEnterView.K4, by1Var, false, false, true);
                            v06Var2.p0 = bm.M(280.0f);
                            gw1.D6(new i97(v06Var2, chatActivityEnterView.F0), gw1Var2.h, true, true, true, true);
                            v06Var2.l0 = true;
                            v06Var2.p = new hk1(chatActivityEnterView, v06Var2, (byte) 26);
                            chatActivityEnterView.u7 = v06Var2;
                            v06Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.B0) {
                        chatActivityEnterView.i2();
                        return;
                    } else if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 0) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            tz1 tz1Var2 = chatActivityEnterView.V0;
                            if (tz1Var2 != null) {
                                tz1Var2.r(false);
                            }
                            az1 az1Var4 = chatActivityEnterView.F0;
                            if (az1Var4 != null) {
                                az1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.o4) {
                            chatActivityEnterView.Z1(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            bm.g3(new nx1(chatActivityEnterView, (byte) 4), 200L);
                            return;
                        }
                        chatActivityEnterView.o1();
                        return;
                    } else {
                        chatActivityEnterView.h2(1, 0, true, true);
                        tz1 tz1Var3 = chatActivityEnterView.V0;
                        az1 az1Var5 = chatActivityEnterView.F0;
                        if (az1Var5 != null && az1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (gw1Var2 != null) {
                            xm5 xm5Var = gw1Var2.N1;
                            if (xm5Var != null) {
                                if (xm5Var.W) {
                                    xm5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            gw1Var2.N1 = null;
                            if (z3) {
                                z2 = true;
                                tz1Var3.B(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        tz1Var3.B(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                int i17 = ChatActivityEnterView.U7;
                kb kbVar3 = chatActivityEnterView.V;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.C1();
                    return;
                }
                return;
            case 5:
                int i18 = ChatActivityEnterView.U7;
                chatActivityEnterView.l1();
                return;
            case 6:
                int i19 = ChatActivityEnterView.U7;
                chatActivityEnterView.p1();
                return;
            case 7:
                int i20 = ChatActivityEnterView.U7;
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.S();
                    return;
                }
                return;
            case 8:
                int i21 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            bm.D3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    zz1 C = chatActivityEnterView.C();
                    chatActivityEnterView.R2 = C;
                    a61 d = a61.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = C.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                    nx1 nx1Var = new nx1(chatActivityEnterView, (byte) 5);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, nx1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i22 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (az1Var = chatActivityEnterView.F0) == null || !az1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.z();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (tz1Var = chatActivityEnterView.V0) != null) {
                                tz1Var.O(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.O(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.Z1(!chatActivityEnterView.o4, true, false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                int i23 = ChatActivityEnterView.U7;
                nq0 nq0Var = chatActivityEnterView.m0;
                boolean z5 = nq0Var.w;
                nq0Var.setOpened(!z5);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.J0()) {
                    if (!z5) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.r1();
                            return;
                        }
                        bm.g3(new nx1(chatActivityEnterView, (byte) 19), 275L);
                        chatActivityEnterView.M0(false);
                        return;
                    }
                    return;
                }
                yy1 yy1Var = chatActivityEnterView.n0;
                if (!z5) {
                    if (yy1Var == null) {
                        yy1 yy1Var2 = new yy1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.n0 = yy1Var2;
                        cv cvVar = yy1Var2.c;
                        chatActivityEnterView.getContext();
                        cvVar.setLayoutManager(new qb6());
                        cv cvVar2 = chatActivityEnterView.n0.c;
                        ?? lg9Var = new lg9();
                        lg9Var.c = new ArrayList();
                        lg9Var.d = new ArrayList();
                        lg9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = lg9Var;
                        cvVar2.setAdapter(lg9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new zy1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new oy1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, l3f.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        wo6 wo6Var = chatActivityEnterView.x7;
                        if (wo6Var != null) {
                            chatActivityEnterView.o0.E(wo6Var);
                        }
                        chatActivityEnterView.s2();
                    }
                    yy1 yy1Var3 = chatActivityEnterView.n0;
                    if (yy1Var3.getVisibility() != 0) {
                        yy1Var3.setVisibility(0);
                        yy1Var3.c.A0(0);
                        yy1Var3.n = true;
                        yy1Var3.f = false;
                        return;
                    } else if (yy1Var3.f) {
                        yy1Var3.f = false;
                        yy1Var3.a();
                        yy1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (yy1Var != null) {
                    yy1Var.c();
                    return;
                } else {
                    return;
                }
            case 11:
                int i24 = ChatActivityEnterView.U7;
                az1 az1Var6 = chatActivityEnterView.F0;
                if (az1Var6 == null) {
                    str = "";
                } else {
                    str = az1Var6.getText().toString();
                }
                int indexOf = str.indexOf(32);
                if (indexOf != -1 && indexOf != str.length() - 1) {
                    chatActivityEnterView.setFieldText(str.substring(0, indexOf + 1));
                    return;
                } else {
                    chatActivityEnterView.setFieldText("");
                    return;
                }
            case 12:
                int i25 = ChatActivityEnterView.U7;
                ed7 ed7Var = chatActivityEnterView.M0;
                if (ed7Var == null || ed7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.D1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i26 = ChatActivityEnterView.U7;
                chatActivityEnterView.p1();
                return;
            case 14:
                int i27 = ChatActivityEnterView.U7;
                vy1 vy1Var = chatActivityEnterView.O0;
                if (vy1Var != null && vy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new my1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 15:
                int i28 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                vy1 vy1Var2 = chatActivityEnterView3.O0;
                if (vy1Var2 != null && vy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                int i29 = ChatActivityEnterView.U7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                vy1 vy1Var3 = chatActivityEnterView4.O0;
                if (vy1Var3 != null && vy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                return;
            case 17:
                int i30 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.S7 == 3 && (e02Var = chatActivityEnterView.O3) != null) {
                    e02Var.V0();
                    return;
                }
                return;
            case 18:
                int i31 = ChatActivityEnterView.U7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (af9Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && af9Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (jb9Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            jb9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - bm.M(3.0f);
                            chatActivityEnterView.y7 = SystemClock.uptimeMillis() + 380;
                            dy1 dy1Var = chatActivityEnterView.g2;
                            if (dy1Var != null) {
                                dy1Var.invalidate();
                            }
                            bm.g3(new hk1(chatActivityEnterView, tL_document, (byte) 24), 100L);
                            try {
                                chatActivityEnterView.h1.performHapticFeedback(3, 2);
                            } catch (Exception unused4) {
                            }
                            l lVar = chatActivityEnterView.D2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView.H5 = 0.0f;
                            chatActivityEnterView.G5 = 0.0f;
                            ValueAnimator valueAnimator = chatActivityEnterView.F5;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            chatActivityEnterView.F5 = ofFloat2;
                            ofFloat2.setDuration(160L);
                            chatActivityEnterView.F5.setInterpolator(f73.g);
                            chatActivityEnterView.F5.addUpdateListener(new zw1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            jyc jycVar = chatActivityEnterView.r1;
                            if (jycVar != null && (aycVar = jycVar.O) != null && aycVar.Q) {
                                aycVar.Q = false;
                                aycVar.e0 = -1;
                                aycVar.invalidate();
                            }
                            af9 af9Var2 = chatActivityEnterView.i1;
                            py1 py1Var = new py1(chatActivityEnterView);
                            RectF rectF = af9Var2.f0;
                            k5b k5bVar = af9Var2.I0;
                            if (af9Var2.S0 == null && !af9Var2.W0) {
                                int width2 = af9Var2.getWidth();
                                int height2 = af9Var2.getHeight();
                                if (af9Var2.d0 && width2 > 0 && height2 > 0) {
                                    af9Var2.setPlaying(false);
                                    af9Var2.p0 = false;
                                    af9Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f11 = width2;
                                        rectF.set(0.0f, 0.0f, f11, height2);
                                        af9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i32 = width2;
                                        int i33 = height2;
                                        af9Var2.Z0 = af9Var2.f();
                                        if (width < f11 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        af9Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(bm.p * 0.75f));
                                        int i34 = 0;
                                        for (int i35 = 0; i35 < i33; i35 += max) {
                                            for (int i36 = 0; i36 < i32; i36 += max) {
                                                int i37 = iArr4[(i35 * i32) + i36];
                                                if ((i37 >>> 24) > 60) {
                                                    if (af9Var2.e(i37)) {
                                                        i34++;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        }
                                        if (i34 > 1100) {
                                            f2 = 1100.0f / i34;
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        if (i8 > 0) {
                                            f3 = Math.min(1.0f, 360.0f / i8);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        k5bVar.a();
                                        k5bVar.T = 0.0f;
                                        k5bVar.S = 0.0f;
                                        k5bVar.e(af9Var2.Z0);
                                        k5bVar.b = k5b.l(gyb.u0(gyb.Je, af9Var2.a), af9Var2.Z0);
                                        float f12 = bm.p;
                                        int i38 = 0;
                                        int i39 = 0;
                                        int i40 = 0;
                                        while (i38 < i33) {
                                            int i41 = 0;
                                            while (i41 < i32) {
                                                int i42 = iArr4[(i38 * i32) + i41];
                                                int i43 = i32;
                                                int i44 = i33;
                                                if ((i42 >>> 24) > 60) {
                                                    i40++;
                                                    int i45 = i40 * 7;
                                                    float c4 = af9.c(i45 + 3);
                                                    if (af9Var2.e(i42)) {
                                                        f7 = f2;
                                                    } else {
                                                        f7 = f3;
                                                    }
                                                    if (c4 <= f7) {
                                                        if (af9Var2.Y0) {
                                                            f8 = i41 / f11;
                                                        } else {
                                                            f8 = 1.0f - (i41 / f11);
                                                        }
                                                        float c5 = af9.c(i45 + 13) * 0.04f;
                                                        float c6 = af9.c(i45 + 11);
                                                        float f13 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f14 = max;
                                                        i6 = max;
                                                        float f15 = (f13 * f14) + i41;
                                                        float f16 = i38;
                                                        i7 = i38;
                                                        float c7 = af9.c(i45 + 12) - 0.5f;
                                                        float f17 = (c7 * f14) + f16;
                                                        f6 = f3;
                                                        float j4 = ds1.j(c6, 0.25f, 0.25f, width - f15, f15);
                                                        f4 = height;
                                                        af9Var2.I0.j(f15, f17, j4, Math.min(f17, f4) - (((af9.c(i45 + 14) * 9.0f) + 3.0f) * f12), o40.y(c7, 4.0f, f12, width), o40.y(f13, 4.0f, f12, f4), n4c.f(f8, 0.3f, 0.8f, (af9.c(i45 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f8)) * 760.0f) / 1000.0f);
                                                        i39++;
                                                        i41 += i6;
                                                        height = f4;
                                                        f3 = f6;
                                                        i32 = i43;
                                                        i33 = i44;
                                                        f2 = f5;
                                                        max = i6;
                                                        i38 = i7;
                                                    }
                                                }
                                                f4 = height;
                                                i6 = max;
                                                i7 = i38;
                                                f5 = f2;
                                                f6 = f3;
                                                i41 += i6;
                                                height = f4;
                                                f3 = f6;
                                                i32 = i43;
                                                i33 = i44;
                                                f2 = f5;
                                                max = i6;
                                                i38 = i7;
                                            }
                                            i38 += max;
                                            i33 = i33;
                                        }
                                        af9Var2.S0 = createBitmap;
                                        af9Var2.T0 = i39;
                                        af9Var2.V0 = py1Var;
                                        af9Var2.U0 = SystemClock.uptimeMillis();
                                        af9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        py1Var.a();
                                        return;
                                    }
                                }
                                py1Var.a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    chatActivityEnterView.A1();
                    return;
                }
                return;
            case 19:
                int i46 = ChatActivityEnterView.U7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    az1 az1Var7 = chatActivityEnterView.F0;
                    if (az1Var7 != null) {
                        az1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 1) {
                        if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 1) {
                            chatActivityEnterView.h2(0, 1, true, false);
                        }
                    } else {
                        chatActivityEnterView.h2(1, 1, true, true);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    az1 az1Var8 = chatActivityEnterView.F0;
                    if (az1Var8 != null) {
                        az1Var8.requestFocus();
                    }
                    chatActivityEnterView.n1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, false, false, true);
                    return;
                }
                return;
            case 20:
                int i47 = ChatActivityEnterView.U7;
                e02 e02Var3 = chatActivityEnterView.O3;
                if (e02Var3 != null && !e02Var3.e()) {
                    e02 e02Var4 = chatActivityEnterView.O3;
                    j02 j02Var = chatActivityEnterView.G0;
                    e02Var4.S0(j02Var, ((yva) j02Var.c).getText(), true);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            default:
                int i48 = ChatActivityEnterView.U7;
                chatActivityEnterView.v0();
                return;
        }
    }
}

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
public final class ww1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public ww1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.W7;
        SharedPreferences.Editor edit = qh7.s1(chatActivityEnterView.R).a4.edit();
        boolean z = true;
        if (tk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (qh7.s1(chatActivityEnterView.R).n4.N0.f && qh7.s1(chatActivityEnterView.R).n4.M0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = qh7.s1(chatActivityEnterView.R).Y1(uic.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            ul.T3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().t8 == null || !tk0.e(chatActivityEnterView.getParentFragment().t8.birthday)) {
            z = false;
        }
        wd wdVar = new wd(3, null, chatActivityEnterView.getContext());
        wdVar.t(200L);
        wdVar.setOnCancelListener(new ku0(chatActivityEnterView, ro0.l(chatActivityEnterView.R, null, new dx1(chatActivityEnterView, wdVar, i2, z)), (byte) 3));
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
        wc9 wc9Var;
        g99 g99Var;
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
        kvc kvcVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    ip3 ip3Var = chatActivityEnterView.j1;
                    if (ip3Var != null && ip3Var.s()) {
                        ip3 ip3Var2 = chatActivityEnterView.j1;
                        if (ip3Var2.p0 && ip3Var2.s()) {
                            ip3Var2.v();
                        }
                    } else {
                        ip3 ip3Var3 = chatActivityEnterView.j1;
                        if (ip3Var3 != null && ip3Var3.r()) {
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
                int i10 = ChatActivityEnterView.W7;
                jb jbVar = chatActivityEnterView.V;
                if ((jbVar == null || !jbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.Y0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                gw1 gw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.S7 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.T0()) {
                    chatActivityEnterView2.s0 = new tw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.S7) {
                        chatActivityEnterView2.N0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.N0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.i() > ul.M(20.0f)) {
                    int I0 = chatActivityEnterView2.O3.I0();
                    int i12 = chatActivityEnterView2.O3.i();
                    if (i12 <= ul.M(20.0f)) {
                        I0 += i12;
                    }
                    if (chatActivityEnterView2.X0) {
                        I0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (I0 < ul.M(200.0f)) {
                        chatActivityEnterView2.v0 = new tw1(chatActivityEnterView2, (byte) 17);
                        chatActivityEnterView2.V();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.w() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    py1 py1Var = chatActivityEnterView2.r0;
                    if (py1Var != null) {
                        py1Var.e = false;
                        py1Var.l(new jxa[0]);
                        return;
                    }
                    qh7 s1 = qh7.s1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.S7) {
                        peer = chatActivityEnterView2.O3.j();
                    } else {
                        qh7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull N0 = qh7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                        if (N0 != null) {
                            peer2 = N0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = N0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.O3.w() != null && !chatActivityEnterView2.O3.w().peers.isEmpty()) {
                        peer = chatActivityEnterView2.O3.w().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = se2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.S7) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        gw1Var.getParentLayout().getOverlayContainerView();
                    }
                    py1 py1Var2 = new py1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer4, chatActivityEnterView2.O3.w(), new we(chatActivityEnterView2, peer2, s1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = py1Var2;
                    py1Var2.e = true;
                    py1Var2.c = (short) 220;
                    py1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i13 = -ul.M(4.0f);
                    int[] iArr = new int[2];
                    if (ul.Q1() && gw1Var != null) {
                        gw1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i13;
                    } else {
                        i = i13;
                    }
                    int I02 = chatActivityEnterView2.O3.I0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int i14 = chatActivityEnterView2.O3.i();
                    if (i14 <= ul.M(20.0f)) {
                        I02 += i14;
                    }
                    if (chatActivityEnterView2.X0) {
                        I02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i15 = (i13 << 1) + I02;
                    if (gw1Var != null && gw1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = ul.m;
                    }
                    if (measuredHeight < (i15 - i2) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i13) - ul.M(2.0f);
                    } else {
                        if (gw1Var != null && gw1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = ul.m;
                        }
                        chatActivityEnterView2.r0.p.getLayoutParams().height = ((I02 - i3) - ul.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final py1 py1Var3 = chatActivityEnterView2.r0;
                    View view2 = py1Var3.v;
                    ce9 ce9Var = py1Var3.w;
                    TLRPC.Peer peer5 = py1Var3.s;
                    zea zeaVar = py1Var3.p;
                    p66 p66Var = py1Var3.u;
                    ArrayList arrayList = py1Var3.A;
                    int size = arrayList.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj = arrayList.get(i16);
                        i16++;
                        ((jxa) obj).d();
                    }
                    arrayList.clear();
                    p66Var.setPivotX(ul.M(8.0f));
                    p66Var.setPivotY(p66Var.getMeasuredHeight() - ul.M(8.0f));
                    zeaVar.setPivotX(0.0f);
                    zeaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = py1Var3.t.peers;
                    if (peer5 != null) {
                        int M = ul.M(54.0f);
                        c = 3;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        c2 = 2;
                        int i17 = 0;
                        while (i17 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i17).peer;
                            View view3 = view2;
                            ce9 ce9Var2 = ce9Var;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i17++;
                                        view2 = view3;
                                        ce9Var = ce9Var2;
                                    }
                                }
                            }
                            if (i17 != arrayList2.size() - 1 && ce9Var2.getMeasuredHeight() < size2) {
                                i5 = ce9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            py1Var3.x.g1(i17, (size2 - ((arrayList2.size() - 2) * M)) + ul.M(7.0f) + i5);
                            if (ce9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 3;
                        c2 = 2;
                    }
                    p66Var.setScaleX(0.25f);
                    p66Var.setScaleY(0.25f);
                    zeaVar.setAlpha(0.25f);
                    jxa jxaVar = new jxa(p66Var, jxa.q);
                    jxaVar.m = iq1.l(1.0f, 750.0f, 1.0f);
                    jxaVar.b(new yu3() {
                        @Override
                        public final void a(jxa jxaVar2, float f9, float f10) {
                            byte b3 = r2;
                            py1 py1Var4 = py1Var3;
                            switch (b3) {
                                case 0:
                                    py1Var4.p.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    py1Var4.p.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    jxa jxaVar2 = new jxa(p66Var, jxa.r);
                    jxaVar2.m = iq1.l(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    jxaVar2.b(new yu3() {
                        @Override
                        public final void a(jxa jxaVar22, float f9, float f10) {
                            byte b32 = b3;
                            py1 py1Var4 = py1Var3;
                            switch (b32) {
                                case 0:
                                    py1Var4.p.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    py1Var4.p.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    wu3 wu3Var = jxa.v;
                    jxa jxaVar3 = new jxa(p66Var, wu3Var);
                    jxaVar3.m = iq1.l(1.0f, 750.0f, 1.0f);
                    jxa jxaVar4 = new jxa(zeaVar, wu3Var);
                    jxaVar4.m = iq1.l(1.0f, 750.0f, 1.0f);
                    jxa[] jxaVarArr = new jxa[4];
                    jxaVarArr[0] = jxaVar;
                    jxaVarArr[1] = jxaVar2;
                    jxaVarArr[c2] = jxaVar3;
                    jxaVarArr[c] = jxaVar4;
                    for (jxa jxaVar5 : Arrays.asList(jxaVarArr)) {
                        arrayList.add(jxaVar5);
                        jxaVar5.a(new b31(py1Var3, jxaVar5, (byte) 6));
                        jxaVar5.h();
                    }
                    py1 py1Var4 = chatActivityEnterView2.r0;
                    chatActivityEnterView2.t0 = i;
                    chatActivityEnterView2.u0 = i4;
                    py1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.q0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                int i18 = ChatActivityEnterView.W7;
                gw1 gw1Var2 = chatActivityEnterView.E3;
                ay1 ay1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.a7 == null) {
                        chatActivityEnterView.b7 = true;
                        if (chatActivityEnterView.B0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.a7 = ofFloat;
                        ofFloat.addUpdateListener(new xn1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.a7.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.a7.setDuration(180L);
                        chatActivityEnterView.a7.setInterpolator(n63.i);
                        chatActivityEnterView.a7.start();
                        return;
                    }
                    return;
                }
                jb jbVar2 = chatActivityEnterView.V;
                if (jbVar2 == null || !jbVar2.f) {
                    if (ay1Var.x) {
                        sy5 sy5Var = chatActivityEnterView.w7;
                        if (sy5Var != null) {
                            sy5Var.v();
                            chatActivityEnterView.w7 = null;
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
                            sy5 sy5Var2 = new sy5(frameLayout, chatActivityEnterView.K4, ay1Var, false, false, true);
                            sy5Var2.p0 = ul.M(280.0f);
                            gw1.E6(new p77(sy5Var2, chatActivityEnterView.F0), gw1Var2.h, true, true, true, true);
                            sy5Var2.l0 = true;
                            sy5Var2.p = new qk1(chatActivityEnterView, sy5Var2, (byte) 27);
                            chatActivityEnterView.w7 = sy5Var2;
                            sy5Var2.c0();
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
                                tz1Var2.s(false);
                            }
                            az1 az1Var4 = chatActivityEnterView.F0;
                            if (az1Var4 != null) {
                                az1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.o4) {
                            chatActivityEnterView.Z1(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            ul.f3(new mx1(chatActivityEnterView, (byte) 4), 200L);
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
                            uk5 uk5Var = gw1Var2.N1;
                            if (uk5Var != null) {
                                if (uk5Var.W) {
                                    uk5Var.f(true);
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
                int i19 = ChatActivityEnterView.W7;
                jb jbVar3 = chatActivityEnterView.V;
                if ((jbVar3 == null || !jbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.b2();
                    return;
                }
                return;
            case 5:
                int i20 = ChatActivityEnterView.W7;
                chatActivityEnterView.l1();
                return;
            case 6:
                int i21 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                return;
            case 7:
                int i22 = ChatActivityEnterView.W7;
                e02 e02Var2 = chatActivityEnterView.O3;
                if (e02Var2 != null) {
                    e02Var2.o0();
                    return;
                }
                return;
            case 8:
                int i23 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            ul.C3(3.5f, numberTextView, null);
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
                    v51 d = v51.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = C.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                    mx1 mx1Var = new mx1(chatActivityEnterView, (byte) 5);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, mx1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i24 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (az1Var = chatActivityEnterView.F0) == null || !az1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                chatActivityEnterView.V0.s(true);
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
                int i25 = ChatActivityEnterView.W7;
                hq0 hq0Var = chatActivityEnterView.m0;
                boolean z5 = hq0Var.w;
                hq0Var.setOpened(!z5);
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
                        ul.f3(new mx1(chatActivityEnterView, (byte) 19), 275L);
                        chatActivityEnterView.M0(false);
                        return;
                    }
                    return;
                }
                xy1 xy1Var = chatActivityEnterView.n0;
                if (!z5) {
                    if (xy1Var == null) {
                        xy1 xy1Var2 = new xy1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.n0 = xy1Var2;
                        xu xuVar = xy1Var2.c;
                        chatActivityEnterView.getContext();
                        xuVar.setLayoutManager(new l96());
                        xu xuVar2 = chatActivityEnterView.n0.c;
                        ?? ie9Var = new ie9();
                        ie9Var.c = new ArrayList();
                        ie9Var.d = new ArrayList();
                        ie9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = ie9Var;
                        xuVar2.setAdapter(ie9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new zy1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new ny1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, n0f.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        qm6 qm6Var = chatActivityEnterView.z7;
                        if (qm6Var != null) {
                            chatActivityEnterView.o0.E(qm6Var);
                        }
                        chatActivityEnterView.s2();
                    }
                    xy1 xy1Var3 = chatActivityEnterView.n0;
                    if (xy1Var3.getVisibility() != 0) {
                        xy1Var3.setVisibility(0);
                        xy1Var3.c.z0(0);
                        xy1Var3.n = true;
                        xy1Var3.f = false;
                        return;
                    } else if (xy1Var3.f) {
                        xy1Var3.f = false;
                        xy1Var3.a();
                        xy1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (xy1Var != null) {
                    xy1Var.c();
                    return;
                } else {
                    return;
                }
            case 11:
                int i26 = ChatActivityEnterView.W7;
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
                int i27 = ChatActivityEnterView.W7;
                kb7 kb7Var = chatActivityEnterView.M0;
                if (kb7Var == null || kb7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.D1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i28 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                return;
            case 14:
                int i29 = ChatActivityEnterView.W7;
                uy1 uy1Var = chatActivityEnterView.O0;
                if (uy1Var != null && uy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                xj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new ly1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 15:
                int i30 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                uy1 uy1Var2 = chatActivityEnterView3.O0;
                if (uy1Var2 != null && uy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                int i31 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                uy1 uy1Var3 = chatActivityEnterView4.O0;
                if (uy1Var3 != null && uy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                return;
            case 17:
                int i32 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.U7 == 3 && (e02Var = chatActivityEnterView.O3) != null) {
                    e02Var.k1();
                    return;
                }
                return;
            case 18:
                int i33 = ChatActivityEnterView.W7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (wc9Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && wc9Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (g99Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            g99Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - ul.M(3.0f);
                            chatActivityEnterView.A7 = SystemClock.uptimeMillis() + 380;
                            cy1 cy1Var = chatActivityEnterView.g2;
                            if (cy1Var != null) {
                                cy1Var.invalidate();
                            }
                            ul.f3(new qk1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                            chatActivityEnterView.F5.setInterpolator(n63.g);
                            chatActivityEnterView.F5.addUpdateListener(new xw1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            svc svcVar = chatActivityEnterView.r1;
                            if (svcVar != null && (kvcVar = svcVar.L) != null && kvcVar.R) {
                                kvcVar.R = false;
                                kvcVar.f0 = -1;
                                kvcVar.invalidate();
                            }
                            wc9 wc9Var2 = chatActivityEnterView.i1;
                            oy1 oy1Var = new oy1(chatActivityEnterView);
                            RectF rectF = wc9Var2.f0;
                            b3b b3bVar = wc9Var2.I0;
                            if (wc9Var2.S0 == null && !wc9Var2.W0) {
                                int width2 = wc9Var2.getWidth();
                                int height2 = wc9Var2.getHeight();
                                if (wc9Var2.d0 && width2 > 0 && height2 > 0) {
                                    wc9Var2.setPlaying(false);
                                    wc9Var2.p0 = false;
                                    wc9Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f9 = width2;
                                        rectF.set(0.0f, 0.0f, f9, height2);
                                        wc9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i34 = width2;
                                        int i35 = height2;
                                        wc9Var2.Z0 = wc9Var2.f();
                                        if (width < f9 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        wc9Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(ul.p * 0.75f));
                                        int i36 = 0;
                                        for (int i37 = 0; i37 < i35; i37 += max) {
                                            for (int i38 = 0; i38 < i34; i38 += max) {
                                                int i39 = iArr4[(i37 * i34) + i38];
                                                if ((i39 >>> 24) > 60) {
                                                    if (wc9Var2.e(i39)) {
                                                        i36++;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        }
                                        if (i36 > 1100) {
                                            f2 = 1100.0f / i36;
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        if (i8 > 0) {
                                            f3 = Math.min(1.0f, 360.0f / i8);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        b3bVar.a();
                                        b3bVar.T = 0.0f;
                                        b3bVar.S = 0.0f;
                                        b3bVar.e(wc9Var2.Z0);
                                        b3bVar.b = b3b.l(svb.w0(svb.Pe, wc9Var2.a), wc9Var2.Z0);
                                        float f10 = ul.p;
                                        int i40 = 0;
                                        int i41 = 0;
                                        int i42 = 0;
                                        while (i40 < i35) {
                                            int i43 = 0;
                                            while (i43 < i34) {
                                                int i44 = iArr4[(i40 * i34) + i43];
                                                int i45 = i34;
                                                int i46 = i35;
                                                if ((i44 >>> 24) > 60) {
                                                    i42++;
                                                    int i47 = i42 * 7;
                                                    float c4 = wc9.c(i47 + 3);
                                                    if (wc9Var2.e(i44)) {
                                                        f7 = f2;
                                                    } else {
                                                        f7 = f3;
                                                    }
                                                    if (c4 <= f7) {
                                                        if (wc9Var2.Y0) {
                                                            f8 = i43 / f9;
                                                        } else {
                                                            f8 = 1.0f - (i43 / f9);
                                                        }
                                                        float c5 = wc9.c(i47 + 13) * 0.04f;
                                                        float c6 = wc9.c(i47 + 11);
                                                        float f11 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f12 = max;
                                                        i6 = max;
                                                        float f13 = (f11 * f12) + i43;
                                                        float f14 = i40;
                                                        i7 = i40;
                                                        float c7 = wc9.c(i47 + 12) - 0.5f;
                                                        float f15 = (c7 * f12) + f14;
                                                        f6 = f3;
                                                        float i48 = iq1.i(c6, 0.25f, 0.25f, width - f13, f13);
                                                        f4 = height;
                                                        wc9Var2.I0.j(f13, f15, i48, Math.min(f15, f4) - (((wc9.c(i47 + 14) * 9.0f) + 3.0f) * f10), f10.x(c7, 4.0f, f10, width), f10.x(f11, 4.0f, f10, f4), pvb.z(f8, 0.3f, 0.8f, (wc9.c(i47 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f8)) * 760.0f) / 1000.0f);
                                                        i41++;
                                                        i43 += i6;
                                                        height = f4;
                                                        f3 = f6;
                                                        i34 = i45;
                                                        i35 = i46;
                                                        f2 = f5;
                                                        max = i6;
                                                        i40 = i7;
                                                    }
                                                }
                                                f4 = height;
                                                i6 = max;
                                                i7 = i40;
                                                f5 = f2;
                                                f6 = f3;
                                                i43 += i6;
                                                height = f4;
                                                f3 = f6;
                                                i34 = i45;
                                                i35 = i46;
                                                f2 = f5;
                                                max = i6;
                                                i40 = i7;
                                            }
                                            i40 += max;
                                            i35 = i35;
                                        }
                                        wc9Var2.S0 = createBitmap;
                                        wc9Var2.T0 = i41;
                                        wc9Var2.V0 = oy1Var;
                                        wc9Var2.U0 = SystemClock.uptimeMillis();
                                        wc9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        oy1Var.a();
                                        return;
                                    }
                                }
                                oy1Var.a();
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
                int i49 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.s(false);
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
                int i50 = ChatActivityEnterView.W7;
                e02 e02Var3 = chatActivityEnterView.O3;
                if (e02Var3 != null && !e02Var3.e()) {
                    e02 e02Var4 = chatActivityEnterView.O3;
                    i02 i02Var = chatActivityEnterView.G0;
                    e02Var4.d1(i02Var, ((tta) i02Var.c).getText(), true);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            default:
                int i51 = ChatActivityEnterView.W7;
                chatActivityEnterView.v0();
                return;
        }
    }
}

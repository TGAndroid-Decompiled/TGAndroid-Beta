package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class wg1 extends e implements kp7 {
    public static int R0 = 10;
    public static final int[] S0 = {op7.T, op7.r, op7.s, op7.C, op7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final kg1 D0;
    public ey6 E;
    public ng1 E0;
    public tg1 F;
    public final ArrayList F0;
    public TextView G;
    public final zj6 G0;
    public fw1 H;
    public ig1 H0;
    public FrameLayout I;
    public int I0;
    public i92 J;
    public eg1 J0;
    public LinearLayout K;
    public bd2 K0;
    public ImageView L;
    public int L0;
    public xb M;
    public final vg1 M0;
    public dm1 N;
    public long N0;
    public r7 O;
    public int O0;
    public long P;
    public int P0;
    public boolean Q;
    public final RectF Q0;
    public boolean R;
    public AnimatorSet S;
    public boolean T;
    public final int[] U;
    public boolean V;
    public boolean W;
    public i02 X;
    public ug1 Y;
    public s67 Z;
    public final l15 a;
    public TLRPC.ChannelParticipant a0;
    public final lm0 b;
    public FrameLayout b0;
    public final lm0 c;
    public ImageView c0;
    public final as3 d;
    public yoa d0;
    public final int e;
    public zd e0;
    public final TLRPC.Chat f;
    public jy f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final zj6 m0;
    public FrameLayout n;
    public final zj6 n0;
    public final HashMap o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public View r;
    public final HashSet r0;
    public RadialProgressView s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public ArrayList v0;
    public fv w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public zs y;
    public zj6 y0;
    public final qo z0;

    public wg1(TLRPC.Chat chat) {
        super(null);
        int L;
        int L2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new zj6();
        this.n0 = new zj6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new qo(S0);
        this.A0 = new HashMap();
        this.D0 = new kg1(this);
        this.F0 = new ArrayList();
        this.G0 = new zj6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new vg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        o05 o05Var = this.glassEngine;
        o05Var.a = new bg1(this);
        o05Var.d = new z05(hm.L(48.0f));
        ?? obj = new Object();
        this.a = obj;
        lm0 lm0Var = new lm0(obj, obj, obj);
        this.b = lm0Var;
        lm0Var.j = this.glassEngine;
        if (Build.VERSION.SDK_INT >= 31 && rha.f()) {
            as3 as3Var = new as3(false);
            this.d = as3Var;
            this.glassEngine.a(as3Var);
            k15 k15Var = new k15(obj);
            k15Var.d = as3Var;
            k15Var.e = -3;
            k15Var.f = obj;
            if (ga6.e(262144)) {
                k15 k15Var2 = new k15(obj);
                k15Var2.d = as3Var;
                k15Var2.e = -2;
                k15Var2.f = obj;
                lm0 lm0Var2 = new lm0(k15Var2, k15Var2, k15Var2);
                this.c = lm0Var2;
                lm0Var2.j = this.glassEngine;
                if (ga6.e(262144)) {
                    L2 = hm.L(8.0f);
                } else {
                    L2 = hm.L(48.0f);
                }
                lm0Var2.d = L2;
                lm0Var2.e = L2;
                lm0Var2.k = true;
                this.e = 0;
            } else {
                lm0 lm0Var3 = new lm0(k15Var, k15Var, k15Var);
                this.c = lm0Var3;
                lm0Var3.j = this.glassEngine;
                if (ga6.e(262144)) {
                    L = hm.L(8.0f);
                } else {
                    L = hm.L(48.0f);
                }
                lm0Var3.d = L;
                lm0Var3.e = L;
                this.e = hm.L(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            lm0 lm0Var4 = new lm0(obj, obj, obj);
            this.c = lm0Var4;
            lm0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static vu8 P0(CharSequence charSequence) {
        do2[] do2VarArr;
        if (charSequence instanceof Spannable) {
            for (do2 do2Var : (do2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), do2.class)) {
                if (do2Var != null) {
                    Drawable drawable = do2Var.c;
                    if (drawable instanceof vu8) {
                        return (vu8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int c0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int d0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static void d1(int i, s67 s67Var) {
        if (s67Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = s67Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = s67Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            s67Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = nd6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        s67Var.h5();
    }

    public static int e0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int f0(wg1 wg1Var) {
        return wg1Var.classGuid;
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = hm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            vl1.j();
            spannableStringBuilder.setSpan(vl1.g(hm.L(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int g0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int h0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int i0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int j0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int l0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int m0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int n0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int o0(wg1 wg1Var) {
        return wg1Var.currentAccount;
    }

    public static int p0(wg1 wg1Var) {
        return wg1Var.classGuid;
    }

    public static a w0(wg1 wg1Var) {
        return wg1Var.actionBar;
    }

    public static a x0(wg1 wg1Var) {
        return wg1Var.actionBar;
    }

    public static a y0(wg1 wg1Var) {
        return wg1Var.actionBar;
    }

    public final s67 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        s67 s67Var;
        s67 s67Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            s67Var = null;
            if (i < arrayList2.size()) {
                s67Var2 = (s67) arrayList2.get(i);
                if (s67Var2 != null && s67Var2.U == 1 && s67Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                s67Var2 = null;
                break;
            }
        }
        if (s67Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((s67) arrayList.get(0)).k.date;
            } catch (Exception e) {
                fd4.g(e, true);
            }
            s67Var2 = new s67(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(j2));
        s67Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            s67Var2.J0 = j;
        } else {
            s67Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new x00((byte) 2)).distinct().map(new cg1(this, (byte) 0)).filter(new ei((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s67.D5(nd6.G(arrayList.size(), str, join), "un1", Y1));
        if (z2 && arrayList.size() > 1) {
            vu8 P0 = P0(s67Var2.v);
            int i2 = 2131750968;
            if (P0 == null) {
                if (z) {
                    i2 = 2131750969;
                }
                P0 = new vu8(nd6.M0(i2, null));
                Typeface o = hm.o();
                io ioVar = P0.a;
                ioVar.x(o);
                ioVar.w(hm.L(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                io ioVar2 = P0.a;
                if (z) {
                    i2 = 2131750969;
                }
                ioVar2.t(nd6.M0(i2, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), hm.L(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new do2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        s67Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            s67Var = (s67) b10.g(1, arrayList);
        }
        if (s67Var != null) {
            long j3 = s67Var.T;
            zj6 zj6Var = this.G0;
            if (!zj6Var.d(j3)) {
                long j4 = s67Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                zj6Var.k(j4, Integer.valueOf(i3));
            }
            s67Var2.m1 = ((Integer) zj6Var.f(s67Var.T)).intValue();
        }
        return s67Var2;
    }

    public final void J0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg1.J0(android.os.Bundle, long):void");
    }

    public final void K0(s67 s67Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(2131689472, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
        if (s67Var.D == 3) {
            ieVar.U = nd6.M0(2131747877, null);
        } else {
            ieVar.U = nd6.a0(null, null, 2131747904, s67Var.F0().mime_type);
        }
        showDialog(ieVar);
    }

    public final void L0(boolean z) {
        int abs;
        zs zsVar = this.y;
        if (zsVar != null && !this.k0) {
            int K0 = zsVar.K0();
            int i = 1;
            if (K0 == -1) {
                abs = 0;
            } else {
                abs = Math.abs(this.y.M0() - K0) + 1;
            }
            if (abs > 0) {
                this.F.getClass();
                if (z) {
                    i = 4;
                }
                if (K0 <= i && !this.t0 && !this.s0) {
                    X0(false);
                }
            }
        }
    }

    public final boolean M0(android.view.View r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg1.M0(android.view.View, float, float):boolean");
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            zd zdVar = new zd((byte) 7, getParentActivity(), this);
            this.e0 = zdVar;
            zdVar.setOutlineProvider(new yj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            jy jyVar = new jy(getParentActivity());
            this.f0 = jyVar;
            jyVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, dve.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, dve.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            ug1 ug1Var = this.Y;
            zd zdVar2 = this.e0;
            int i = hm.u;
            ug1Var.addView(zdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        long j;
        s67 s67Var;
        long j2;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.F0.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList4 = this.p0;
            if (i3 < arrayList4.size()) {
                s67 s67Var2 = (s67) arrayList4.get(i3);
                if (s67Var2 != null && (tL_channelAdminLogEvent2 = s67Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (s67Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    s67Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    s67Var = (s67) arrayList4.get(i5);
                } else {
                    s67Var = null;
                }
                if (s67Var != null && (tL_channelAdminLogEvent = s67Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(s67Var2);
                } else {
                    arrayList2.add(s67Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = s67Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((s67) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((s67) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        s67 s67Var3 = (s67) b10.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(s67Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, s67Var3);
                            arrayList2.add(s67Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (s67) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = s67Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            s67Var3.M1 = true;
                            tg1 tg1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            tg1Var.g(i + size);
                            tg1 tg1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            tg1Var2.g(size + i2 + 1);
                        }
                        long j3 = s67Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(I0(j3, s67Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        s67 s67Var4 = (s67) b10.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(I0(s67Var4.T, s67Var4.L1.user_id, arrayList5, true, false));
                    }
                    arrayList.clear();
                } else {
                    arrayList = arrayList3;
                }
                i3 = i5;
                arrayList3 = arrayList;
            } else {
                ArrayList arrayList6 = this.q0;
                arrayList6.clear();
                arrayList6.addAll(arrayList2);
                return;
            }
        }
    }

    public final void Q0(boolean z) {
        if (this.N.getTag() != null && !this.Q) {
            if (!this.T || this.R) {
                this.N.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.S = animatorSet;
                    animatorSet.setDuration(150L);
                    this.S.playTogether(ObjectAnimator.ofFloat(this.N, "alpha", 0.0f));
                    this.S.addListener(new c91(this, (byte) 4));
                    this.S.setStartDelay(500L);
                    this.S.start();
                    return;
                }
                AnimatorSet animatorSet2 = this.S;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                    this.S = null;
                }
                this.N.setAlpha(0.0f);
            }
        }
    }

    public final void R0(int i) {
        as3 as3Var;
        if (Build.VERSION.SDK_INT >= 31 && (as3Var = this.d) != null) {
            if (nwd.a(i, 4)) {
                y05 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                as3Var.h(e);
            }
            ug1 ug1Var = this.Y;
            Objects.requireNonNull(ug1Var);
            as3Var.e(new ms0(ug1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void S0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg1.S0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232581, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(hm.L(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232581).mutate().getPadding(rect);
            asb.h(brb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), dve.o(-1, 8));
                } else {
                    Activity parentActivity = getParentActivity();
                    if (i3 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i3 == size - 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a8 a8Var = new a8(0, getResourceProvider(), parentActivity, z, z2);
                    a8Var.setMinimumWidth(hm.L(200.0f));
                    a8Var.j((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        a8Var.d(getThemedColor(brb.q7), getThemedColor(brb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new jg(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            hg1 hg1Var = new hg1(this, this.Y.getContext(), (byte) 0);
            hg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, dve.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            hg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            ig1 ig1Var = new ig1(this, hg1Var);
            this.H0 = ig1Var;
            ig1Var.e = true;
            ig1Var.c = (short) 220;
            ig1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            hg1Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - hg1Var.getMeasuredWidth()) + rect.left) - hm.L(28.0f);
            if (left < hm.L(6.0f)) {
                left = hm.L(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - hm.L(6.0f)) - hg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - hm.L(6.0f)) - hg1Var.getMeasuredWidth();
            }
            if (hm.O1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int L = hm.L(48.0f) + hg1Var.getMeasuredHeight();
            int Q = this.Y.Q();
            if (Q > hm.L(20.0f)) {
                height += Q;
            }
            if (L < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((L - rect.top) - rect.bottom > hm.L(240.0f)) {
                    i += hm.L(240.0f) - L;
                }
                if (i < this.w.getY() + hm.L(24.0f)) {
                    i = (int) (this.w.getY() + hm.L(24.0f));
                } else {
                    int i4 = height - L;
                    if (i > i4 - hm.L(8.0f)) {
                        i = i4 - hm.L(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = hm.m;
                }
                i = i2;
            }
            hg1Var.setMaxHeight(height - i);
            this.H0.showAtLocation(this.w, 51, left, i);
            this.H0.b();
        }
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull O0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (O0 = getMessagesController().O0(chat.id)) != null && O0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().M3;
                channelParticipant.peer = getMessagesController().z1(channelParticipant.user_id);
                long j = getMessagesController().M3;
                if (getMessagesController().Y1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new ag1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof jb) {
                ((jb) dialog).a1(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        s67 s67Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        ye7.t1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ye7.t1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            zj6 zj6Var = this.m0;
            if (zj6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                s67 s67Var2 = new s67(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (s67Var2.U >= 0) {
                    zj6Var.k(tL_channelAdminLogEvent.id, s67Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            s67 s67Var3 = (s67) arrayList.get(size);
            if (s67Var3 != null && s67Var3.U != 0 && s67Var3.L1() >= 0) {
                this.n0.k(s67Var3.L1(), s67Var3);
            }
            if (s67Var3 != null && (message = s67Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                s67Var = (s67) arrayList.get(i3);
                                if (s67Var.U != 1 && s67Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            s67Var = null;
                            break;
                        }
                    }
                    if (s67Var != null) {
                        s67Var3.C = s67Var;
                    }
                }
                arrayList2.add(s67Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            iu6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new eg1(this, (byte) 1), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        hm.T3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        tg1 tg1Var = this.F;
        if (tg1Var != null) {
            tg1Var.f();
        }
        r7 r7Var = this.O;
        if (r7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            r7Var.setVisibility(i);
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        a1(false);
        ye7.t1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ye7.t1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            zj6 zj6Var = this.m0;
            if (zj6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                s67 s67Var = new s67(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (s67Var.U >= 0 && (((tL_channelAdminLogEvent = s67Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !zj6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, s67Var);
                    zj6Var.k(tL_channelAdminLogEvent2.id, s67Var);
                    z = true;
                }
            }
        }
        if (this.F != null && z) {
            O0();
            this.F.f();
        }
    }

    public final void X0(boolean z) {
        tg1 tg1Var;
        if (!this.t0) {
            ArrayList arrayList = this.p0;
            if (z) {
                this.P = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    hm.T3(frameLayout, true, 0.3f, true, true);
                    this.I.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.m0.b();
                arrayList.clear();
                this.o0.clear();
                O0();
            }
            this.t0 = true;
            TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
            tL_channels_getAdminLog.channel = ye7.j1(this.f);
            tL_channels_getAdminLog.q = this.x0;
            tL_channels_getAdminLog.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                tL_channels_getAdminLog.max_id = this.P;
            } else {
                tL_channels_getAdminLog.max_id = 0L;
            }
            tL_channels_getAdminLog.min_id = 0L;
            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
            if (tL_channelAdminLogEventsFilter != null) {
                tL_channels_getAdminLog.flags |= 1;
                tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
            }
            if (this.y0 != null) {
                tL_channels_getAdminLog.flags |= 2;
                for (int i = 0; i < this.y0.m(); i++) {
                    tL_channels_getAdminLog.admins.add(ye7.t1(this.currentAccount).r1((TLRPC.User) this.y0.n(i)));
                }
            }
            g1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ag1(this, (byte) 3));
            if (z && (tg1Var = this.F) != null) {
                tg1Var.f();
            }
        }
    }

    public final void Y0() {
        if (this.w != null && !this.p0.isEmpty()) {
            this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
        }
    }

    public final void Z0() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ye7.j1(this.f);
        tL_channels_getAdminLog.q = this.x0;
        tL_channels_getAdminLog.limit = 10;
        tL_channels_getAdminLog.max_id = 0L;
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.y0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tL_channels_getAdminLog.admins.add(ye7.t1(this.currentAccount).r1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ag1(this, (byte) 0));
    }

    public final void a1(boolean z) {
        int i;
        long j;
        fv fvVar = this.w;
        if (fvVar != null && this.y != null && fvVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            bd2 bd2Var = null;
            int i2 = -1;
            for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
                View childAt = this.w.getChildAt(i3);
                this.w.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    int top = childAt.getTop();
                    if (z) {
                        if (top >= i) {
                        }
                        i = childAt.getTop();
                        bd2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        bd2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (bd2Var != null) {
                if (bd2Var instanceof bd2) {
                    j = bd2Var.getMessageObject().T;
                } else if (bd2Var instanceof dm1) {
                    j = bd2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - bd2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.wf));
        hashSet.add(Integer.valueOf(brb.vf));
        hashSet.add(Integer.valueOf(brb.Gc));
        hashSet.add(Integer.valueOf(brb.hf));
        hashSet.add(Integer.valueOf(brb.Ic));
        hashSet.add(Integer.valueOf(brb.Hc));
        hashSet.add(Integer.valueOf(brb.kf));
        hashSet.add(Integer.valueOf(brb.jf));
        hashSet.add(Integer.valueOf(brb.md));
        hashSet.add(Integer.valueOf(brb.af));
        hashSet.add(Integer.valueOf(brb.ld));
        hashSet.add(Integer.valueOf(brb.Ze));
        hashSet.add(Integer.valueOf(brb.Hb));
        hashSet.add(Integer.valueOf(brb.Fc));
        hashSet.add(Integer.valueOf(brb.Gb));
        hashSet.add(Integer.valueOf(brb.Ec));
        hashSet.add(Integer.valueOf(brb.Rb));
        hashSet.add(Integer.valueOf(brb.Ld));
        hashSet.add(Integer.valueOf(brb.Be));
        hashSet.add(Integer.valueOf(brb.Cc));
        hashSet.add(Integer.valueOf(brb.Ae));
        hashSet.add(Integer.valueOf(brb.Bc));
        hashSet.add(Integer.valueOf(brb.ze));
        hashSet.add(Integer.valueOf(brb.Ac));
        hashSet.add(Integer.valueOf(brb.ye));
        hashSet.add(Integer.valueOf(brb.zc));
        hashSet.add(Integer.valueOf(brb.xe));
        hashSet.add(Integer.valueOf(brb.yc));
        hashSet.add(Integer.valueOf(brb.we));
        hashSet.add(Integer.valueOf(brb.xc));
        hashSet.add(Integer.valueOf(brb.ve));
        hashSet.add(Integer.valueOf(brb.wc));
        hashSet.add(Integer.valueOf(brb.ue));
        hashSet.add(Integer.valueOf(brb.vc));
        hashSet.add(Integer.valueOf(brb.te));
        hashSet.add(Integer.valueOf(brb.uc));
        hashSet.add(Integer.valueOf(brb.se));
        hashSet.add(Integer.valueOf(brb.tc));
        hashSet.add(Integer.valueOf(brb.re));
        hashSet.add(Integer.valueOf(brb.sc));
        hashSet.add(Integer.valueOf(brb.qe));
        hashSet.add(Integer.valueOf(brb.rc));
        hashSet.add(Integer.valueOf(brb.pe));
        hashSet.add(Integer.valueOf(brb.qc));
        hashSet.add(Integer.valueOf(brb.me));
        hashSet.add(Integer.valueOf(brb.oe));
        hashSet.add(Integer.valueOf(brb.ne));
        hashSet.add(Integer.valueOf(brb.le));
        hashSet.add(Integer.valueOf(brb.mc));
        hashSet.add(Integer.valueOf(brb.ke));
        hashSet.add(Integer.valueOf(brb.lc));
        hashSet.add(Integer.valueOf(brb.je));
        hashSet.add(Integer.valueOf(brb.kc));
        hashSet.add(Integer.valueOf(brb.ie));
        hashSet.add(Integer.valueOf(brb.cc));
        hashSet.add(Integer.valueOf(brb.ge));
        hashSet.add(Integer.valueOf(brb.ec));
        hashSet.add(Integer.valueOf(brb.fe));
        hashSet.add(Integer.valueOf(brb.jc));
        hashSet.add(Integer.valueOf(brb.ee));
        hashSet.add(Integer.valueOf(brb.be));
        hashSet.add(Integer.valueOf(brb.ic));
        hashSet.add(Integer.valueOf(brb.ae));
        hashSet.add(Integer.valueOf(brb.hc));
        hashSet.add(Integer.valueOf(brb.Zd));
        hashSet.add(Integer.valueOf(brb.Yd));
        hashSet.add(Integer.valueOf(brb.Yb));
        hashSet.add(Integer.valueOf(brb.Ud));
        hashSet.add(Integer.valueOf(brb.Xb));
        hashSet.add(Integer.valueOf(brb.Td));
        hashSet.add(Integer.valueOf(brb.Sd));
        hashSet.add(Integer.valueOf(brb.Wb));
        hashSet.add(Integer.valueOf(brb.Rd));
        hashSet.add(Integer.valueOf(brb.Vb));
        hashSet.add(Integer.valueOf(brb.Qd));
        hashSet.add(Integer.valueOf(brb.Ub));
        hashSet.add(Integer.valueOf(brb.Pd));
        hashSet.add(Integer.valueOf(brb.Od));
        hashSet.add(Integer.valueOf(brb.Md));
        hashSet.add(Integer.valueOf(brb.Id));
        hashSet.add(Integer.valueOf(brb.Qb));
        hashSet.add(Integer.valueOf(brb.Hd));
        hashSet.add(Integer.valueOf(brb.Pb));
        hashSet.add(Integer.valueOf(brb.Fd));
        hashSet.add(Integer.valueOf(brb.Ed));
        hashSet.add(Integer.valueOf(brb.Dd));
        hashSet.add(Integer.valueOf(brb.Cd));
        hashSet.add(Integer.valueOf(brb.Ob));
        hashSet.add(Integer.valueOf(brb.Bd));
        hashSet.add(Integer.valueOf(brb.Ad));
        hashSet.add(Integer.valueOf(brb.zd));
        hashSet.add(Integer.valueOf(brb.xd));
        hashSet.add(Integer.valueOf(brb.wd));
        hashSet.add(Integer.valueOf(brb.qa));
        hashSet.add(Integer.valueOf(brb.r7));
        hashSet.add(Integer.valueOf(brb.zb));
        hashSet.add(Integer.valueOf(brb.vd));
        hashSet.add(Integer.valueOf(brb.ud));
        hashSet.add(Integer.valueOf(brb.Nb));
        hashSet.add(Integer.valueOf(brb.Mb));
        hashSet.add(Integer.valueOf(brb.td));
        hashSet.add(Integer.valueOf(brb.sd));
        hashSet.add(Integer.valueOf(brb.rd));
        hashSet.add(Integer.valueOf(brb.Lb));
        hashSet.add(Integer.valueOf(brb.Kb));
        hashSet.add(Integer.valueOf(brb.qd));
        hashSet.add(Integer.valueOf(brb.pd));
        hashSet.add(Integer.valueOf(brb.od));
        hashSet.add(Integer.valueOf(brb.Jb));
        hashSet.add(Integer.valueOf(brb.Ib));
        hashSet.add(Integer.valueOf(brb.jd));
        hashSet.add(Integer.valueOf(brb.Db));
        hashSet.add(Integer.valueOf(brb.Cb));
        hashSet.add(Integer.valueOf(brb.Bb));
        hashSet.add(Integer.valueOf(brb.Ab));
        hashSet.add(Integer.valueOf(brb.Yc));
        hashSet.add(Integer.valueOf(brb.Xc));
        hashSet.add(Integer.valueOf(brb.Wc));
        hashSet.add(Integer.valueOf(brb.Vc));
        hashSet.add(Integer.valueOf(brb.dd));
        hashSet.add(Integer.valueOf(brb.cd));
        hashSet.add(Integer.valueOf(brb.bd));
        hashSet.add(Integer.valueOf(brb.ad));
        hashSet.add(Integer.valueOf(brb.sb));
        hashSet.add(Integer.valueOf(brb.wb));
        hashSet.add(Integer.valueOf(brb.vb));
        hashSet.add(Integer.valueOf(brb.ub));
        hashSet.add(Integer.valueOf(brb.rb));
        hashSet.add(Integer.valueOf(brb.tb));
        hashSet.add(Integer.valueOf(brb.ta));
        hashSet.add(Integer.valueOf(brb.Uc));
        hashSet.add(Integer.valueOf(brb.ra));
        hashSet.add(Integer.valueOf(brb.o8));
        hashSet.add(Integer.valueOf(brb.n8));
        hashSet.add(Integer.valueOf(brb.m8));
        hashSet.add(Integer.valueOf(brb.l8));
        hashSet.add(Integer.valueOf(brb.k8));
        hashSet.add(Integer.valueOf(brb.j8));
        hashSet.add(Integer.valueOf(brb.i8));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.B8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final int b1(s67 s67Var) {
        bd2 bd2Var = this.K0;
        if (bd2Var != null) {
            bd2Var.ud = 0;
            bd2Var.vd = null;
        }
        return 0;
    }

    public final void c1(defpackage.s67 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wg1.c1(s67):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new bd2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        brb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!hm.O1());
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        i92 i92Var = new i92(context, null, false, null);
        this.J = i92Var;
        nt1 nt1Var = i92Var.h;
        if (nt1Var != null) {
            nt1Var.setTextSizePx(hm.L(17.5f));
        }
        nt1 nt1Var2 = i92Var.r;
        if (nt1Var2 != null) {
            nt1Var2.setTextSizePx(hm.L(13.5f));
        }
        i92Var.m0 = true;
        this.J.setOccupyStatusBar(!hm.O1());
        this.actionBar.addView(this.J, 0, dve.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.u().a(0, 2131232503);
        a.N();
        a.I = new q20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        i92 i92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        i92Var2.setTitle(chat.title);
        this.J.setSubtitle(nd6.M0(2131751007, null));
        this.J.setChatAvatar(chat);
        mg1 mg1Var = new mg1(this, context);
        this.fragmentView = mg1Var;
        this.Y = mg1Var;
        mg1Var.setOccupyStatusBar(!hm.O1());
        this.Y.U(brb.r0());
        a aVar = this.actionBar;
        qm0 o = swd.o(this.resourceProvider);
        lm0 lm0Var = this.c;
        aVar.Q(lm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, dve.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new qqb(this.M, this.Y, hm.L(12.0f), brb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231616);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, dve.t(54, 54, 17, 16, 20, 16, -4));
        xb xbVar = new xb(context, (byte) 14);
        this.M = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        xb xbVar2 = this.M;
        int i2 = brb.Zc;
        asb.X(xbVar2, i2, null);
        this.M.setPadding(hm.L(8.0f), hm.L(5.0f), hm.L(8.0f), hm.L(5.0f));
        this.K.addView(this.M, dve.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, dve.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        fv fvVar = new fv((byte) 5, context, this);
        this.w = fvVar;
        fvVar.setOnItemClickListener(new rk6(this, (byte) 14));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        fv fvVar2 = this.w;
        tg1 tg1Var = new tg1(this, context);
        this.F = tg1Var;
        fvVar2.setAdapter(tg1Var);
        this.w.setClipToPadding(false);
        fv fvVar3 = this.w;
        int i3 = hm.m;
        int i4 = this.e;
        fvVar3.setPadding(0, hm.L(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, hm.L(60.0f) + i4 + hm.n);
        fv fvVar4 = this.w;
        ng1 ng1Var = new ng1(this, this.w, this.resourceProvider);
        this.E0 = ng1Var;
        fvVar4.setItemAnimator(ng1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        zs zsVar = new zs(this);
        this.y = zsVar;
        zsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        ey6 ey6Var = new ey6(this.w, this.y);
        this.E = ey6Var;
        ey6Var.n = new bg1(this);
        ey6Var.r = this.M0;
        this.Y.addView(this.w, dve.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        i02 i02Var = new i02(context);
        this.X = i02Var;
        i02Var.setup(this.b);
        this.X.setFadeZoneTop(hm.L(2.0f) + a.getCurrentActionBarHeight() + hm.m);
        this.X.setFadeHeightTop(hm.L(60.0f));
        this.X.setFadeZoneBottom(hm.L(7.0f) + hm.L(44.0f) + hm.L(9.0f) + hm.n);
        this.X.setFadeHeightBottom(hm.L(60.0f));
        this.Y.addView(this.X, dve.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, dve.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new qqb(this.r, this.Y, hm.L(18.0f), brb.f2));
        this.n.addView(this.r, dve.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(hm.L(28.0f));
        this.s.setProgressColor(brb.w0(null, i2, false));
        this.n.addView(this.s, dve.e(32, 32, 17));
        dm1 dm1Var = new dm1(context);
        this.N = dm1Var;
        dm1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, dve.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        wqb wqbVar = this.resourceProvider;
        fw1 fw1Var = new fw1(context, wqbVar, swd.b(wqbVar), lm0Var);
        this.H = fw1Var;
        fw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-hm.n);
        this.H.c(4, true, false);
        fw1 fw1Var2 = this.H;
        jm0 c = fw1Var2.n.c(fw1Var2, null, false);
        c.q(fw1Var2.r);
        um8.r(c, hm.L(22.0f), 6.0f);
        fw1Var2.w = c;
        this.Y.addView(this.H, dve.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final wg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wg1 wg1Var = this.b;
                switch (b) {
                    case 0:
                        if (wg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(wg1Var, wg1Var.w0, wg1Var.y0, wg1Var.f.megagroup);
                            jbVar.a1(wg1Var.v0);
                            jbVar.b2 = new bg1(wg1Var);
                            wg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                        boolean z = wg1Var.f.megagroup;
                        ie ieVar = alertDialog$Builder.a;
                        if (z) {
                            ieVar.U = hm.S2(nd6.M0(2131750910, null));
                        } else {
                            ieVar.U = hm.S2(nd6.M0(2131750909, null));
                        }
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.S = nd6.M0(2131750908, null);
                        wg1Var.showDialog(ieVar);
                        return;
                    default:
                        if (wg1Var.getParentActivity() != null) {
                            hm.t1(wg1Var.O.getSearchField());
                            wg1Var.showDialog((my0) jk.o(wg1Var.getParentActivity(), new zf1(wg1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(hm.o());
        asb.X(this.G, brb.sf, null);
        this.G.setText(nd6.M0(2131745679, null));
        this.G.setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
        this.H.getContainer().addView(this.G, dve.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final wg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wg1 wg1Var = this.b;
                switch (b) {
                    case 0:
                        if (wg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(wg1Var, wg1Var.w0, wg1Var.y0, wg1Var.f.megagroup);
                            jbVar.a1(wg1Var.v0);
                            jbVar.b2 = new bg1(wg1Var);
                            wg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                        boolean z = wg1Var.f.megagroup;
                        ie ieVar = alertDialog$Builder.a;
                        if (z) {
                            ieVar.U = hm.S2(nd6.M0(2131750910, null));
                        } else {
                            ieVar.U = hm.S2(nd6.M0(2131750909, null));
                        }
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.S = nd6.M0(2131750908, null);
                        wg1Var.showDialog(ieVar);
                        return;
                    default:
                        if (wg1Var.getParentActivity() != null) {
                            hm.t1(wg1Var.O.getSearchField());
                            wg1Var.showDialog((my0) jk.o(wg1Var.getParentActivity(), new zf1(wg1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.b0.setVisibility(4);
        this.b0.setFocusable(true);
        this.b0.setFocusableInTouchMode(true);
        this.b0.setClickable(true);
        this.b0.setPadding(0, hm.L(3.0f), 0, 0);
        this.Y.addView(this.b0, dve.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232082);
        asb.s(this.c0, brb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, dve.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final wg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                wg1 wg1Var = this.b;
                switch (b) {
                    case 0:
                        if (wg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(wg1Var, wg1Var.w0, wg1Var.y0, wg1Var.f.megagroup);
                            jbVar.a1(wg1Var.v0);
                            jbVar.b2 = new bg1(wg1Var);
                            wg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg1Var.getParentActivity());
                        boolean z = wg1Var.f.megagroup;
                        ie ieVar = alertDialog$Builder.a;
                        if (z) {
                            ieVar.U = hm.S2(nd6.M0(2131750910, null));
                        } else {
                            ieVar.U = hm.S2(nd6.M0(2131750909, null));
                        }
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar.S = nd6.M0(2131750908, null);
                        wg1Var.showDialog(ieVar);
                        return;
                    default:
                        if (wg1Var.getParentActivity() != null) {
                            hm.t1(wg1Var.O.getSearchField());
                            wg1Var.showDialog((my0) jk.o(wg1Var.getParentActivity(), new zf1(wg1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        yoa yoaVar = new yoa(context);
        this.d0 = yoaVar;
        asb.W(yoaVar, brb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(hm.o());
        this.b0.addView(this.d0, dve.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            hm.T3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            hm.T3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        fv fvVar5 = this.w;
        fvVar5.X1 = true;
        fvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(hm.L(51.0f));
        this.Y.addView(this.x, dve.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bd2 bd2Var;
        s67 messageObject;
        bd2 bd2Var2;
        s67 messageObject2;
        bd2 bd2Var3;
        s67 messageObject3;
        boolean z;
        if (i == op7.l4) {
            fv fvVar = this.w;
            if (fvVar != null) {
                fvVar.j1();
                return;
            }
            return;
        }
        if (i == op7.h2) {
            if (((s67) objArr[0]).g4()) {
                MediaController.z().s0(N0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof bd2) {
                            bd2 bd2Var4 = (bd2) childAt;
                            s67 messageObject4 = bd2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = bd2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(bd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                                this.fragmentView.invalidate();
                                this.e0.invalidate();
                                z = true;
                                break;
                            }
                        }
                        i3++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (this.e0 != null) {
                    s67 s67Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-hm.u) - 100);
                        this.fragmentView.invalidate();
                        if (s67Var != null && s67Var.g4() && (this.W || MediaController.z().I0 != null)) {
                            MediaController.z().m0(false);
                        }
                    } else {
                        MediaController.z().m0(true);
                    }
                }
            }
            fv fvVar2 = this.w;
            if (fvVar2 != null) {
                int childCount2 = fvVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof bd2) && (messageObject3 = (bd2Var3 = (bd2) childAt2).getMessageObject()) != null) {
                        if (!s67.Q4(messageObject3.k) && !messageObject3.I3()) {
                            if (messageObject3.g4()) {
                                bd2Var3.p0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.F5();
                                    bd2Var3.invalidate();
                                }
                            }
                        } else {
                            bd2Var3.R3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != op7.f2 && i != op7.g2) {
            if (i == op7.e2) {
                Integer num = (Integer) objArr[0];
                fv fvVar3 = this.w;
                if (fvVar3 != null) {
                    int childCount3 = fvVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof bd2) && (messageObject2 = (bd2Var2 = (bd2) childAt3).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                            s67 s67Var2 = MediaController.z().v0;
                            if (s67Var2 != null) {
                                messageObject2.b0 = s67Var2.b0;
                                messageObject2.i0 = s67Var2.i0;
                                messageObject2.j0 = s67Var2.j0;
                                bd2Var2.W3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == op7.C4 && this.fragmentView != null) {
                this.Y.U(brb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.j1();
            }
        } else {
            fv fvVar4 = this.w;
            if (fvVar4 != null) {
                int childCount4 = fvVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof bd2) && (messageObject = (bd2Var = (bd2) childAt4).getMessageObject()) != null) {
                        if (!s67.Q4(messageObject.k) && !messageObject.I3()) {
                            if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                bd2Var.p0(null, true);
                            }
                        } else {
                            bd2Var.R3(false, true, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ye7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull O0 = messagesController.O0(chat.id);
        wu5 wu5Var = new wu5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, O0, hashMap, this, O0.id, false, de2.T(chat));
        wu5Var.d2 = new lg1(this);
        wu5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(hm.L(8.0f), hm.L(3.0f), hm.L(8.0f), hm.L(3.0f));
            this.M.setText(hm.S2(nd6.M0(2131747900, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
            boolean z = this.f.megagroup;
            xb xbVar = this.M;
            if (z) {
                SpannableStringBuilder S2 = hm.S2(nd6.M0(2131750945, null));
                f1(S2);
                xbVar.setText(S2);
                return;
            }
            SpannableStringBuilder S22 = hm.S2(nd6.M0(2131750944, null));
            f1(S22);
            xbVar.setText(S22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(hm.L(8.0f), hm.L(3.0f), hm.L(8.0f), hm.L(3.0f));
            this.M.setText(hm.S2(nd6.M0(2131747899, null)));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Ee));
        arrayList.add(new csb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G8));
        arrayList.add(new csb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.E8));
        arrayList.add(new csb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.F8));
        arrayList.add(new csb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.A8));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Sb));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Nd));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Tb));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Vd));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Zb));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Wd));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.ac));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.nc));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.pc));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.oc));
        arrayList.add(new csb(this.w, 0, new Class[]{bd2.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.gf));
        arrayList.add(new csb(this.w, 131072, new Class[]{hg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (bsb) null, brb.xf));
        View view = this.r;
        int i = brb.cd;
        arrayList.add(new csb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        return arrayList;
    }

    public final void h1() {
        dm1 dm1Var;
        s67 messageObject;
        int i;
        fv fvVar = this.w;
        if (fvVar == null) {
            return;
        }
        int childCount = fvVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        bd2 bd2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof jd2) {
                jd2 jd2Var = (jd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                jd2Var.f = y;
                jd2Var.h = backgroundSizeY;
            } else if (childAt instanceof bd2) {
                bd2 bd2Var2 = (bd2) childAt;
                int top = bd2Var2.getTop();
                bd2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = bd2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                bd2Var2.D3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - hm.L(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                s67 messageObject2 = bd2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.g4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = bd2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof dm1) {
                dm1 dm1Var2 = (dm1) childAt;
                dm1Var2.k0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (dm1Var2.S()) {
                    dm1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof bd2) || (childAt instanceof dm1)) {
                        bd2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                ng1 ng1Var = this.E0;
                if ((ng1Var == null || (!ng1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof dm1) && ((dm1) childAt).getMessageObject().l0) {
                    if (childAt.getAlpha() != 1.0f) {
                        childAt.setAlpha(1.0f);
                    }
                    if (bottom < i3) {
                        i3 = bottom;
                        view = childAt;
                    }
                }
            }
        }
        zd zdVar = this.e0;
        if (zdVar != null) {
            if (!z2) {
                zdVar.setTranslationY((-hm.u) - 100);
                this.fragmentView.invalidate();
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null && s67Var.g4() && this.W) {
                    MediaController.z().m0(false);
                }
            } else {
                MediaController.z().m0(true);
            }
        }
        if (bd2Var != null) {
            if (bd2Var instanceof bd2) {
                messageObject = bd2Var.getMessageObject();
            } else {
                messageObject = ((dm1) bd2Var).getMessageObject();
            }
            this.N.i0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof bd2) && !(view2 instanceof dm1)) {
            z = true;
        }
        this.R = z;
        if (view != null) {
            if (view.getTop() <= this.w.getPaddingTop() && !this.R) {
                if (view.getAlpha() != 0.0f) {
                    view.setAlpha(0.0f);
                }
                AnimatorSet animatorSet = this.S;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.S = null;
                }
                if (this.N.getTag() == null) {
                    this.N.setTag(1);
                }
                if (this.N.getAlpha() != 1.0f) {
                    this.N.setAlpha(1.0f);
                }
                this.Q = true;
            } else {
                if (view.getAlpha() != 1.0f) {
                    view.setAlpha(1.0f);
                }
                Q0(!this.R);
            }
            int bottom2 = view.getBottom() - this.w.getPaddingTop();
            if (bottom2 > this.N.getMeasuredHeight() && bottom2 < (this.N.getMeasuredHeight() << 1)) {
                this.N.setTranslationY(((-dm1Var.getMeasuredHeight()) << 1) + bottom2);
                return;
            }
            this.N.setTranslationY(0.0f);
            return;
        }
        Q0(true);
        this.N.setTranslationY(0.0f);
    }

    public final void i1() {
        boolean z;
        fv fvVar = this.w;
        if (fvVar != null) {
            int childCount = fvVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    s67 messageObject = bd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.z()) {
                            bd2Var.setDrawSelectionBackground(false);
                            bd2Var.m3(false, true);
                            bd2Var.o3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        bd2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            eg1 eg1Var = this.J0;
                            if (eg1Var != null) {
                                hm.r(eg1Var);
                            }
                            eg1 eg1Var2 = new eg1(this, (byte) 0);
                            this.J0 = eg1Var2;
                            hm.d3(eg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            bd2Var.v3(this.x0);
                        } else {
                            bd2Var.v3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        bd2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof dm1) {
                    dm1 dm1Var = (dm1) childAt;
                    dm1Var.setMessageObject(dm1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    dm1Var.setSpoilersSuppressed(z2);
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        op7.e().b(this, op7.l4);
        op7.f(this.currentAccount).b(this, op7.h2);
        op7.f(this.currentAccount).b(this, op7.g2);
        op7.f(this.currentAccount).b(this, op7.f2);
        op7.f(this.currentAccount).b(this, op7.e2);
        op7.e().b(this, op7.C4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ye7.j1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new ag1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new oz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.e().n(this, op7.l4);
        op7.f(this.currentAccount).n(this, op7.h2);
        op7.f(this.currentAccount).n(this, op7.g2);
        op7.f(this.currentAccount).n(this, op7.f2);
        op7.f(this.currentAccount).n(this, op7.e2);
        op7.e().n(this, op7.C4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ug1 ug1Var = this.Y;
        if (ug1Var != null) {
            uyc uycVar = ug1Var.w;
            if (uycVar != null) {
                uycVar.b(false);
            }
            ug1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        bj4 bj4Var = bj4.f;
        if (bj4Var != null && bj4Var.a) {
            bj4 t = bj4.t();
            if (t.a) {
                int i = dd0.G;
                ((tc0) t.d).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.z().s0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        ug1 ug1Var = this.Y;
        if (ug1Var != null) {
            uyc uycVar = ug1Var.w;
            if (uycVar != null) {
                uycVar.b(true);
            }
            ug1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            tg1 tg1Var = this.F;
            if (tg1Var != null) {
                tg1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(brb.w0(null, brb.Zc, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.z0.e();
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.z0.d();
        }
    }
}

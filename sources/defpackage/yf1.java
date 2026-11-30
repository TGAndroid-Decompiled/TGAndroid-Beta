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
public final class yf1 extends e implements hq7 {
    public static int R0 = 10;
    public static final int[] S0 = {lq7.T, lq7.r, lq7.s, lq7.C, lq7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final mf1 D0;
    public my6 E;
    public pf1 E0;
    public vf1 F;
    public final ArrayList F0;
    public TextView G;
    public final ik6 G0;
    public iv1 H;
    public kf1 H0;
    public FrameLayout I;
    public int I0;
    public m82 J;
    public gf1 J0;
    public LinearLayout K;
    public fc2 K0;
    public ImageView L;
    public int L0;
    public xb M;
    public final xf1 M0;
    public fl1 N;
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
    public mz1 X;
    public wf1 Y;
    public a77 Z;
    public final k15 a;
    public TLRPC.ChannelParticipant a0;
    public final ll0 b;
    public FrameLayout b0;
    public final ll0 c;
    public ImageView c0;
    public final gr3 d;
    public xpa d0;
    public final int e;
    public zc e0;
    public final TLRPC.Chat f;
    public ix f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final ik6 m0;
    public FrameLayout n;
    public final ik6 n0;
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
    public fu w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public zr y;
    public ik6 y0;
    public final pn z0;

    public yf1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new ik6();
        this.n0 = new ik6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new pn(S0);
        this.A0 = new HashMap();
        this.D0 = new mf1(this);
        this.F0 = new ArrayList();
        this.G0 = new ik6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new xf1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        n05 n05Var = this.glassEngine;
        n05Var.a = new df1(this);
        n05Var.d = new y05(hl.M(48.0f));
        ?? obj = new Object();
        this.a = obj;
        ll0 ll0Var = new ll0(obj, obj, obj);
        this.b = ll0Var;
        ll0Var.j = this.glassEngine;
        if (Build.VERSION.SDK_INT >= 31 && qia.f()) {
            gr3 gr3Var = new gr3(false);
            this.d = gr3Var;
            this.glassEngine.a(gr3Var);
            j15 j15Var = new j15(obj);
            j15Var.d = gr3Var;
            j15Var.e = -3;
            j15Var.f = obj;
            if (oa6.e(262144)) {
                j15 j15Var2 = new j15(obj);
                j15Var2.d = gr3Var;
                j15Var2.e = -2;
                j15Var2.f = obj;
                ll0 ll0Var2 = new ll0(j15Var2, j15Var2, j15Var2);
                this.c = ll0Var2;
                ll0Var2.j = this.glassEngine;
                if (oa6.e(262144)) {
                    M2 = hl.M(8.0f);
                } else {
                    M2 = hl.M(48.0f);
                }
                ll0Var2.d = M2;
                ll0Var2.e = M2;
                ll0Var2.k = true;
                this.e = 0;
            } else {
                ll0 ll0Var3 = new ll0(j15Var, j15Var, j15Var);
                this.c = ll0Var3;
                ll0Var3.j = this.glassEngine;
                if (oa6.e(262144)) {
                    M = hl.M(8.0f);
                } else {
                    M = hl.M(48.0f);
                }
                ll0Var3.d = M;
                ll0Var3.e = M;
                this.e = hl.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            ll0 ll0Var4 = new ll0(obj, obj, obj);
            this.c = ll0Var4;
            ll0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static vv8 O0(CharSequence charSequence) {
        gn2[] gn2VarArr;
        if (charSequence instanceof Spannable) {
            for (gn2 gn2Var : (gn2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), gn2.class)) {
                if (gn2Var != null) {
                    Drawable drawable = gn2Var.c;
                    if (drawable instanceof vv8) {
                        return (vv8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int b0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int c0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static void c1(int i, a77 a77Var) {
        if (a77Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = a77Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = a77Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            a77Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = xd6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        a77Var.h5();
    }

    public static int d0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int e0(yf1 yf1Var) {
        return yf1Var.classGuid;
    }

    public static CharSequence e1(SpannableStringBuilder spannableStringBuilder) {
        int t = hl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            xk1.j();
            spannableStringBuilder.setSpan(xk1.g(hl.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int f0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int g0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int h0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int i0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int k0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int l0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int m0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int n0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int o0(yf1 yf1Var) {
        return yf1Var.classGuid;
    }

    public static a v0(yf1 yf1Var) {
        return yf1Var.actionBar;
    }

    public static a w0(yf1 yf1Var) {
        return yf1Var.actionBar;
    }

    public static a x0(yf1 yf1Var) {
        return yf1Var.actionBar;
    }

    public final a77 H0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        a77 a77Var;
        a77 a77Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            a77Var = null;
            if (i < arrayList2.size()) {
                a77Var2 = (a77) arrayList2.get(i);
                if (a77Var2 != null && a77Var2.U == 1 && a77Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                a77Var2 = null;
                break;
            }
        }
        if (a77Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((a77) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ed4.g(e, true);
            }
            a77Var2 = new a77(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        a77Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            a77Var2.J0 = j;
        } else {
            a77Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new xz((byte) 2)).distinct().map(new ef1(this, (byte) 0)).filter(new eh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a77.D5(xd6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            vv8 O0 = O0(a77Var2.v);
            int i2 = 2131750992;
            if (O0 == null) {
                if (z) {
                    i2 = 2131750993;
                }
                O0 = new vv8(xd6.M0(i2, null));
                Typeface o = hl.o();
                hn hnVar = O0.a;
                hnVar.x(o);
                hnVar.w(hl.M(10.0f));
                if (O0.c != -1) {
                    O0.c = -1;
                    O0.invalidateSelf();
                }
                O0.a(503316480);
            } else {
                hn hnVar2 = O0.a;
                if (z) {
                    i2 = 2131750993;
                }
                hnVar2.t(xd6.M0(i2, null), false, true);
            }
            O0.setBounds(0, 0, O0.getIntrinsicWidth(), hl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new gn2(0, O0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        a77Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            a77Var = (a77) b00.g(1, arrayList);
        }
        if (a77Var != null) {
            long j3 = a77Var.T;
            ik6 ik6Var = this.G0;
            if (!ik6Var.d(j3)) {
                long j4 = a77Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                ik6Var.k(j4, Integer.valueOf(i3));
            }
            a77Var2.m1 = ((Integer) ik6Var.f(a77Var.T)).intValue();
        }
        return a77Var2;
    }

    public final void I0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.I0(android.os.Bundle, long):void");
    }

    public final void J0(a77 a77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(2131689472, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        if (a77Var.D == 3) {
            idVar.U = xd6.M0(2131747901, null);
        } else {
            idVar.U = xd6.a0(null, null, 2131747928, a77Var.F0().mime_type);
        }
        showDialog(idVar);
    }

    public final void K0(boolean z) {
        int abs;
        zr zrVar = this.y;
        if (zrVar != null && !this.k0) {
            int K0 = zrVar.K0();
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
                    W0(false);
                }
            }
        }
    }

    public final boolean L0(android.view.View r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.L0(android.view.View, float, float):boolean");
    }

    public final TextureView M0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            zc zcVar = new zc((byte) 7, getParentActivity(), this);
            this.e0 = zcVar;
            zcVar.setOutlineProvider(new yi((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ix ixVar = new ix(getParentActivity());
            this.f0 = ixVar;
            ixVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, rwe.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, rwe.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            wf1 wf1Var = this.Y;
            zc zcVar2 = this.e0;
            int i = hl.u;
            wf1Var.addView(zcVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void N0() {
        long j;
        a77 a77Var;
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
                a77 a77Var2 = (a77) arrayList4.get(i3);
                if (a77Var2 != null && (tL_channelAdminLogEvent2 = a77Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (a77Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    a77Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    a77Var = (a77) arrayList4.get(i5);
                } else {
                    a77Var = null;
                }
                if (a77Var != null && (tL_channelAdminLogEvent = a77Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(a77Var2);
                } else {
                    arrayList2.add(a77Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = a77Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((a77) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((a77) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        a77 a77Var3 = (a77) b00.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(a77Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            c1(arrayList3.size() - 1, a77Var3);
                            arrayList2.add(a77Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                c1(0, (a77) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = a77Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            a77Var3.M1 = true;
                            vf1 vf1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            vf1Var.g(i + size);
                            vf1 vf1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            vf1Var2.g(size + i2 + 1);
                        }
                        long j3 = a77Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(H0(j3, a77Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        a77 a77Var4 = (a77) b00.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(H0(a77Var4.T, a77Var4.L1.user_id, arrayList5, true, false));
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

    public final void P0(boolean z) {
        if (this.N.getTag() != null && !this.Q) {
            if (!this.T || this.R) {
                this.N.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.S = animatorSet;
                    animatorSet.setDuration(150L);
                    this.S.playTogether(ObjectAnimator.ofFloat(this.N, "alpha", 0.0f));
                    this.S.addListener(new lb1(this, (byte) 2));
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

    public final void Q0(int i) {
        gr3 gr3Var;
        if (Build.VERSION.SDK_INT >= 31 && (gr3Var = this.d) != null) {
            if (uxd.a(i, 4)) {
                x05 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                gr3Var.h(e);
            }
            wf1 wf1Var = this.Y;
            Objects.requireNonNull(wf1Var);
            gr3Var.e(new mr0(wf1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void R0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.R0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void S0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232583, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(hl.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232583).mutate().getPadding(rect);
            vsb.h(xrb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), rwe.o(-1, 8));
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
                    a8Var.setMinimumWidth(hl.M(200.0f));
                    a8Var.j((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        a8Var.d(getThemedColor(xrb.q7), getThemedColor(xrb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new jf(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            jf1 jf1Var = new jf1(this, this.Y.getContext(), (byte) 0);
            jf1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rwe.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            jf1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            kf1 kf1Var = new kf1(this, jf1Var);
            this.H0 = kf1Var;
            kf1Var.e = true;
            kf1Var.c = (short) 220;
            kf1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            jf1Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - jf1Var.getMeasuredWidth()) + rect.left) - hl.M(28.0f);
            if (left < hl.M(6.0f)) {
                left = hl.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - hl.M(6.0f)) - jf1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - hl.M(6.0f)) - jf1Var.getMeasuredWidth();
            }
            if (hl.P1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = hl.M(48.0f) + jf1Var.getMeasuredHeight();
            int Q = this.Y.Q();
            if (Q > hl.M(20.0f)) {
                height += Q;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > hl.M(240.0f)) {
                    i += hl.M(240.0f) - M;
                }
                if (i < this.w.getY() + hl.M(24.0f)) {
                    i = (int) (this.w.getY() + hl.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - hl.M(8.0f)) {
                        i = i4 - hl.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = hl.m;
                }
                i = i2;
            }
            jf1Var.setMaxHeight(height - i);
            this.H0.showAtLocation(this.w, 51, left, i);
            this.H0.b();
        }
    }

    public final void T0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().j4(tL_channels_channelParticipants.users, false);
            getMessagesController().c4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().M3;
                channelParticipant.peer = getMessagesController().y1(channelParticipant.user_id);
                long j = getMessagesController().M3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new cf1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof jb) {
                ((jb) dialog).a1(this.v0);
            }
        }
    }

    public final void U0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        a77 a77Var;
        int i = 0;
        this.E0.N = false;
        Z0(false);
        ef7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ef7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            ik6 ik6Var = this.m0;
            if (ik6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                a77 a77Var2 = new a77(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (a77Var2.U >= 0) {
                    ik6Var.k(tL_channelAdminLogEvent.id, a77Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            a77 a77Var3 = (a77) arrayList.get(size);
            if (a77Var3 != null && a77Var3.U != 0 && a77Var3.L1() >= 0) {
                this.n0.k(a77Var3.L1(), a77Var3);
            }
            if (a77Var3 != null && (message = a77Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                a77Var = (a77) arrayList.get(i3);
                                if (a77Var.U != 1 && a77Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            a77Var = null;
                            break;
                        }
                    }
                    if (a77Var != null) {
                        a77Var3.C = a77Var;
                    }
                }
                arrayList2.add(a77Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            qu6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new gf1(this, (byte) 1), getClassGuid(), null);
        }
        N0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        hl.U3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        vf1 vf1Var = this.F;
        if (vf1Var != null) {
            vf1Var.f();
        }
        r7 r7Var = this.O;
        if (r7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            r7Var.setVisibility(i);
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        Z0(false);
        ef7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ef7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            ik6 ik6Var = this.m0;
            if (ik6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                a77 a77Var = new a77(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (a77Var.U >= 0 && (((tL_channelAdminLogEvent = a77Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !ik6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, a77Var);
                    ik6Var.k(tL_channelAdminLogEvent2.id, a77Var);
                    z = true;
                }
            }
        }
        if (this.F != null && z) {
            N0();
            this.F.f();
        }
    }

    public final void W0(boolean z) {
        vf1 vf1Var;
        if (!this.t0) {
            ArrayList arrayList = this.p0;
            if (z) {
                this.P = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    hl.U3(frameLayout, true, 0.3f, true, true);
                    this.I.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.m0.b();
                arrayList.clear();
                this.o0.clear();
                N0();
            }
            this.t0 = true;
            TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
            tL_channels_getAdminLog.channel = ef7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(ef7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            f1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new cf1(this, (byte) 3));
            if (z && (vf1Var = this.F) != null) {
                vf1Var.f();
            }
        }
    }

    public final void X0() {
        if (this.w != null && !this.p0.isEmpty()) {
            this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
        }
    }

    public final void Y0() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ef7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(ef7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new cf1(this, (byte) 0));
    }

    public final void Z0(boolean z) {
        int i;
        long j;
        fu fuVar = this.w;
        if (fuVar != null && this.y != null && fuVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            fc2 fc2Var = null;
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
                        fc2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        fc2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (fc2Var != null) {
                if (fc2Var instanceof fc2) {
                    j = fc2Var.getMessageObject().T;
                } else if (fc2Var instanceof fl1) {
                    j = fc2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - fc2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    public final int a1(a77 a77Var) {
        fc2 fc2Var = this.K0;
        if (fc2Var != null) {
            fc2Var.ud = 0;
            fc2Var.vd = null;
        }
        return 0;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.wf));
        hashSet.add(Integer.valueOf(xrb.vf));
        hashSet.add(Integer.valueOf(xrb.Gc));
        hashSet.add(Integer.valueOf(xrb.hf));
        hashSet.add(Integer.valueOf(xrb.Ic));
        hashSet.add(Integer.valueOf(xrb.Hc));
        hashSet.add(Integer.valueOf(xrb.kf));
        hashSet.add(Integer.valueOf(xrb.jf));
        hashSet.add(Integer.valueOf(xrb.md));
        hashSet.add(Integer.valueOf(xrb.af));
        hashSet.add(Integer.valueOf(xrb.ld));
        hashSet.add(Integer.valueOf(xrb.Ze));
        hashSet.add(Integer.valueOf(xrb.Hb));
        hashSet.add(Integer.valueOf(xrb.Fc));
        hashSet.add(Integer.valueOf(xrb.Gb));
        hashSet.add(Integer.valueOf(xrb.Ec));
        hashSet.add(Integer.valueOf(xrb.Rb));
        hashSet.add(Integer.valueOf(xrb.Ld));
        hashSet.add(Integer.valueOf(xrb.Be));
        hashSet.add(Integer.valueOf(xrb.Cc));
        hashSet.add(Integer.valueOf(xrb.Ae));
        hashSet.add(Integer.valueOf(xrb.Bc));
        hashSet.add(Integer.valueOf(xrb.ze));
        hashSet.add(Integer.valueOf(xrb.Ac));
        hashSet.add(Integer.valueOf(xrb.ye));
        hashSet.add(Integer.valueOf(xrb.zc));
        hashSet.add(Integer.valueOf(xrb.xe));
        hashSet.add(Integer.valueOf(xrb.yc));
        hashSet.add(Integer.valueOf(xrb.we));
        hashSet.add(Integer.valueOf(xrb.xc));
        hashSet.add(Integer.valueOf(xrb.ve));
        hashSet.add(Integer.valueOf(xrb.wc));
        hashSet.add(Integer.valueOf(xrb.ue));
        hashSet.add(Integer.valueOf(xrb.vc));
        hashSet.add(Integer.valueOf(xrb.te));
        hashSet.add(Integer.valueOf(xrb.uc));
        hashSet.add(Integer.valueOf(xrb.se));
        hashSet.add(Integer.valueOf(xrb.tc));
        hashSet.add(Integer.valueOf(xrb.re));
        hashSet.add(Integer.valueOf(xrb.sc));
        hashSet.add(Integer.valueOf(xrb.qe));
        hashSet.add(Integer.valueOf(xrb.rc));
        hashSet.add(Integer.valueOf(xrb.pe));
        hashSet.add(Integer.valueOf(xrb.qc));
        hashSet.add(Integer.valueOf(xrb.me));
        hashSet.add(Integer.valueOf(xrb.oe));
        hashSet.add(Integer.valueOf(xrb.ne));
        hashSet.add(Integer.valueOf(xrb.le));
        hashSet.add(Integer.valueOf(xrb.mc));
        hashSet.add(Integer.valueOf(xrb.ke));
        hashSet.add(Integer.valueOf(xrb.lc));
        hashSet.add(Integer.valueOf(xrb.je));
        hashSet.add(Integer.valueOf(xrb.kc));
        hashSet.add(Integer.valueOf(xrb.ie));
        hashSet.add(Integer.valueOf(xrb.cc));
        hashSet.add(Integer.valueOf(xrb.ge));
        hashSet.add(Integer.valueOf(xrb.ec));
        hashSet.add(Integer.valueOf(xrb.fe));
        hashSet.add(Integer.valueOf(xrb.jc));
        hashSet.add(Integer.valueOf(xrb.ee));
        hashSet.add(Integer.valueOf(xrb.be));
        hashSet.add(Integer.valueOf(xrb.ic));
        hashSet.add(Integer.valueOf(xrb.ae));
        hashSet.add(Integer.valueOf(xrb.hc));
        hashSet.add(Integer.valueOf(xrb.Zd));
        hashSet.add(Integer.valueOf(xrb.Yd));
        hashSet.add(Integer.valueOf(xrb.Yb));
        hashSet.add(Integer.valueOf(xrb.Ud));
        hashSet.add(Integer.valueOf(xrb.Xb));
        hashSet.add(Integer.valueOf(xrb.Td));
        hashSet.add(Integer.valueOf(xrb.Sd));
        hashSet.add(Integer.valueOf(xrb.Wb));
        hashSet.add(Integer.valueOf(xrb.Rd));
        hashSet.add(Integer.valueOf(xrb.Vb));
        hashSet.add(Integer.valueOf(xrb.Qd));
        hashSet.add(Integer.valueOf(xrb.Ub));
        hashSet.add(Integer.valueOf(xrb.Pd));
        hashSet.add(Integer.valueOf(xrb.Od));
        hashSet.add(Integer.valueOf(xrb.Md));
        hashSet.add(Integer.valueOf(xrb.Id));
        hashSet.add(Integer.valueOf(xrb.Qb));
        hashSet.add(Integer.valueOf(xrb.Hd));
        hashSet.add(Integer.valueOf(xrb.Pb));
        hashSet.add(Integer.valueOf(xrb.Fd));
        hashSet.add(Integer.valueOf(xrb.Ed));
        hashSet.add(Integer.valueOf(xrb.Dd));
        hashSet.add(Integer.valueOf(xrb.Cd));
        hashSet.add(Integer.valueOf(xrb.Ob));
        hashSet.add(Integer.valueOf(xrb.Bd));
        hashSet.add(Integer.valueOf(xrb.Ad));
        hashSet.add(Integer.valueOf(xrb.zd));
        hashSet.add(Integer.valueOf(xrb.xd));
        hashSet.add(Integer.valueOf(xrb.wd));
        hashSet.add(Integer.valueOf(xrb.qa));
        hashSet.add(Integer.valueOf(xrb.r7));
        hashSet.add(Integer.valueOf(xrb.zb));
        hashSet.add(Integer.valueOf(xrb.vd));
        hashSet.add(Integer.valueOf(xrb.ud));
        hashSet.add(Integer.valueOf(xrb.Nb));
        hashSet.add(Integer.valueOf(xrb.Mb));
        hashSet.add(Integer.valueOf(xrb.td));
        hashSet.add(Integer.valueOf(xrb.sd));
        hashSet.add(Integer.valueOf(xrb.rd));
        hashSet.add(Integer.valueOf(xrb.Lb));
        hashSet.add(Integer.valueOf(xrb.Kb));
        hashSet.add(Integer.valueOf(xrb.qd));
        hashSet.add(Integer.valueOf(xrb.pd));
        hashSet.add(Integer.valueOf(xrb.od));
        hashSet.add(Integer.valueOf(xrb.Jb));
        hashSet.add(Integer.valueOf(xrb.Ib));
        hashSet.add(Integer.valueOf(xrb.jd));
        hashSet.add(Integer.valueOf(xrb.Db));
        hashSet.add(Integer.valueOf(xrb.Cb));
        hashSet.add(Integer.valueOf(xrb.Bb));
        hashSet.add(Integer.valueOf(xrb.Ab));
        hashSet.add(Integer.valueOf(xrb.Yc));
        hashSet.add(Integer.valueOf(xrb.Xc));
        hashSet.add(Integer.valueOf(xrb.Wc));
        hashSet.add(Integer.valueOf(xrb.Vc));
        hashSet.add(Integer.valueOf(xrb.dd));
        hashSet.add(Integer.valueOf(xrb.cd));
        hashSet.add(Integer.valueOf(xrb.bd));
        hashSet.add(Integer.valueOf(xrb.ad));
        hashSet.add(Integer.valueOf(xrb.sb));
        hashSet.add(Integer.valueOf(xrb.wb));
        hashSet.add(Integer.valueOf(xrb.vb));
        hashSet.add(Integer.valueOf(xrb.ub));
        hashSet.add(Integer.valueOf(xrb.rb));
        hashSet.add(Integer.valueOf(xrb.tb));
        hashSet.add(Integer.valueOf(xrb.ta));
        hashSet.add(Integer.valueOf(xrb.Uc));
        hashSet.add(Integer.valueOf(xrb.ra));
        hashSet.add(Integer.valueOf(xrb.o8));
        hashSet.add(Integer.valueOf(xrb.n8));
        hashSet.add(Integer.valueOf(xrb.m8));
        hashSet.add(Integer.valueOf(xrb.l8));
        hashSet.add(Integer.valueOf(xrb.k8));
        hashSet.add(Integer.valueOf(xrb.j8));
        hashSet.add(Integer.valueOf(xrb.i8));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.B8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void b1(defpackage.a77 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.b1(a77):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new fc2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        xrb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!hl.P1());
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        m82 m82Var = new m82(context, null, false, null);
        this.J = m82Var;
        ps1 ps1Var = m82Var.h;
        if (ps1Var != null) {
            ps1Var.setTextSizePx(hl.M(17.5f));
        }
        ps1 ps1Var2 = m82Var.r;
        if (ps1Var2 != null) {
            ps1Var2.setTextSizePx(hl.M(13.5f));
        }
        m82Var.m0 = true;
        this.J.setOccupyStatusBar(!hl.P1());
        this.actionBar.addView(this.J, 0, rwe.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.t().a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        m82 m82Var2 = this.J;
        TLRPC.Chat chat = this.f;
        m82Var2.setTitle(chat.title);
        this.J.setSubtitle(xd6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        of1 of1Var = new of1(this, context);
        this.fragmentView = of1Var;
        this.Y = of1Var;
        of1Var.setOccupyStatusBar(!hl.P1());
        this.Y.U(xrb.r0());
        a aVar = this.actionBar;
        ql0 o = cyd.o(this.resourceProvider);
        ll0 ll0Var = this.c;
        aVar.P(ll0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, rwe.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new by9(this.M, this.Y, hl.M(12.0f), xrb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, rwe.t(54, 54, 17, 16, 20, 16, -4));
        xb xbVar = new xb(context, (byte) 14);
        this.M = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        xb xbVar2 = this.M;
        int i2 = xrb.Zc;
        vsb.X(xbVar2, i2, null);
        this.M.setPadding(hl.M(8.0f), hl.M(5.0f), hl.M(8.0f), hl.M(5.0f));
        this.K.addView(this.M, rwe.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, rwe.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        fu fuVar = new fu((byte) 5, context, this);
        this.w = fuVar;
        fuVar.setOnItemClickListener(new al6(this, (byte) 14));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        fu fuVar2 = this.w;
        vf1 vf1Var = new vf1(this, context);
        this.F = vf1Var;
        fuVar2.setAdapter(vf1Var);
        this.w.setClipToPadding(false);
        fu fuVar3 = this.w;
        int i3 = hl.m;
        int i4 = this.e;
        fuVar3.setPadding(0, hl.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, hl.M(60.0f) + i4 + hl.n);
        fu fuVar4 = this.w;
        pf1 pf1Var = new pf1(this, this.w, this.resourceProvider);
        this.E0 = pf1Var;
        fuVar4.setItemAnimator(pf1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        zr zrVar = new zr(this);
        this.y = zrVar;
        zrVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        my6 my6Var = new my6(this.w, this.y);
        this.E = my6Var;
        my6Var.n = new df1(this);
        my6Var.r = this.M0;
        this.Y.addView(this.w, rwe.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        mz1 mz1Var = new mz1(context);
        this.X = mz1Var;
        mz1Var.setup(this.b);
        this.X.setFadeZoneTop(hl.M(2.0f) + a.getCurrentActionBarHeight() + hl.m);
        this.X.setFadeHeightTop(hl.M(60.0f));
        this.X.setFadeZoneBottom(hl.M(7.0f) + hl.M(44.0f) + hl.M(9.0f) + hl.n);
        this.X.setFadeHeightBottom(hl.M(60.0f));
        this.Y.addView(this.X, rwe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, rwe.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new by9(this.r, this.Y, hl.M(18.0f), xrb.f2));
        this.n.addView(this.r, rwe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(hl.M(28.0f));
        this.s.setProgressColor(xrb.w0(null, i2, false));
        this.n.addView(this.s, rwe.e(32, 32, 17));
        fl1 fl1Var = new fl1(context);
        this.N = fl1Var;
        fl1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, rwe.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        trb trbVar = this.resourceProvider;
        iv1 iv1Var = new iv1(context, trbVar, cyd.b(trbVar), ll0Var);
        this.H = iv1Var;
        iv1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-hl.n);
        this.H.c(4, true, false);
        iv1 iv1Var2 = this.H;
        jl0 c = iv1Var2.n.c(iv1Var2, null, false);
        c.q(iv1Var2.r);
        tn8.r(c, hl.M(22.0f), 6.0f);
        iv1Var2.w = c;
        this.Y.addView(this.H, rwe.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final yf1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yf1 yf1Var = this.b;
                switch (b) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            jbVar.a1(yf1Var.v0);
                            jbVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        id idVar = alertDialog$Builder.a;
                        if (z) {
                            idVar.U = hl.T2(xd6.M0(2131750934, null));
                        } else {
                            idVar.U = hl.T2(xd6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar.S = xd6.M0(2131750932, null);
                        yf1Var.showDialog(idVar);
                        return;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            hl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) jj.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(hl.o());
        vsb.X(this.G, xrb.sf, null);
        this.G.setText(xd6.M0(2131745703, null));
        this.G.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, rwe.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final yf1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yf1 yf1Var = this.b;
                switch (b) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            jbVar.a1(yf1Var.v0);
                            jbVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        id idVar = alertDialog$Builder.a;
                        if (z) {
                            idVar.U = hl.T2(xd6.M0(2131750934, null));
                        } else {
                            idVar.U = hl.T2(xd6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar.S = xd6.M0(2131750932, null);
                        yf1Var.showDialog(idVar);
                        return;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            hl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) jj.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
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
        this.b0.setPadding(0, hl.M(3.0f), 0, 0);
        this.Y.addView(this.b0, rwe.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232084);
        vsb.s(this.c0, xrb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, rwe.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final yf1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yf1 yf1Var = this.b;
                switch (b) {
                    case 0:
                        if (yf1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            jbVar.a1(yf1Var.v0);
                            jbVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        id idVar = alertDialog$Builder.a;
                        if (z) {
                            idVar.U = hl.T2(xd6.M0(2131750934, null));
                        } else {
                            idVar.U = hl.T2(xd6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                        idVar.S = xd6.M0(2131750932, null);
                        yf1Var.showDialog(idVar);
                        return;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            hl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) jj.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        xpa xpaVar = new xpa(context);
        this.d0 = xpaVar;
        vsb.W(xpaVar, xrb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(hl.o());
        this.b0.addView(this.d0, rwe.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            hl.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            hl.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        fu fuVar5 = this.w;
        fuVar5.X1 = true;
        fuVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(hl.M(51.0f));
        this.Y.addView(this.x, rwe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        f1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ef7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        ev5 ev5Var = new ev5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, gd2.T(chat));
        ev5Var.d2 = new nf1(this);
        ev5Var.show();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fc2 fc2Var;
        a77 messageObject;
        fc2 fc2Var2;
        a77 messageObject2;
        fc2 fc2Var3;
        a77 messageObject3;
        boolean z;
        if (i == lq7.l4) {
            fu fuVar = this.w;
            if (fuVar != null) {
                fuVar.k1();
                return;
            }
            return;
        }
        if (i == lq7.h2) {
            if (((a77) objArr[0]).g4()) {
                MediaController.z().s0(M0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof fc2) {
                            fc2 fc2Var4 = (fc2) childAt;
                            a77 messageObject4 = fc2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = fc2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(fc2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    a77 a77Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-hl.u) - 100);
                        this.fragmentView.invalidate();
                        if (a77Var != null && a77Var.g4() && (this.W || MediaController.z().I0 != null)) {
                            MediaController.z().m0(false);
                        }
                    } else {
                        MediaController.z().m0(true);
                    }
                }
            }
            fu fuVar2 = this.w;
            if (fuVar2 != null) {
                int childCount2 = fuVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof fc2) && (messageObject3 = (fc2Var3 = (fc2) childAt2).getMessageObject()) != null) {
                        if (!a77.Q4(messageObject3.k) && !messageObject3.I3()) {
                            if (messageObject3.g4()) {
                                fc2Var3.p0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.F5();
                                    fc2Var3.invalidate();
                                }
                            }
                        } else {
                            fc2Var3.R3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != lq7.f2 && i != lq7.g2) {
            if (i == lq7.e2) {
                Integer num = (Integer) objArr[0];
                fu fuVar3 = this.w;
                if (fuVar3 != null) {
                    int childCount3 = fuVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof fc2) && (messageObject2 = (fc2Var2 = (fc2) childAt3).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                            a77 a77Var2 = MediaController.z().v0;
                            if (a77Var2 != null) {
                                messageObject2.b0 = a77Var2.b0;
                                messageObject2.i0 = a77Var2.i0;
                                messageObject2.j0 = a77Var2.j0;
                                fc2Var2.W3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == lq7.C4 && this.fragmentView != null) {
                this.Y.U(xrb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.k1();
            }
        } else {
            fu fuVar4 = this.w;
            if (fuVar4 != null) {
                int childCount4 = fuVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof fc2) && (messageObject = (fc2Var = (fc2) childAt4).getMessageObject()) != null) {
                        if (!a77.Q4(messageObject.k) && !messageObject.I3()) {
                            if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                fc2Var.p0(null, true);
                            }
                        } else {
                            fc2Var.R3(false, true, false);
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

    public final void f1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(hl.M(8.0f), hl.M(3.0f), hl.M(8.0f), hl.M(3.0f));
            this.M.setText(hl.T2(xd6.M0(2131747924, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
            boolean z = this.f.megagroup;
            xb xbVar = this.M;
            if (z) {
                SpannableStringBuilder T2 = hl.T2(xd6.M0(2131750969, null));
                e1(T2);
                xbVar.setText(T2);
                return;
            }
            SpannableStringBuilder T22 = hl.T2(xd6.M0(2131750968, null));
            e1(T22);
            xbVar.setText(T22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(hl.M(8.0f), hl.M(3.0f), hl.M(8.0f), hl.M(3.0f));
            this.M.setText(hl.T2(xd6.M0(2131747923, null)));
        }
    }

    public final void g1() {
        fl1 fl1Var;
        a77 messageObject;
        int i;
        fu fuVar = this.w;
        if (fuVar == null) {
            return;
        }
        int childCount = fuVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        fc2 fc2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof nc2) {
                nc2 nc2Var = (nc2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                nc2Var.f = y;
                nc2Var.h = backgroundSizeY;
            } else if (childAt instanceof fc2) {
                fc2 fc2Var2 = (fc2) childAt;
                int top = fc2Var2.getTop();
                fc2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = fc2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                fc2Var2.D3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - hl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                a77 messageObject2 = fc2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.g4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = fc2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof fl1) {
                fl1 fl1Var2 = (fl1) childAt;
                fl1Var2.k0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (fl1Var2.S()) {
                    fl1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof fc2) || (childAt instanceof fl1)) {
                        fc2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                pf1 pf1Var = this.E0;
                if ((pf1Var == null || (!pf1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof fl1) && ((fl1) childAt).getMessageObject().l0) {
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
        zc zcVar = this.e0;
        if (zcVar != null) {
            if (!z2) {
                zcVar.setTranslationY((-hl.u) - 100);
                this.fragmentView.invalidate();
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null && a77Var.g4() && this.W) {
                    MediaController.z().m0(false);
                }
            } else {
                MediaController.z().m0(true);
            }
        }
        if (fc2Var != null) {
            if (fc2Var instanceof fc2) {
                messageObject = fc2Var.getMessageObject();
            } else {
                messageObject = ((fl1) fc2Var).getMessageObject();
            }
            this.N.i0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof fc2) && !(view2 instanceof fl1)) {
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
                P0(!this.R);
            }
            int bottom2 = view.getBottom() - this.w.getPaddingTop();
            if (bottom2 > this.N.getMeasuredHeight() && bottom2 < (this.N.getMeasuredHeight() << 1)) {
                this.N.setTranslationY(((-fl1Var.getMeasuredHeight()) << 1) + bottom2);
                return;
            }
            this.N.setTranslationY(0.0f);
            return;
        }
        P0(true);
        this.N.setTranslationY(0.0f);
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Ee));
        arrayList.add(new xsb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G8));
        arrayList.add(new xsb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.E8));
        arrayList.add(new xsb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.F8));
        arrayList.add(new xsb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.A8));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Sb));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Nd));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Tb));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Vd));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Zb));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Wd));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.ac));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.nc));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.pc));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.oc));
        arrayList.add(new xsb(this.w, 0, new Class[]{fc2.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.gf));
        arrayList.add(new xsb(this.w, 131072, new Class[]{lf2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (wsb) null, xrb.xf));
        View view = this.r;
        int i = xrb.cd;
        arrayList.add(new xsb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        return arrayList;
    }

    public final void h1() {
        boolean z;
        fu fuVar = this.w;
        if (fuVar != null) {
            int childCount = fuVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt;
                    a77 messageObject = fc2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.y()) {
                            fc2Var.setDrawSelectionBackground(false);
                            fc2Var.m3(false, true);
                            fc2Var.o3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fc2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            gf1 gf1Var = this.J0;
                            if (gf1Var != null) {
                                hl.r(gf1Var);
                            }
                            gf1 gf1Var2 = new gf1(this, (byte) 0);
                            this.J0 = gf1Var2;
                            hl.e3(gf1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            fc2Var.v3(this.x0);
                        } else {
                            fc2Var.v3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        fc2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    fl1Var.setMessageObject(fl1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    fl1Var.setSpoilersSuppressed(z2);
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
        lq7.e().b(this, lq7.l4);
        lq7.f(this.currentAccount).b(this, lq7.h2);
        lq7.f(this.currentAccount).b(this, lq7.g2);
        lq7.f(this.currentAccount).b(this, lq7.f2);
        lq7.f(this.currentAccount).b(this, lq7.e2);
        lq7.e().b(this, lq7.C4);
        W0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ef7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new cf1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new oy((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.e().n(this, lq7.l4);
        lq7.f(this.currentAccount).n(this, lq7.h2);
        lq7.f(this.currentAccount).n(this, lq7.g2);
        lq7.f(this.currentAccount).n(this, lq7.f2);
        lq7.f(this.currentAccount).n(this, lq7.e2);
        lq7.e().n(this, lq7.C4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            c0d c0dVar = wf1Var.w;
            if (c0dVar != null) {
                c0dVar.b(false);
            }
            wf1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        zi4 zi4Var = zi4.f;
        if (zi4Var != null && zi4Var.a) {
            zi4 t = zi4.t();
            if (t.a) {
                int i = dc0.G;
                ((tb0) t.d).b(false);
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
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            c0d c0dVar = wf1Var.w;
            if (c0dVar != null) {
                c0dVar.b(true);
            }
            wf1Var.G = false;
        }
        this.k0 = false;
        K0(false);
        if (this.l0) {
            this.l0 = false;
            vf1 vf1Var = this.F;
            if (vf1Var != null) {
                vf1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(xrb.w0(null, xrb.Zc, false));
            }
        } catch (Exception e) {
            ed4.g(e, true);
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

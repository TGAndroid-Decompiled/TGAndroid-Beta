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
public final class yg1 extends e implements as7 {
    public static int R0 = 10;
    public static final int[] S0 = {es7.T, es7.r, es7.s, es7.C, es7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final mg1 D0;
    public e07 E;
    public pg1 E0;
    public vg1 F;
    public final ArrayList F0;
    public TextView G;
    public final bm6 G0;
    public iw1 H;
    public kg1 H0;
    public FrameLayout I;
    public int I0;
    public u92 J;
    public gg1 J0;
    public LinearLayout K;
    public md2 K0;
    public ImageView L;
    public int L0;
    public xb M;
    public final xg1 M0;
    public fm1 N;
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
    public l02 X;
    public wg1 Y;
    public u87 Z;
    public final d35 a;
    public TLRPC.ChannelParticipant a0;
    public final jm0 b;
    public FrameLayout b0;
    public final jm0 c;
    public ImageView c0;
    public final vs3 d;
    public ura d0;
    public final int e;
    public hd e0;
    public final TLRPC.Chat f;
    public vx f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final bm6 m0;
    public FrameLayout n;
    public final bm6 n0;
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
    public su w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public ms y;
    public bm6 y0;
    public final co z0;

    public yg1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new bm6();
        this.n0 = new bm6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new co(S0);
        this.A0 = new HashMap();
        this.D0 = new mg1(this);
        this.F0 = new ArrayList();
        this.G0 = new bm6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new xg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        f25 f25Var = this.glassEngine;
        f25Var.a = new dg1(this);
        ?? obj = new Object();
        this.a = obj;
        jm0 jm0Var = new jm0(obj, obj, obj);
        this.b = jm0Var;
        jm0Var.j = f25Var;
        if (Build.VERSION.SDK_INT >= 31 && mka.f()) {
            vs3 vs3Var = new vs3(false);
            this.d = vs3Var;
            this.glassEngine.a(vs3Var);
            c35 c35Var = new c35(obj);
            c35Var.d = vs3Var;
            c35Var.e = -3;
            c35Var.f = obj;
            if (hc6.e(262144)) {
                c35 c35Var2 = new c35(obj);
                c35Var2.d = vs3Var;
                c35Var2.e = -2;
                c35Var2.f = obj;
                jm0 jm0Var2 = new jm0(c35Var2, c35Var2, c35Var2);
                this.c = jm0Var2;
                jm0Var2.j = this.glassEngine;
                if (hc6.e(262144)) {
                    M2 = pl.M(8.0f);
                } else {
                    M2 = pl.M(48.0f);
                }
                jm0Var2.d = M2;
                jm0Var2.e = M2;
                jm0Var2.k = true;
                this.e = 0;
            } else {
                jm0 jm0Var3 = new jm0(c35Var, c35Var, c35Var);
                this.c = jm0Var3;
                jm0Var3.j = this.glassEngine;
                if (hc6.e(262144)) {
                    M = pl.M(8.0f);
                } else {
                    M = pl.M(48.0f);
                }
                jm0Var3.d = M;
                jm0Var3.e = M;
                this.e = pl.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            jm0 jm0Var4 = new jm0(obj, obj, obj);
            this.c = jm0Var4;
            jm0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static rx8 P0(CharSequence charSequence) {
        no2[] no2VarArr;
        if (charSequence instanceof Spannable) {
            for (no2 no2Var : (no2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), no2.class)) {
                if (no2Var != null) {
                    Drawable drawable = no2Var.c;
                    if (drawable instanceof rx8) {
                        return (rx8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int c0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int d0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static void d1(int i, u87 u87Var) {
        if (u87Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = u87Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = u87Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            u87Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = qf6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        u87Var.j5();
    }

    public static int e0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int f0(yg1 yg1Var) {
        return yg1Var.classGuid;
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = pl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            xl1.j();
            spannableStringBuilder.setSpan(xl1.g(pl.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int g0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int h0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int i0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int j0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int l0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int m0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int n0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int o0(yg1 yg1Var) {
        return yg1Var.currentAccount;
    }

    public static int p0(yg1 yg1Var) {
        return yg1Var.classGuid;
    }

    public static a w0(yg1 yg1Var) {
        return yg1Var.actionBar;
    }

    public static a x0(yg1 yg1Var) {
        return yg1Var.actionBar;
    }

    public static a y0(yg1 yg1Var) {
        return yg1Var.actionBar;
    }

    public final u87 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        u87 u87Var;
        u87 u87Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            u87Var = null;
            if (i < arrayList2.size()) {
                u87Var2 = (u87) arrayList2.get(i);
                if (u87Var2 != null && u87Var2.U == 1 && u87Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                u87Var2 = null;
                break;
            }
        }
        if (u87Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((u87) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ve4.g(e, true);
            }
            u87Var2 = new u87(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        u87Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            u87Var2.J0 = j;
        } else {
            u87Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new x00((byte) 2)).distinct().map(new eg1(this, (byte) 0)).filter(new mh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u87.F5(qf6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            rx8 P0 = P0(u87Var2.v);
            int i2 = 2131750992;
            if (P0 == null) {
                if (z) {
                    i2 = 2131750993;
                }
                P0 = new rx8(qf6.M0(i2, null));
                Typeface o = pl.o();
                un unVar = P0.a;
                unVar.x(o);
                unVar.w(pl.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                un unVar2 = P0.a;
                if (z) {
                    i2 = 2131750993;
                }
                unVar2.t(qf6.M0(i2, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), pl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new no2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        u87Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            u87Var = (u87) a10.g(1, arrayList);
        }
        if (u87Var != null) {
            long j3 = u87Var.T;
            bm6 bm6Var = this.G0;
            if (!bm6Var.d(j3)) {
                long j4 = u87Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                bm6Var.k(j4, Integer.valueOf(i3));
            }
            u87Var2.m1 = ((Integer) bm6Var.f(u87Var.T)).intValue();
        }
        return u87Var2;
    }

    public final void J0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg1.J0(android.os.Bundle, long):void");
    }

    public final void K0(u87 u87Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qf6.M0(2131689472, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
        if (u87Var.D == 3) {
            qdVar.U = qf6.M0(2131747896, null);
        } else {
            qdVar.U = qf6.a0(null, null, 2131747923, u87Var.F0().mime_type);
        }
        showDialog(qdVar);
    }

    public final void L0(boolean z) {
        int abs;
        ms msVar = this.y;
        if (msVar != null && !this.k0) {
            int K0 = msVar.K0();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg1.M0(android.view.View, float, float):boolean");
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            hd hdVar = new hd((byte) 7, getParentActivity(), this);
            this.e0 = hdVar;
            hdVar.setOutlineProvider(new gj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            vx vxVar = new vx(getParentActivity());
            this.f0 = vxVar;
            vxVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, sye.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, sye.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            wg1 wg1Var = this.Y;
            hd hdVar2 = this.e0;
            int i = pl.u;
            wg1Var.addView(hdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        long j;
        u87 u87Var;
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
                u87 u87Var2 = (u87) arrayList4.get(i3);
                if (u87Var2 != null && (tL_channelAdminLogEvent2 = u87Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (u87Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    u87Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    u87Var = (u87) arrayList4.get(i5);
                } else {
                    u87Var = null;
                }
                if (u87Var != null && (tL_channelAdminLogEvent = u87Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(u87Var2);
                } else {
                    arrayList2.add(u87Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = u87Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((u87) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((u87) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        u87 u87Var3 = (u87) a10.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(u87Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, u87Var3);
                            arrayList2.add(u87Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (u87) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = u87Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            u87Var3.M1 = true;
                            vg1 vg1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            vg1Var.g(i + size);
                            vg1 vg1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            vg1Var2.g(size + i2 + 1);
                        }
                        long j3 = u87Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(I0(j3, u87Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        u87 u87Var4 = (u87) a10.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(I0(u87Var4.T, u87Var4.L1.user_id, arrayList5, true, false));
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
                    this.S.addListener(new a91(this, (byte) 4));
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
        vs3 vs3Var;
        if (Build.VERSION.SDK_INT >= 31 && (vs3Var = this.d) != null) {
            if (a0e.a(i, 4)) {
                p25 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                vs3Var.h(e);
            }
            wg1 wg1Var = this.Y;
            Objects.requireNonNull(wg1Var);
            vs3Var.e(new ks0(wg1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void S0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg1.S0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pl.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232584).mutate().getPadding(rect);
            uub.h(wtb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), sye.o(-1, 8));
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
                    a8Var.setMinimumWidth(pl.M(200.0f));
                    a8Var.j((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        a8Var.d(getThemedColor(wtb.q7), getThemedColor(wtb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new rf(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            jg1 jg1Var = new jg1(this, this.Y.getContext(), (byte) 0);
            jg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            jg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            kg1 kg1Var = new kg1(this, jg1Var);
            this.H0 = kg1Var;
            kg1Var.e = true;
            kg1Var.c = (short) 220;
            kg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            jg1Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - jg1Var.getMeasuredWidth()) + rect.left) - pl.M(28.0f);
            if (left < pl.M(6.0f)) {
                left = pl.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - pl.M(6.0f)) - jg1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - pl.M(6.0f)) - jg1Var.getMeasuredWidth();
            }
            if (pl.Q1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = pl.M(48.0f) + jg1Var.getMeasuredHeight();
            int R = this.Y.R();
            if (R > pl.M(20.0f)) {
                height += R;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > pl.M(240.0f)) {
                    i += pl.M(240.0f) - M;
                }
                if (i < this.w.getY() + pl.M(24.0f)) {
                    i = (int) (this.w.getY() + pl.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - pl.M(8.0f)) {
                        i = i4 - pl.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = pl.m;
                }
                i = i2;
            }
            jg1Var.setMaxHeight(height - i);
            this.H0.showAtLocation(this.w, 51, left, i);
            this.H0.b();
        }
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().O3;
                channelParticipant.peer = getMessagesController().y1(channelParticipant.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new cg1(this, (byte) 1));
                }
                this.v0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof jb) {
                ((jb) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        u87 u87Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        ah7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ah7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            bm6 bm6Var = this.m0;
            if (bm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                u87 u87Var2 = new u87(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (u87Var2.U >= 0) {
                    bm6Var.k(tL_channelAdminLogEvent.id, u87Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            u87 u87Var3 = (u87) arrayList.get(size);
            if (u87Var3 != null && u87Var3.U != 0 && u87Var3.M1() >= 0) {
                this.n0.k(u87Var3.M1(), u87Var3);
            }
            if (u87Var3 != null && (message = u87Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                u87Var = (u87) arrayList.get(i3);
                                if (u87Var.U != 1 && u87Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            u87Var = null;
                            break;
                        }
                    }
                    if (u87Var != null) {
                        u87Var3.C = u87Var;
                    }
                }
                arrayList2.add(u87Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            iw6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new gg1(this, (byte) 1), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        pl.V3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        vg1 vg1Var = this.F;
        if (vg1Var != null) {
            vg1Var.f();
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
        ah7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ah7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            bm6 bm6Var = this.m0;
            if (bm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                u87 u87Var = new u87(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (u87Var.U >= 0 && (((tL_channelAdminLogEvent = u87Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !bm6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, u87Var);
                    bm6Var.k(tL_channelAdminLogEvent2.id, u87Var);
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
        vg1 vg1Var;
        if (!this.t0) {
            ArrayList arrayList = this.p0;
            if (z) {
                this.P = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    pl.V3(frameLayout, true, 0.3f, true, true);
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
            tL_channels_getAdminLog.channel = ah7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(ah7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            g1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new cg1(this, (byte) 3));
            if (z && (vg1Var = this.F) != null) {
                vg1Var.f();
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
        tL_channels_getAdminLog.channel = ah7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(ah7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new cg1(this, (byte) 0));
    }

    public final void a1(boolean z) {
        int i;
        long j;
        su suVar = this.w;
        if (suVar != null && this.y != null && suVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            md2 md2Var = null;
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
                        md2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        md2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (md2Var != null) {
                if (md2Var instanceof md2) {
                    j = md2Var.getMessageObject().T;
                } else if (md2Var instanceof fm1) {
                    j = md2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - md2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.xj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.wf));
        hashSet.add(Integer.valueOf(wtb.vf));
        hashSet.add(Integer.valueOf(wtb.Gc));
        hashSet.add(Integer.valueOf(wtb.hf));
        hashSet.add(Integer.valueOf(wtb.Ic));
        hashSet.add(Integer.valueOf(wtb.Hc));
        hashSet.add(Integer.valueOf(wtb.kf));
        hashSet.add(Integer.valueOf(wtb.jf));
        hashSet.add(Integer.valueOf(wtb.md));
        hashSet.add(Integer.valueOf(wtb.af));
        hashSet.add(Integer.valueOf(wtb.ld));
        hashSet.add(Integer.valueOf(wtb.Ze));
        hashSet.add(Integer.valueOf(wtb.Hb));
        hashSet.add(Integer.valueOf(wtb.Fc));
        hashSet.add(Integer.valueOf(wtb.Gb));
        hashSet.add(Integer.valueOf(wtb.Ec));
        hashSet.add(Integer.valueOf(wtb.Rb));
        hashSet.add(Integer.valueOf(wtb.Ld));
        hashSet.add(Integer.valueOf(wtb.Be));
        hashSet.add(Integer.valueOf(wtb.Cc));
        hashSet.add(Integer.valueOf(wtb.Ae));
        hashSet.add(Integer.valueOf(wtb.Bc));
        hashSet.add(Integer.valueOf(wtb.ze));
        hashSet.add(Integer.valueOf(wtb.Ac));
        hashSet.add(Integer.valueOf(wtb.ye));
        hashSet.add(Integer.valueOf(wtb.zc));
        hashSet.add(Integer.valueOf(wtb.xe));
        hashSet.add(Integer.valueOf(wtb.yc));
        hashSet.add(Integer.valueOf(wtb.we));
        hashSet.add(Integer.valueOf(wtb.xc));
        hashSet.add(Integer.valueOf(wtb.ve));
        hashSet.add(Integer.valueOf(wtb.wc));
        hashSet.add(Integer.valueOf(wtb.ue));
        hashSet.add(Integer.valueOf(wtb.vc));
        hashSet.add(Integer.valueOf(wtb.te));
        hashSet.add(Integer.valueOf(wtb.uc));
        hashSet.add(Integer.valueOf(wtb.se));
        hashSet.add(Integer.valueOf(wtb.tc));
        hashSet.add(Integer.valueOf(wtb.re));
        hashSet.add(Integer.valueOf(wtb.sc));
        hashSet.add(Integer.valueOf(wtb.qe));
        hashSet.add(Integer.valueOf(wtb.rc));
        hashSet.add(Integer.valueOf(wtb.pe));
        hashSet.add(Integer.valueOf(wtb.qc));
        hashSet.add(Integer.valueOf(wtb.me));
        hashSet.add(Integer.valueOf(wtb.oe));
        hashSet.add(Integer.valueOf(wtb.ne));
        hashSet.add(Integer.valueOf(wtb.le));
        hashSet.add(Integer.valueOf(wtb.mc));
        hashSet.add(Integer.valueOf(wtb.ke));
        hashSet.add(Integer.valueOf(wtb.lc));
        hashSet.add(Integer.valueOf(wtb.je));
        hashSet.add(Integer.valueOf(wtb.kc));
        hashSet.add(Integer.valueOf(wtb.ie));
        hashSet.add(Integer.valueOf(wtb.cc));
        hashSet.add(Integer.valueOf(wtb.ge));
        hashSet.add(Integer.valueOf(wtb.ec));
        hashSet.add(Integer.valueOf(wtb.fe));
        hashSet.add(Integer.valueOf(wtb.jc));
        hashSet.add(Integer.valueOf(wtb.ee));
        hashSet.add(Integer.valueOf(wtb.be));
        hashSet.add(Integer.valueOf(wtb.ic));
        hashSet.add(Integer.valueOf(wtb.ae));
        hashSet.add(Integer.valueOf(wtb.hc));
        hashSet.add(Integer.valueOf(wtb.Zd));
        hashSet.add(Integer.valueOf(wtb.Yd));
        hashSet.add(Integer.valueOf(wtb.Yb));
        hashSet.add(Integer.valueOf(wtb.Ud));
        hashSet.add(Integer.valueOf(wtb.Xb));
        hashSet.add(Integer.valueOf(wtb.Td));
        hashSet.add(Integer.valueOf(wtb.Sd));
        hashSet.add(Integer.valueOf(wtb.Wb));
        hashSet.add(Integer.valueOf(wtb.Rd));
        hashSet.add(Integer.valueOf(wtb.Vb));
        hashSet.add(Integer.valueOf(wtb.Qd));
        hashSet.add(Integer.valueOf(wtb.Ub));
        hashSet.add(Integer.valueOf(wtb.Pd));
        hashSet.add(Integer.valueOf(wtb.Od));
        hashSet.add(Integer.valueOf(wtb.Md));
        hashSet.add(Integer.valueOf(wtb.Id));
        hashSet.add(Integer.valueOf(wtb.Qb));
        hashSet.add(Integer.valueOf(wtb.Hd));
        hashSet.add(Integer.valueOf(wtb.Pb));
        hashSet.add(Integer.valueOf(wtb.Fd));
        hashSet.add(Integer.valueOf(wtb.Ed));
        hashSet.add(Integer.valueOf(wtb.Dd));
        hashSet.add(Integer.valueOf(wtb.Cd));
        hashSet.add(Integer.valueOf(wtb.Ob));
        hashSet.add(Integer.valueOf(wtb.Bd));
        hashSet.add(Integer.valueOf(wtb.Ad));
        hashSet.add(Integer.valueOf(wtb.zd));
        hashSet.add(Integer.valueOf(wtb.xd));
        hashSet.add(Integer.valueOf(wtb.wd));
        hashSet.add(Integer.valueOf(wtb.qa));
        hashSet.add(Integer.valueOf(wtb.r7));
        hashSet.add(Integer.valueOf(wtb.zb));
        hashSet.add(Integer.valueOf(wtb.vd));
        hashSet.add(Integer.valueOf(wtb.ud));
        hashSet.add(Integer.valueOf(wtb.Nb));
        hashSet.add(Integer.valueOf(wtb.Mb));
        hashSet.add(Integer.valueOf(wtb.td));
        hashSet.add(Integer.valueOf(wtb.sd));
        hashSet.add(Integer.valueOf(wtb.rd));
        hashSet.add(Integer.valueOf(wtb.Lb));
        hashSet.add(Integer.valueOf(wtb.Kb));
        hashSet.add(Integer.valueOf(wtb.qd));
        hashSet.add(Integer.valueOf(wtb.pd));
        hashSet.add(Integer.valueOf(wtb.od));
        hashSet.add(Integer.valueOf(wtb.Jb));
        hashSet.add(Integer.valueOf(wtb.Ib));
        hashSet.add(Integer.valueOf(wtb.jd));
        hashSet.add(Integer.valueOf(wtb.Db));
        hashSet.add(Integer.valueOf(wtb.Cb));
        hashSet.add(Integer.valueOf(wtb.Bb));
        hashSet.add(Integer.valueOf(wtb.Ab));
        hashSet.add(Integer.valueOf(wtb.Yc));
        hashSet.add(Integer.valueOf(wtb.Xc));
        hashSet.add(Integer.valueOf(wtb.Wc));
        hashSet.add(Integer.valueOf(wtb.Vc));
        hashSet.add(Integer.valueOf(wtb.dd));
        hashSet.add(Integer.valueOf(wtb.cd));
        hashSet.add(Integer.valueOf(wtb.bd));
        hashSet.add(Integer.valueOf(wtb.ad));
        hashSet.add(Integer.valueOf(wtb.sb));
        hashSet.add(Integer.valueOf(wtb.wb));
        hashSet.add(Integer.valueOf(wtb.vb));
        hashSet.add(Integer.valueOf(wtb.ub));
        hashSet.add(Integer.valueOf(wtb.rb));
        hashSet.add(Integer.valueOf(wtb.tb));
        hashSet.add(Integer.valueOf(wtb.ta));
        hashSet.add(Integer.valueOf(wtb.Uc));
        hashSet.add(Integer.valueOf(wtb.ra));
        hashSet.add(Integer.valueOf(wtb.o8));
        hashSet.add(Integer.valueOf(wtb.n8));
        hashSet.add(Integer.valueOf(wtb.m8));
        hashSet.add(Integer.valueOf(wtb.l8));
        hashSet.add(Integer.valueOf(wtb.k8));
        hashSet.add(Integer.valueOf(wtb.j8));
        hashSet.add(Integer.valueOf(wtb.i8));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.B8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final int b1(u87 u87Var) {
        md2 md2Var = this.K0;
        if (md2Var != null) {
            md2Var.xd = 0;
            md2Var.yd = null;
        }
        return 0;
    }

    public final void c1(defpackage.u87 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg1.c1(u87):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new md2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        wtb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!pl.Q1());
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        u92 u92Var = new u92(context, null, false, null);
        this.J = u92Var;
        pt1 pt1Var = u92Var.h;
        if (pt1Var != null) {
            pt1Var.setTextSizePx(pl.M(17.5f));
        }
        pt1 pt1Var2 = u92Var.r;
        if (pt1Var2 != null) {
            pt1Var2.setTextSizePx(pl.M(13.5f));
        }
        u92Var.m0 = true;
        this.J.setOccupyStatusBar(!pl.Q1());
        this.actionBar.addView(this.J, 0, sye.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new p20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(qf6.M0(2131745549, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        u92 u92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        u92Var2.setTitle(chat.title);
        this.J.setSubtitle(qf6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        og1 og1Var = new og1(this, context);
        this.fragmentView = og1Var;
        this.Y = og1Var;
        og1Var.setOccupyStatusBar(!pl.Q1());
        this.Y.W(wtb.r0());
        a aVar = this.actionBar;
        om0 o = h0e.o(this.resourceProvider);
        jm0 jm0Var = this.c;
        aVar.T(jm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, sye.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new uz9(this.M, this.Y, pl.M(12.0f), wtb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, sye.t(54, 54, 17, 16, 20, 16, -4));
        xb xbVar = new xb(context, (byte) 14);
        this.M = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        xb xbVar2 = this.M;
        int i2 = wtb.Zc;
        uub.X(xbVar2, i2, null);
        this.M.setPadding(pl.M(8.0f), pl.M(5.0f), pl.M(8.0f), pl.M(5.0f));
        this.K.addView(this.M, sye.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, sye.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        su suVar = new su((byte) 5, context, this);
        this.w = suVar;
        suVar.setOnItemClickListener(new if9(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        su suVar2 = this.w;
        vg1 vg1Var = new vg1(this, context);
        this.F = vg1Var;
        suVar2.setAdapter(vg1Var);
        this.w.setClipToPadding(false);
        su suVar3 = this.w;
        int i3 = pl.m;
        int i4 = this.e;
        suVar3.setPadding(0, pl.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, pl.M(60.0f) + i4 + pl.n);
        su suVar4 = this.w;
        pg1 pg1Var = new pg1(this, this.w, this.resourceProvider);
        this.E0 = pg1Var;
        suVar4.setItemAnimator(pg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ms msVar = new ms(this);
        this.y = msVar;
        msVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        e07 e07Var = new e07(this.w, this.y);
        this.E = e07Var;
        e07Var.n = new dg1(this);
        e07Var.r = this.M0;
        this.Y.addView(this.w, sye.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        l02 l02Var = new l02(context);
        this.X = l02Var;
        l02Var.setup(this.b);
        this.X.setFadeZoneTop(pl.M(2.0f) + a.getCurrentActionBarHeight() + pl.m);
        this.X.setFadeHeightTop(pl.M(60.0f));
        this.X.setFadeZoneBottom(pl.M(7.0f) + pl.M(44.0f) + pl.M(9.0f) + pl.n);
        this.X.setFadeHeightBottom(pl.M(60.0f));
        this.Y.addView(this.X, sye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, sye.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new uz9(this.r, this.Y, pl.M(18.0f), wtb.f2));
        this.n.addView(this.r, sye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pl.M(28.0f));
        this.s.setProgressColor(wtb.w0(null, i2, false));
        this.n.addView(this.s, sye.e(32, 32, 17));
        fm1 fm1Var = new fm1(context);
        this.N = fm1Var;
        fm1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, sye.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        stb stbVar = this.resourceProvider;
        iw1 iw1Var = new iw1(context, stbVar, h0e.b(stbVar), jm0Var);
        this.H = iw1Var;
        iw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-pl.n);
        this.H.c(4, true, false);
        iw1 iw1Var2 = this.H;
        hm0 c = iw1Var2.n.c(iw1Var2, null, false);
        c.q(iw1Var2.r);
        op8.r(c, pl.M(22.0f), 6.0f);
        iw1Var2.w = c;
        this.Y.addView(this.H, sye.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final yg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yg1 yg1Var = this.b;
                switch (b) {
                    case 0:
                        if (yg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yg1Var, yg1Var.w0, yg1Var.y0, yg1Var.f.megagroup);
                            jbVar.U0(yg1Var.v0);
                            jbVar.X1 = new dg1(yg1Var);
                            yg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yg1Var.getParentActivity());
                        boolean z = yg1Var.f.megagroup;
                        qd qdVar = alertDialog$Builder.a;
                        if (z) {
                            qdVar.U = pl.U2(qf6.M0(2131750934, null));
                        } else {
                            qdVar.U = pl.U2(qf6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        qdVar.S = qf6.M0(2131750932, null);
                        yg1Var.showDialog(qdVar);
                        return;
                    default:
                        if (yg1Var.getParentActivity() != null) {
                            pl.v1(yg1Var.O.getSearchField());
                            yg1Var.showDialog((ly0) rj.o(yg1Var.getParentActivity(), new bg1(yg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(pl.o());
        uub.X(this.G, wtb.sf, null);
        this.G.setText(qf6.M0(2131745696, null));
        this.G.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, sye.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final yg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yg1 yg1Var = this.b;
                switch (b) {
                    case 0:
                        if (yg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yg1Var, yg1Var.w0, yg1Var.y0, yg1Var.f.megagroup);
                            jbVar.U0(yg1Var.v0);
                            jbVar.X1 = new dg1(yg1Var);
                            yg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yg1Var.getParentActivity());
                        boolean z = yg1Var.f.megagroup;
                        qd qdVar = alertDialog$Builder.a;
                        if (z) {
                            qdVar.U = pl.U2(qf6.M0(2131750934, null));
                        } else {
                            qdVar.U = pl.U2(qf6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        qdVar.S = qf6.M0(2131750932, null);
                        yg1Var.showDialog(qdVar);
                        return;
                    default:
                        if (yg1Var.getParentActivity() != null) {
                            pl.v1(yg1Var.O.getSearchField());
                            yg1Var.showDialog((ly0) rj.o(yg1Var.getParentActivity(), new bg1(yg1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, pl.M(3.0f), 0, 0);
        this.Y.addView(this.b0, sye.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232084);
        uub.s(this.c0, wtb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, sye.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final yg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yg1 yg1Var = this.b;
                switch (b) {
                    case 0:
                        if (yg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(yg1Var, yg1Var.w0, yg1Var.y0, yg1Var.f.megagroup);
                            jbVar.U0(yg1Var.v0);
                            jbVar.X1 = new dg1(yg1Var);
                            yg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yg1Var.getParentActivity());
                        boolean z = yg1Var.f.megagroup;
                        qd qdVar = alertDialog$Builder.a;
                        if (z) {
                            qdVar.U = pl.U2(qf6.M0(2131750934, null));
                        } else {
                            qdVar.U = pl.U2(qf6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        qdVar.S = qf6.M0(2131750932, null);
                        yg1Var.showDialog(qdVar);
                        return;
                    default:
                        if (yg1Var.getParentActivity() != null) {
                            pl.v1(yg1Var.O.getSearchField());
                            yg1Var.showDialog((ly0) rj.o(yg1Var.getParentActivity(), new bg1(yg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        ura uraVar = new ura(context);
        this.d0 = uraVar;
        uub.W(uraVar, wtb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(pl.o());
        this.b0.addView(this.d0, sye.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            pl.V3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            pl.V3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        su suVar5 = this.w;
        suVar5.X1 = true;
        suVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(pl.M(51.0f));
        this.Y.addView(this.x, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        md2 md2Var;
        u87 messageObject;
        md2 md2Var2;
        u87 messageObject2;
        md2 md2Var3;
        u87 messageObject3;
        boolean z;
        if (i == es7.l4) {
            su suVar = this.w;
            if (suVar != null) {
                suVar.m1();
                return;
            }
            return;
        }
        if (i == es7.h2) {
            if (((u87) objArr[0]).h4()) {
                MediaController.z().s0(N0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof md2) {
                            md2 md2Var4 = (md2) childAt;
                            u87 messageObject4 = md2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.h4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = md2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(md2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    u87 u87Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-pl.u) - 100);
                        this.fragmentView.invalidate();
                        if (u87Var != null && u87Var.h4() && (this.W || MediaController.z().I0 != null)) {
                            MediaController.z().m0(false);
                        }
                    } else {
                        MediaController.z().m0(true);
                    }
                }
            }
            su suVar2 = this.w;
            if (suVar2 != null) {
                int childCount2 = suVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof md2) && (messageObject3 = (md2Var3 = (md2) childAt2).getMessageObject()) != null) {
                        if (!u87.R4(messageObject3.k) && !messageObject3.J3()) {
                            if (messageObject3.h4()) {
                                md2Var3.p0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.H5();
                                    md2Var3.invalidate();
                                }
                            }
                        } else {
                            md2Var3.S3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != es7.f2 && i != es7.g2) {
            if (i == es7.e2) {
                Integer num = (Integer) objArr[0];
                su suVar3 = this.w;
                if (suVar3 != null) {
                    int childCount3 = suVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof md2) && (messageObject2 = (md2Var2 = (md2) childAt3).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                            u87 u87Var2 = MediaController.z().v0;
                            if (u87Var2 != null) {
                                messageObject2.b0 = u87Var2.b0;
                                messageObject2.i0 = u87Var2.i0;
                                messageObject2.j0 = u87Var2.j0;
                                md2Var2.X3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == es7.C4 && this.fragmentView != null) {
                this.Y.W(wtb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.m1();
            }
        } else {
            su suVar4 = this.w;
            if (suVar4 != null) {
                int childCount4 = suVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof md2) && (messageObject = (md2Var = (md2) childAt4).getMessageObject()) != null) {
                        if (!u87.R4(messageObject.k) && !messageObject.J3()) {
                            if (messageObject.h4() && !MediaController.z().H(messageObject)) {
                                md2Var.p0(null, true);
                            }
                        } else {
                            md2Var.S3(false, true, false);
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
        ah7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        yw5 yw5Var = new yw5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, oe2.T(chat));
        yw5Var.Z1 = new ng1(this);
        yw5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(pl.M(8.0f), pl.M(3.0f), pl.M(8.0f), pl.M(3.0f));
            this.M.setText(pl.U2(qf6.M0(2131747919, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
            boolean z = this.f.megagroup;
            xb xbVar = this.M;
            if (z) {
                SpannableStringBuilder U2 = pl.U2(qf6.M0(2131750969, null));
                f1(U2);
                xbVar.setText(U2);
                return;
            }
            SpannableStringBuilder U22 = pl.U2(qf6.M0(2131750968, null));
            f1(U22);
            xbVar.setText(U22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(pl.M(8.0f), pl.M(3.0f), pl.M(8.0f), pl.M(3.0f));
            this.M.setText(pl.U2(qf6.M0(2131747918, null)));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ee));
        arrayList.add(new wub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G8));
        arrayList.add(new wub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.E8));
        arrayList.add(new wub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.F8));
        arrayList.add(new wub(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.A8));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Sb));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vd));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zb));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wd));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ac));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.nc));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.pc));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.oc));
        arrayList.add(new wub(this.w, 0, new Class[]{md2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.gf));
        arrayList.add(new wub(this.w, 131072, new Class[]{sg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (vub) null, wtb.xf));
        View view = this.r;
        int i = wtb.cd;
        arrayList.add(new wub(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    public final void h1() {
        fm1 fm1Var;
        u87 messageObject;
        int i;
        su suVar = this.w;
        if (suVar == null) {
            return;
        }
        int childCount = suVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        md2 md2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof ud2) {
                ud2 ud2Var = (ud2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                ud2Var.f = y;
                ud2Var.h = backgroundSizeY;
            } else if (childAt instanceof md2) {
                md2 md2Var2 = (md2) childAt;
                int top = md2Var2.getTop();
                md2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = md2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                md2Var2.E3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - pl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                u87 messageObject2 = md2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.h4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = md2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof fm1) {
                fm1 fm1Var2 = (fm1) childAt;
                fm1Var2.k0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (fm1Var2.T()) {
                    fm1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof md2) || (childAt instanceof fm1)) {
                        md2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                pg1 pg1Var = this.E0;
                if ((pg1Var == null || (!pg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof fm1) && ((fm1) childAt).getMessageObject().l0) {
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
        hd hdVar = this.e0;
        if (hdVar != null) {
            if (!z2) {
                hdVar.setTranslationY((-pl.u) - 100);
                this.fragmentView.invalidate();
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null && u87Var.h4() && this.W) {
                    MediaController.z().m0(false);
                }
            } else {
                MediaController.z().m0(true);
            }
        }
        if (md2Var != null) {
            if (md2Var instanceof md2) {
                messageObject = md2Var.getMessageObject();
            } else {
                messageObject = ((fm1) md2Var).getMessageObject();
            }
            this.N.i0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof md2) && !(view2 instanceof fm1)) {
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
                this.N.setTranslationY(((-fm1Var.getMeasuredHeight()) << 1) + bottom2);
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
        su suVar = this.w;
        if (suVar != null) {
            int childCount = suVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    u87 messageObject = md2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.B()) {
                            md2Var.setDrawSelectionBackground(false);
                            md2Var.m3(false, true);
                            md2Var.o3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        md2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            gg1 gg1Var = this.J0;
                            if (gg1Var != null) {
                                pl.r(gg1Var);
                            }
                            gg1 gg1Var2 = new gg1(this, (byte) 0);
                            this.J0 = gg1Var2;
                            pl.f3(gg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            md2Var.v3(this.x0);
                        } else {
                            md2Var.v3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        md2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof fm1) {
                    fm1 fm1Var = (fm1) childAt;
                    fm1Var.setMessageObject(fm1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    fm1Var.setSpoilersSuppressed(z2);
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
        es7.e().b(this, es7.l4);
        es7.f(this.currentAccount).b(this, es7.h2);
        es7.f(this.currentAccount).b(this, es7.g2);
        es7.f(this.currentAccount).b(this, es7.f2);
        es7.f(this.currentAccount).b(this, es7.e2);
        es7.e().b(this, es7.C4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ah7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new cg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new oz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.e().n(this, es7.l4);
        es7.f(this.currentAccount).n(this, es7.h2);
        es7.f(this.currentAccount).n(this, es7.g2);
        es7.f(this.currentAccount).n(this, es7.f2);
        es7.f(this.currentAccount).n(this, es7.e2);
        es7.e().n(this, es7.C4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        wg1 wg1Var = this.Y;
        if (wg1Var != null) {
            e2d e2dVar = wg1Var.w;
            if (e2dVar != null) {
                e2dVar.b(false);
            }
            wg1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        qk4 qk4Var = qk4.f;
        if (qk4Var != null && qk4Var.a) {
            qk4 t = qk4.t();
            if (t.a) {
                int i = bd0.G;
                ((rc0) t.d).b(false);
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
        wg1 wg1Var = this.Y;
        if (wg1Var != null) {
            e2d e2dVar = wg1Var.w;
            if (e2dVar != null) {
                e2dVar.b(true);
            }
            wg1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            vg1 vg1Var = this.F;
            if (vg1Var != null) {
                vg1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(wtb.w0(null, wtb.Zc, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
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

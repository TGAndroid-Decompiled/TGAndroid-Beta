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
public final class xg1 extends e implements nt7 {
    public static int R0 = 10;
    public static final int[] S0 = {rt7.V, rt7.r, rt7.s, rt7.C, rt7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final lg1 D0;
    public p07 E;
    public og1 E0;
    public ug1 F;
    public final ArrayList F0;
    public TextView G;
    public final lm6 G0;
    public hw1 H;
    public jg1 H0;
    public FrameLayout I;
    public int I0;
    public t92 J;
    public fg1 J0;
    public LinearLayout K;
    public ld2 K0;
    public ImageView L;
    public int L0;
    public xb M;
    public final wg1 M0;
    public em1 N;
    public long N0;
    public s7 O;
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
    public k02 X;
    public vg1 Y;
    public e97 Z;
    public final l35 a;
    public TLRPC.ChannelParticipant a0;
    public final jm0 b;
    public FrameLayout b0;
    public final jm0 c;
    public ImageView c0;
    public final ws3 d;
    public gta d0;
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
    public final lm6 m0;
    public FrameLayout n;
    public final lm6 n0;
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
    public lm6 y0;
    public final co z0;

    public xg1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new lm6();
        this.n0 = new lm6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new co(S0);
        this.A0 = new HashMap();
        this.D0 = new lg1(this);
        this.F0 = new ArrayList();
        this.G0 = new lm6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new wg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        n25 n25Var = this.glassEngine;
        n25Var.a = new cg1(this);
        ?? obj = new Object();
        this.a = obj;
        jm0 jm0Var = new jm0(obj, obj, obj);
        this.b = jm0Var;
        jm0Var.j = n25Var;
        if (Build.VERSION.SDK_INT >= 31 && tla.f()) {
            ws3 ws3Var = new ws3(false);
            this.d = ws3Var;
            this.glassEngine.a(ws3Var);
            k35 k35Var = new k35(obj);
            k35Var.d = ws3Var;
            k35Var.e = -3;
            k35Var.f = obj;
            if (rc6.e(262144)) {
                k35 k35Var2 = new k35(obj);
                k35Var2.d = ws3Var;
                k35Var2.e = -2;
                k35Var2.f = obj;
                jm0 jm0Var2 = new jm0(k35Var2, k35Var2, k35Var2);
                this.c = jm0Var2;
                jm0Var2.j = this.glassEngine;
                if (rc6.e(262144)) {
                    M2 = pl.M(8.0f);
                } else {
                    M2 = pl.M(48.0f);
                }
                jm0Var2.d = M2;
                jm0Var2.e = M2;
                jm0Var2.k = true;
                this.e = 0;
            } else {
                jm0 jm0Var3 = new jm0(k35Var, k35Var, k35Var);
                this.c = jm0Var3;
                jm0Var3.j = this.glassEngine;
                if (rc6.e(262144)) {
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

    public static yy8 P0(CharSequence charSequence) {
        no2[] no2VarArr;
        if (charSequence instanceof Spannable) {
            for (no2 no2Var : (no2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), no2.class)) {
                if (no2Var != null) {
                    Drawable drawable = no2Var.c;
                    if (drawable instanceof yy8) {
                        return (yy8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int c0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int d0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static void d1(int i, e97 e97Var) {
        if (e97Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = e97Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = e97Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            e97Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = ag6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        e97Var.j5();
    }

    public static int e0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int f0(xg1 xg1Var) {
        return xg1Var.classGuid;
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = pl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            wl1.j();
            spannableStringBuilder.setSpan(wl1.g(pl.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int g0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int h0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int i0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int j0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int l0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int m0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int n0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int o0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int p0(xg1 xg1Var) {
        return xg1Var.classGuid;
    }

    public static a w0(xg1 xg1Var) {
        return xg1Var.actionBar;
    }

    public static a x0(xg1 xg1Var) {
        return xg1Var.actionBar;
    }

    public static a y0(xg1 xg1Var) {
        return xg1Var.actionBar;
    }

    public final e97 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        e97 e97Var;
        e97 e97Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            e97Var = null;
            if (i < arrayList2.size()) {
                e97Var2 = (e97) arrayList2.get(i);
                if (e97Var2 != null && e97Var2.U == 1 && e97Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                e97Var2 = null;
                break;
            }
        }
        if (e97Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((e97) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ef4.g(e, true);
            }
            e97Var2 = new e97(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        e97Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            e97Var2.J0 = j;
        } else {
            e97Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new x00((byte) 2)).distinct().map(new dg1(this, (byte) 0)).filter(new mh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e97.F5(ag6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            yy8 P0 = P0(e97Var2.v);
            int i2 = 2131750992;
            if (P0 == null) {
                if (z) {
                    i2 = 2131750993;
                }
                P0 = new yy8(ag6.M0(i2, null));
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
                unVar2.t(ag6.M0(i2, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), pl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new no2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        e97Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            e97Var = (e97) a10.g(1, arrayList);
        }
        if (e97Var != null) {
            long j3 = e97Var.T;
            lm6 lm6Var = this.G0;
            if (!lm6Var.d(j3)) {
                long j4 = e97Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                lm6Var.k(j4, Integer.valueOf(i3));
            }
            e97Var2.m1 = ((Integer) lm6Var.f(e97Var.T)).intValue();
        }
        return e97Var2;
    }

    public final void J0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.J0(android.os.Bundle, long):void");
    }

    public final void K0(e97 e97Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ag6.M0(2131689472, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
        if (e97Var.D == 3) {
            qdVar.U = ag6.M0(2131747856, null);
        } else {
            qdVar.U = ag6.a0(null, null, 2131747883, e97Var.F0().mime_type);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.M0(android.view.View, float, float):boolean");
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
                this.e0.addView(this.f0, j0f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, j0f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            vg1 vg1Var = this.Y;
            hd hdVar2 = this.e0;
            int i = pl.u;
            vg1Var.addView(hdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        long j;
        e97 e97Var;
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
                e97 e97Var2 = (e97) arrayList4.get(i3);
                if (e97Var2 != null && (tL_channelAdminLogEvent2 = e97Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (e97Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    e97Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    e97Var = (e97) arrayList4.get(i5);
                } else {
                    e97Var = null;
                }
                if (e97Var != null && (tL_channelAdminLogEvent = e97Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(e97Var2);
                } else {
                    arrayList2.add(e97Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = e97Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((e97) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((e97) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        e97 e97Var3 = (e97) a10.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(e97Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, e97Var3);
                            arrayList2.add(e97Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (e97) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = e97Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            e97Var3.M1 = true;
                            ug1 ug1Var = this.F;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            ug1Var.g(i + size);
                            ug1 ug1Var2 = this.F;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            ug1Var2.g(size + i2 + 1);
                        }
                        long j3 = e97Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(I0(j3, e97Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        e97 e97Var4 = (e97) a10.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(I0(e97Var4.T, e97Var4.L1.user_id, arrayList5, true, false));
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
        ws3 ws3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ws3Var = this.d) != null) {
            if (q1e.a(i, 4)) {
                x25 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                ws3Var.h(e);
            }
            vg1 vg1Var = this.Y;
            Objects.requireNonNull(vg1Var);
            ws3Var.e(new ks0(vg1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
        }
    }

    public final void S0(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.S0(int, java.util.ArrayList, java.lang.Integer):void");
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232588, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pl.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232588).mutate().getPadding(rect);
            jwb.h(lvb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new k8(getParentActivity(), getResourceProvider()), j0f.o(-1, 8));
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
                    b8 b8Var = new b8(0, getResourceProvider(), parentActivity, z, z2);
                    b8Var.setMinimumWidth(pl.M(200.0f));
                    b8Var.j((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        b8Var.d(getThemedColor(lvb.q7), getThemedColor(lvb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                    b8Var.setOnClickListener(new rf(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            ig1 ig1Var = new ig1(this, this.Y.getContext(), (byte) 0);
            ig1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, j0f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            ig1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            jg1 jg1Var = new jg1(this, ig1Var);
            this.H0 = jg1Var;
            jg1Var.e = true;
            jg1Var.c = (short) 220;
            jg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            ig1Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - ig1Var.getMeasuredWidth()) + rect.left) - pl.M(28.0f);
            if (left < pl.M(6.0f)) {
                left = pl.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - pl.M(6.0f)) - ig1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - pl.M(6.0f)) - ig1Var.getMeasuredWidth();
            }
            if (pl.Q1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = pl.M(48.0f) + ig1Var.getMeasuredHeight();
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
            ig1Var.setMaxHeight(height - i);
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new bg1(this, (byte) 1));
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
        e97 e97Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        kh7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        kh7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            lm6 lm6Var = this.m0;
            if (lm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                e97 e97Var2 = new e97(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (e97Var2.U >= 0) {
                    lm6Var.k(tL_channelAdminLogEvent.id, e97Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            e97 e97Var3 = (e97) arrayList.get(size);
            if (e97Var3 != null && e97Var3.U != 0 && e97Var3.M1() >= 0) {
                this.n0.k(e97Var3.M1(), e97Var3);
            }
            if (e97Var3 != null && (message = e97Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                e97Var = (e97) arrayList.get(i3);
                                if (e97Var.U != 1 && e97Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            e97Var = null;
                            break;
                        }
                    }
                    if (e97Var != null) {
                        e97Var3.C = e97Var;
                    }
                }
                arrayList2.add(e97Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            sw6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new fg1(this, (byte) 1), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        pl.V3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        ug1 ug1Var = this.F;
        if (ug1Var != null) {
            ug1Var.f();
        }
        s7 s7Var = this.O;
        if (s7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            s7Var.setVisibility(i);
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        a1(false);
        kh7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        kh7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            lm6 lm6Var = this.m0;
            if (lm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                e97 e97Var = new e97(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (e97Var.U >= 0 && (((tL_channelAdminLogEvent = e97Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !lm6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, e97Var);
                    lm6Var.k(tL_channelAdminLogEvent2.id, e97Var);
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
        ug1 ug1Var;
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
            tL_channels_getAdminLog.channel = kh7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(kh7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
                }
            }
            g1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new bg1(this, (byte) 3));
            if (z && (ug1Var = this.F) != null) {
                ug1Var.f();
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
        tL_channels_getAdminLog.channel = kh7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(kh7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new bg1(this, (byte) 0));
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
            ld2 ld2Var = null;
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
                        ld2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        ld2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (ld2Var != null) {
                if (ld2Var instanceof ld2) {
                    j = ld2Var.getMessageObject().T;
                } else if (ld2Var instanceof em1) {
                    j = ld2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - ld2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.xj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.wf));
        hashSet.add(Integer.valueOf(lvb.vf));
        hashSet.add(Integer.valueOf(lvb.Gc));
        hashSet.add(Integer.valueOf(lvb.hf));
        hashSet.add(Integer.valueOf(lvb.Ic));
        hashSet.add(Integer.valueOf(lvb.Hc));
        hashSet.add(Integer.valueOf(lvb.kf));
        hashSet.add(Integer.valueOf(lvb.jf));
        hashSet.add(Integer.valueOf(lvb.md));
        hashSet.add(Integer.valueOf(lvb.af));
        hashSet.add(Integer.valueOf(lvb.ld));
        hashSet.add(Integer.valueOf(lvb.Ze));
        hashSet.add(Integer.valueOf(lvb.Hb));
        hashSet.add(Integer.valueOf(lvb.Fc));
        hashSet.add(Integer.valueOf(lvb.Gb));
        hashSet.add(Integer.valueOf(lvb.Ec));
        hashSet.add(Integer.valueOf(lvb.Rb));
        hashSet.add(Integer.valueOf(lvb.Ld));
        hashSet.add(Integer.valueOf(lvb.Be));
        hashSet.add(Integer.valueOf(lvb.Cc));
        hashSet.add(Integer.valueOf(lvb.Ae));
        hashSet.add(Integer.valueOf(lvb.Bc));
        hashSet.add(Integer.valueOf(lvb.ze));
        hashSet.add(Integer.valueOf(lvb.Ac));
        hashSet.add(Integer.valueOf(lvb.ye));
        hashSet.add(Integer.valueOf(lvb.zc));
        hashSet.add(Integer.valueOf(lvb.xe));
        hashSet.add(Integer.valueOf(lvb.yc));
        hashSet.add(Integer.valueOf(lvb.we));
        hashSet.add(Integer.valueOf(lvb.xc));
        hashSet.add(Integer.valueOf(lvb.ve));
        hashSet.add(Integer.valueOf(lvb.wc));
        hashSet.add(Integer.valueOf(lvb.ue));
        hashSet.add(Integer.valueOf(lvb.vc));
        hashSet.add(Integer.valueOf(lvb.te));
        hashSet.add(Integer.valueOf(lvb.uc));
        hashSet.add(Integer.valueOf(lvb.se));
        hashSet.add(Integer.valueOf(lvb.tc));
        hashSet.add(Integer.valueOf(lvb.re));
        hashSet.add(Integer.valueOf(lvb.sc));
        hashSet.add(Integer.valueOf(lvb.qe));
        hashSet.add(Integer.valueOf(lvb.rc));
        hashSet.add(Integer.valueOf(lvb.pe));
        hashSet.add(Integer.valueOf(lvb.qc));
        hashSet.add(Integer.valueOf(lvb.me));
        hashSet.add(Integer.valueOf(lvb.oe));
        hashSet.add(Integer.valueOf(lvb.ne));
        hashSet.add(Integer.valueOf(lvb.le));
        hashSet.add(Integer.valueOf(lvb.mc));
        hashSet.add(Integer.valueOf(lvb.ke));
        hashSet.add(Integer.valueOf(lvb.lc));
        hashSet.add(Integer.valueOf(lvb.je));
        hashSet.add(Integer.valueOf(lvb.kc));
        hashSet.add(Integer.valueOf(lvb.ie));
        hashSet.add(Integer.valueOf(lvb.cc));
        hashSet.add(Integer.valueOf(lvb.ge));
        hashSet.add(Integer.valueOf(lvb.ec));
        hashSet.add(Integer.valueOf(lvb.fe));
        hashSet.add(Integer.valueOf(lvb.jc));
        hashSet.add(Integer.valueOf(lvb.ee));
        hashSet.add(Integer.valueOf(lvb.be));
        hashSet.add(Integer.valueOf(lvb.ic));
        hashSet.add(Integer.valueOf(lvb.ae));
        hashSet.add(Integer.valueOf(lvb.hc));
        hashSet.add(Integer.valueOf(lvb.Zd));
        hashSet.add(Integer.valueOf(lvb.Yd));
        hashSet.add(Integer.valueOf(lvb.Yb));
        hashSet.add(Integer.valueOf(lvb.Ud));
        hashSet.add(Integer.valueOf(lvb.Xb));
        hashSet.add(Integer.valueOf(lvb.Td));
        hashSet.add(Integer.valueOf(lvb.Sd));
        hashSet.add(Integer.valueOf(lvb.Wb));
        hashSet.add(Integer.valueOf(lvb.Rd));
        hashSet.add(Integer.valueOf(lvb.Vb));
        hashSet.add(Integer.valueOf(lvb.Qd));
        hashSet.add(Integer.valueOf(lvb.Ub));
        hashSet.add(Integer.valueOf(lvb.Pd));
        hashSet.add(Integer.valueOf(lvb.Od));
        hashSet.add(Integer.valueOf(lvb.Md));
        hashSet.add(Integer.valueOf(lvb.Id));
        hashSet.add(Integer.valueOf(lvb.Qb));
        hashSet.add(Integer.valueOf(lvb.Hd));
        hashSet.add(Integer.valueOf(lvb.Pb));
        hashSet.add(Integer.valueOf(lvb.Fd));
        hashSet.add(Integer.valueOf(lvb.Ed));
        hashSet.add(Integer.valueOf(lvb.Dd));
        hashSet.add(Integer.valueOf(lvb.Cd));
        hashSet.add(Integer.valueOf(lvb.Ob));
        hashSet.add(Integer.valueOf(lvb.Bd));
        hashSet.add(Integer.valueOf(lvb.Ad));
        hashSet.add(Integer.valueOf(lvb.zd));
        hashSet.add(Integer.valueOf(lvb.xd));
        hashSet.add(Integer.valueOf(lvb.wd));
        hashSet.add(Integer.valueOf(lvb.qa));
        hashSet.add(Integer.valueOf(lvb.r7));
        hashSet.add(Integer.valueOf(lvb.zb));
        hashSet.add(Integer.valueOf(lvb.vd));
        hashSet.add(Integer.valueOf(lvb.ud));
        hashSet.add(Integer.valueOf(lvb.Nb));
        hashSet.add(Integer.valueOf(lvb.Mb));
        hashSet.add(Integer.valueOf(lvb.td));
        hashSet.add(Integer.valueOf(lvb.sd));
        hashSet.add(Integer.valueOf(lvb.rd));
        hashSet.add(Integer.valueOf(lvb.Lb));
        hashSet.add(Integer.valueOf(lvb.Kb));
        hashSet.add(Integer.valueOf(lvb.qd));
        hashSet.add(Integer.valueOf(lvb.pd));
        hashSet.add(Integer.valueOf(lvb.od));
        hashSet.add(Integer.valueOf(lvb.Jb));
        hashSet.add(Integer.valueOf(lvb.Ib));
        hashSet.add(Integer.valueOf(lvb.jd));
        hashSet.add(Integer.valueOf(lvb.Db));
        hashSet.add(Integer.valueOf(lvb.Cb));
        hashSet.add(Integer.valueOf(lvb.Bb));
        hashSet.add(Integer.valueOf(lvb.Ab));
        hashSet.add(Integer.valueOf(lvb.Yc));
        hashSet.add(Integer.valueOf(lvb.Xc));
        hashSet.add(Integer.valueOf(lvb.Wc));
        hashSet.add(Integer.valueOf(lvb.Vc));
        hashSet.add(Integer.valueOf(lvb.dd));
        hashSet.add(Integer.valueOf(lvb.cd));
        hashSet.add(Integer.valueOf(lvb.bd));
        hashSet.add(Integer.valueOf(lvb.ad));
        hashSet.add(Integer.valueOf(lvb.sb));
        hashSet.add(Integer.valueOf(lvb.wb));
        hashSet.add(Integer.valueOf(lvb.vb));
        hashSet.add(Integer.valueOf(lvb.ub));
        hashSet.add(Integer.valueOf(lvb.rb));
        hashSet.add(Integer.valueOf(lvb.tb));
        hashSet.add(Integer.valueOf(lvb.ta));
        hashSet.add(Integer.valueOf(lvb.Uc));
        hashSet.add(Integer.valueOf(lvb.ra));
        hashSet.add(Integer.valueOf(lvb.o8));
        hashSet.add(Integer.valueOf(lvb.n8));
        hashSet.add(Integer.valueOf(lvb.m8));
        hashSet.add(Integer.valueOf(lvb.l8));
        hashSet.add(Integer.valueOf(lvb.k8));
        hashSet.add(Integer.valueOf(lvb.j8));
        hashSet.add(Integer.valueOf(lvb.i8));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.B8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    public final int b1(e97 e97Var) {
        ld2 ld2Var = this.K0;
        if (ld2Var != null) {
            ld2Var.xd = 0;
            ld2Var.yd = null;
        }
        return 0;
    }

    public final void c1(defpackage.e97 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.c1(e97):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new ld2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        lvb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!pl.Q1());
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 20));
        t92 t92Var = new t92(context, null, false, null);
        this.J = t92Var;
        ot1 ot1Var = t92Var.h;
        if (ot1Var != null) {
            ot1Var.setTextSizePx(pl.M(17.5f));
        }
        ot1 ot1Var2 = t92Var.r;
        if (ot1Var2 != null) {
            ot1Var2.setTextSizePx(pl.M(13.5f));
        }
        t92Var.m0 = true;
        this.J.setOccupyStatusBar(!pl.Q1());
        this.actionBar.addView(this.J, 0, j0f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        s7 a = this.actionBar.w().a(0, 2131232510);
        a.N();
        a.I = new p20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        t92 t92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        t92Var2.setTitle(chat.title);
        this.J.setSubtitle(ag6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        ng1 ng1Var = new ng1(this, context);
        this.fragmentView = ng1Var;
        this.Y = ng1Var;
        ng1Var.setOccupyStatusBar(!pl.Q1());
        this.Y.W(lvb.r0());
        a aVar = this.actionBar;
        om0 o = x1e.o(this.resourceProvider);
        jm0 jm0Var = this.c;
        aVar.T(jm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, j0f.e(-1, -2, 17));
        this.I.setOnTouchListener(new q8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new b1a(this.M, this.Y, pl.M(12.0f), lvb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, j0f.t(54, 54, 17, 16, 20, 16, -4));
        xb xbVar = new xb(context, (byte) 14);
        this.M = xbVar;
        xbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        xb xbVar2 = this.M;
        int i2 = lvb.Zc;
        jwb.X(xbVar2, i2, null);
        this.M.setPadding(pl.M(8.0f), pl.M(5.0f), pl.M(8.0f), pl.M(5.0f));
        this.K.addView(this.M, j0f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, j0f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        su suVar = new su((byte) 5, context, this);
        this.w = suVar;
        suVar.setOnItemClickListener(new ng9(this, (byte) 16));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        su suVar2 = this.w;
        ug1 ug1Var = new ug1(this, context);
        this.F = ug1Var;
        suVar2.setAdapter(ug1Var);
        this.w.setClipToPadding(false);
        su suVar3 = this.w;
        int i3 = pl.m;
        int i4 = this.e;
        suVar3.setPadding(0, pl.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, pl.M(60.0f) + i4 + pl.n);
        su suVar4 = this.w;
        og1 og1Var = new og1(this, this.w, this.resourceProvider);
        this.E0 = og1Var;
        suVar4.setItemAnimator(og1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ms msVar = new ms(this);
        this.y = msVar;
        msVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        p07 p07Var = new p07(this.w, this.y);
        this.E = p07Var;
        p07Var.n = new cg1(this);
        p07Var.r = this.M0;
        this.Y.addView(this.w, j0f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        k02 k02Var = new k02(context);
        this.X = k02Var;
        k02Var.setup(this.b);
        this.X.setFadeZoneTop(pl.M(2.0f) + a.getCurrentActionBarHeight() + pl.m);
        this.X.setFadeHeightTop(pl.M(60.0f));
        this.X.setFadeZoneBottom(pl.M(7.0f) + pl.M(44.0f) + pl.M(9.0f) + pl.n);
        this.X.setFadeHeightBottom(pl.M(60.0f));
        this.Y.addView(this.X, j0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, j0f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new b1a(this.r, this.Y, pl.M(18.0f), lvb.f2));
        this.n.addView(this.r, j0f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pl.M(28.0f));
        this.s.setProgressColor(lvb.w0(null, i2, false));
        this.n.addView(this.s, j0f.e(32, 32, 17));
        em1 em1Var = new em1(context);
        this.N = em1Var;
        em1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, j0f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        hvb hvbVar = this.resourceProvider;
        hw1 hw1Var = new hw1(context, hvbVar, x1e.b(hvbVar), jm0Var);
        this.H = hw1Var;
        hw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-pl.n);
        this.H.c(4, true, false);
        hw1 hw1Var2 = this.H;
        hm0 c = hw1Var2.n.c(hw1Var2, null, false);
        c.q(hw1Var2.r);
        xq8.r(c, pl.M(22.0f), 6.0f);
        hw1Var2.w = c;
        this.Y.addView(this.H, j0f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final xg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xg1 xg1Var = this.b;
                switch (b) {
                    case 0:
                        if (xg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(xg1Var, xg1Var.w0, xg1Var.y0, xg1Var.f.megagroup);
                            jbVar.U0(xg1Var.v0);
                            jbVar.X1 = new cg1(xg1Var);
                            xg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                        boolean z = xg1Var.f.megagroup;
                        qd qdVar = alertDialog$Builder.a;
                        if (z) {
                            qdVar.U = pl.U2(ag6.M0(2131750934, null));
                        } else {
                            qdVar.U = pl.U2(ag6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                        qdVar.S = ag6.M0(2131750932, null);
                        xg1Var.showDialog(qdVar);
                        return;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            pl.v1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ly0) rj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(pl.o());
        jwb.X(this.G, lvb.sf, null);
        this.G.setText(ag6.M0(2131745655, null));
        this.G.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, j0f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) {
            public final xg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xg1 xg1Var = this.b;
                switch (b) {
                    case 0:
                        if (xg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(xg1Var, xg1Var.w0, xg1Var.y0, xg1Var.f.megagroup);
                            jbVar.U0(xg1Var.v0);
                            jbVar.X1 = new cg1(xg1Var);
                            xg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                        boolean z = xg1Var.f.megagroup;
                        qd qdVar = alertDialog$Builder.a;
                        if (z) {
                            qdVar.U = pl.U2(ag6.M0(2131750934, null));
                        } else {
                            qdVar.U = pl.U2(ag6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                        qdVar.S = ag6.M0(2131750932, null);
                        xg1Var.showDialog(qdVar);
                        return;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            pl.v1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ly0) rj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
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
        this.Y.addView(this.b0, j0f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232084);
        jwb.s(this.c0, lvb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, j0f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) {
            public final xg1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                xg1 xg1Var = this.b;
                switch (b) {
                    case 0:
                        if (xg1Var.getParentActivity() != null) {
                            jb jbVar = new jb(xg1Var, xg1Var.w0, xg1Var.y0, xg1Var.f.megagroup);
                            jbVar.U0(xg1Var.v0);
                            jbVar.X1 = new cg1(xg1Var);
                            xg1Var.showDialog(jbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg1Var.getParentActivity());
                        boolean z = xg1Var.f.megagroup;
                        qd qdVar = alertDialog$Builder.a;
                        if (z) {
                            qdVar.U = pl.U2(ag6.M0(2131750934, null));
                        } else {
                            qdVar.U = pl.U2(ag6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                        qdVar.S = ag6.M0(2131750932, null);
                        xg1Var.showDialog(qdVar);
                        return;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            pl.v1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ly0) rj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        gta gtaVar = new gta(context);
        this.d0 = gtaVar;
        jwb.W(gtaVar, lvb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(pl.o());
        this.b0.addView(this.d0, j0f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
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
        this.Y.addView(this.x, j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ld2 ld2Var;
        e97 messageObject;
        ld2 ld2Var2;
        e97 messageObject2;
        ld2 ld2Var3;
        e97 messageObject3;
        boolean z;
        if (i == rt7.n4) {
            su suVar = this.w;
            if (suVar != null) {
                suVar.l1();
                return;
            }
            return;
        }
        if (i == rt7.j2) {
            if (((e97) objArr[0]).h4()) {
                MediaController.z().s0(N0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof ld2) {
                            ld2 ld2Var4 = (ld2) childAt;
                            e97 messageObject4 = ld2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.h4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = ld2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(ld2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    e97 e97Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-pl.u) - 100);
                        this.fragmentView.invalidate();
                        if (e97Var != null && e97Var.h4() && (this.W || MediaController.z().I0 != null)) {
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
                    if ((childAt2 instanceof ld2) && (messageObject3 = (ld2Var3 = (ld2) childAt2).getMessageObject()) != null) {
                        if (!e97.R4(messageObject3.k) && !messageObject3.J3()) {
                            if (messageObject3.h4()) {
                                ld2Var3.o0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.H5();
                                    ld2Var3.invalidate();
                                }
                            }
                        } else {
                            ld2Var3.S3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != rt7.h2 && i != rt7.i2) {
            if (i == rt7.g2) {
                Integer num = (Integer) objArr[0];
                su suVar3 = this.w;
                if (suVar3 != null) {
                    int childCount3 = suVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof ld2) && (messageObject2 = (ld2Var2 = (ld2) childAt3).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                            e97 e97Var2 = MediaController.z().v0;
                            if (e97Var2 != null) {
                                messageObject2.b0 = e97Var2.b0;
                                messageObject2.i0 = e97Var2.i0;
                                messageObject2.j0 = e97Var2.j0;
                                ld2Var2.X3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == rt7.E4 && this.fragmentView != null) {
                this.Y.W(lvb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.l1();
            }
        } else {
            su suVar4 = this.w;
            if (suVar4 != null) {
                int childCount4 = suVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt4).getMessageObject()) != null) {
                        if (!e97.R4(messageObject.k) && !messageObject.J3()) {
                            if (messageObject.h4() && !MediaController.z().H(messageObject)) {
                                ld2Var.o0(null, true);
                            }
                        } else {
                            ld2Var.S3(false, true, false);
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
        kh7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        gx5 gx5Var = new gx5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, ne2.T(chat));
        gx5Var.Z1 = new mg1(this);
        gx5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(pl.M(8.0f), pl.M(3.0f), pl.M(8.0f), pl.M(3.0f));
            this.M.setText(pl.U2(ag6.M0(2131747879, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
            boolean z = this.f.megagroup;
            xb xbVar = this.M;
            if (z) {
                SpannableStringBuilder U2 = pl.U2(ag6.M0(2131750969, null));
                f1(U2);
                xbVar.setText(U2);
                return;
            }
            SpannableStringBuilder U22 = pl.U2(ag6.M0(2131750968, null));
            f1(U22);
            xbVar.setText(U22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(pl.M(8.0f), pl.M(3.0f), pl.M(8.0f), pl.M(3.0f));
            this.M.setText(pl.U2(ag6.M0(2131747878, null)));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Ee));
        arrayList.add(new lwb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G8));
        arrayList.add(new lwb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.E8));
        arrayList.add(new lwb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.F8));
        arrayList.add(new lwb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.A8));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Sb));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Nd));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Tb));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Vd));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Zb));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Wd));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.ac));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.nc));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.pc));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.oc));
        arrayList.add(new lwb(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.gf));
        arrayList.add(new lwb(this.w, 131072, new Class[]{rg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (kwb) null, lvb.xf));
        View view = this.r;
        int i = lvb.cd;
        arrayList.add(new lwb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        return arrayList;
    }

    public final void h1() {
        em1 em1Var;
        e97 messageObject;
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
        ld2 ld2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                td2Var.f = y;
                td2Var.h = backgroundSizeY;
            } else if (childAt instanceof ld2) {
                ld2 ld2Var2 = (ld2) childAt;
                int top = ld2Var2.getTop();
                ld2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = ld2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                ld2Var2.E3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - pl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                e97 messageObject2 = ld2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.h4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = ld2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof em1) {
                em1 em1Var2 = (em1) childAt;
                em1Var2.j0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (em1Var2.R()) {
                    em1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof ld2) || (childAt instanceof em1)) {
                        ld2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                og1 og1Var = this.E0;
                if ((og1Var == null || (!og1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof em1) && ((em1) childAt).getMessageObject().l0) {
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
                e97 e97Var = MediaController.z().v0;
                if (e97Var != null && e97Var.h4() && this.W) {
                    MediaController.z().m0(false);
                }
            } else {
                MediaController.z().m0(true);
            }
        }
        if (ld2Var != null) {
            if (ld2Var instanceof ld2) {
                messageObject = ld2Var.getMessageObject();
            } else {
                messageObject = ((em1) ld2Var).getMessageObject();
            }
            this.N.h0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof ld2) && !(view2 instanceof em1)) {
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
                this.N.setTranslationY(((-em1Var.getMeasuredHeight()) << 1) + bottom2);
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
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    e97 messageObject = ld2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            ld2Var.setDrawSelectionBackground(false);
                            ld2Var.m3(false, true);
                            ld2Var.o3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ld2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            fg1 fg1Var = this.J0;
                            if (fg1Var != null) {
                                pl.r(fg1Var);
                            }
                            fg1 fg1Var2 = new fg1(this, (byte) 0);
                            this.J0 = fg1Var2;
                            pl.f3(fg1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            ld2Var.v3(this.x0);
                        } else {
                            ld2Var.v3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        ld2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof em1) {
                    em1 em1Var = (em1) childAt;
                    em1Var.setMessageObject(em1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    em1Var.setSpoilersSuppressed(z2);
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
        rt7.e().b(this, rt7.n4);
        rt7.f(this.currentAccount).b(this, rt7.j2);
        rt7.f(this.currentAccount).b(this, rt7.i2);
        rt7.f(this.currentAccount).b(this, rt7.h2);
        rt7.f(this.currentAccount).b(this, rt7.g2);
        rt7.e().b(this, rt7.E4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = kh7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new bg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new oz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.e().n(this, rt7.n4);
        rt7.f(this.currentAccount).n(this, rt7.j2);
        rt7.f(this.currentAccount).n(this, rt7.i2);
        rt7.f(this.currentAccount).n(this, rt7.h2);
        rt7.f(this.currentAccount).n(this, rt7.g2);
        rt7.e().n(this, rt7.E4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        vg1 vg1Var = this.Y;
        if (vg1Var != null) {
            u3d u3dVar = vg1Var.w;
            if (u3dVar != null) {
                u3dVar.b(false);
            }
            vg1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        bl4 bl4Var = bl4.f;
        if (bl4Var != null && bl4Var.a) {
            bl4 t = bl4.t();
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
        vg1 vg1Var = this.Y;
        if (vg1Var != null) {
            u3d u3dVar = vg1Var.w;
            if (u3dVar != null) {
                u3dVar.b(true);
            }
            vg1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            ug1 ug1Var = this.F;
            if (ug1Var != null) {
                ug1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(lvb.w0(null, lvb.Zc, false));
            }
        } catch (Exception e) {
            ef4.g(e, true);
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

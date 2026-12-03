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
public final class xg1 extends e implements zr7 {
    public static int R0 = 10;
    public static final int[] S0 = {ds7.T, ds7.r, ds7.s, ds7.C, ds7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final lg1 D0;
    public d07 E;
    public og1 E0;
    public ug1 F;
    public final ArrayList F0;
    public TextView G;
    public final zl6 G0;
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
    public k02 X;
    public vg1 Y;
    public s87 Z;
    public final b35 a;
    public TLRPC.ChannelParticipant a0;
    public final im0 b;
    public FrameLayout b0;
    public final im0 c;
    public ImageView c0;
    public final us3 d;
    public tra d0;
    public final int e;
    public gd e0;
    public final TLRPC.Chat f;
    public ux f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final zl6 m0;
    public FrameLayout n;
    public final zl6 n0;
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
    public ru w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public ls y;
    public zl6 y0;
    public final bo z0;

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
        this.m0 = new zl6();
        this.n0 = new zl6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new bo(S0);
        this.A0 = new HashMap();
        this.D0 = new lg1(this);
        this.F0 = new ArrayList();
        this.G0 = new zl6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new wg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        d25 d25Var = this.glassEngine;
        d25Var.a = new cg1(this);
        ?? obj = new Object();
        this.a = obj;
        im0 im0Var = new im0(obj, obj, obj);
        this.b = im0Var;
        im0Var.j = d25Var;
        if (Build.VERSION.SDK_INT >= 31 && lka.f()) {
            us3 us3Var = new us3(false);
            this.d = us3Var;
            this.glassEngine.a(us3Var);
            a35 a35Var = new a35(obj);
            a35Var.d = us3Var;
            a35Var.e = -3;
            a35Var.f = obj;
            if (fc6.e(262144)) {
                a35 a35Var2 = new a35(obj);
                a35Var2.d = us3Var;
                a35Var2.e = -2;
                a35Var2.f = obj;
                im0 im0Var2 = new im0(a35Var2, a35Var2, a35Var2);
                this.c = im0Var2;
                im0Var2.j = this.glassEngine;
                if (fc6.e(262144)) {
                    M2 = ol.M(8.0f);
                } else {
                    M2 = ol.M(48.0f);
                }
                im0Var2.d = M2;
                im0Var2.e = M2;
                im0Var2.k = true;
                this.e = 0;
            } else {
                im0 im0Var3 = new im0(a35Var, a35Var, a35Var);
                this.c = im0Var3;
                im0Var3.j = this.glassEngine;
                if (fc6.e(262144)) {
                    M = ol.M(8.0f);
                } else {
                    M = ol.M(48.0f);
                }
                im0Var3.d = M;
                im0Var3.e = M;
                this.e = ol.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            im0 im0Var4 = new im0(obj, obj, obj);
            this.c = im0Var4;
            im0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static px8 P0(CharSequence charSequence) {
        mo2[] mo2VarArr;
        if (charSequence instanceof Spannable) {
            for (mo2 mo2Var : (mo2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), mo2.class)) {
                if (mo2Var != null) {
                    Drawable drawable = mo2Var.c;
                    if (drawable instanceof px8) {
                        return (px8) drawable;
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

    public static void d1(int i, s87 s87Var) {
        if (s87Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = s87Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = s87Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            s87Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = of6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        s87Var.i5();
    }

    public static int e0(xg1 xg1Var) {
        return xg1Var.currentAccount;
    }

    public static int f0(xg1 xg1Var) {
        return xg1Var.classGuid;
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = ol.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            wl1.j();
            spannableStringBuilder.setSpan(wl1.g(ol.M(8.0f)), t + 1, t + 2, 33);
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

    public final s87 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        s87 s87Var;
        s87 s87Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            s87Var = null;
            if (i < arrayList2.size()) {
                s87Var2 = (s87) arrayList2.get(i);
                if (s87Var2 != null && s87Var2.U == 1 && s87Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                s87Var2 = null;
                break;
            }
        }
        if (s87Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((s87) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ue4.g(e, true);
            }
            s87Var2 = new s87(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        s87Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            s87Var2.J0 = j;
        } else {
            s87Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new w00((byte) 2)).distinct().map(new dg1(this, (byte) 0)).filter(new lh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s87.E5(of6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            px8 P0 = P0(s87Var2.v);
            int i2 = 2131750992;
            if (P0 == null) {
                if (z) {
                    i2 = 2131750993;
                }
                P0 = new px8(of6.M0(i2, null));
                Typeface o = ol.o();
                tn tnVar = P0.a;
                tnVar.x(o);
                tnVar.w(ol.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                tn tnVar2 = P0.a;
                if (z) {
                    i2 = 2131750993;
                }
                tnVar2.t(of6.M0(i2, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), ol.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new mo2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        s87Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            s87Var = (s87) z00.g(1, arrayList);
        }
        if (s87Var != null) {
            long j3 = s87Var.T;
            zl6 zl6Var = this.G0;
            if (!zl6Var.d(j3)) {
                long j4 = s87Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                zl6Var.k(j4, Integer.valueOf(i3));
            }
            s87Var2.m1 = ((Integer) zl6Var.f(s87Var.T)).intValue();
        }
        return s87Var2;
    }

    public final void J0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.J0(android.os.Bundle, long):void");
    }

    public final void K0(s87 s87Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = of6.M0(2131689472, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.j(of6.M0(2131747545, null), null);
        if (s87Var.D == 3) {
            pdVar.U = of6.M0(2131747896, null);
        } else {
            pdVar.U = of6.a0(null, null, 2131747923, s87Var.F0().mime_type);
        }
        showDialog(pdVar);
    }

    public final void L0(boolean z) {
        int abs;
        ls lsVar = this.y;
        if (lsVar != null && !this.k0) {
            int K0 = lsVar.K0();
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
            gd gdVar = new gd((byte) 7, getParentActivity(), this);
            this.e0 = gdVar;
            gdVar.setOutlineProvider(new fj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ux uxVar = new ux(getParentActivity());
            this.f0 = uxVar;
            uxVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, sye.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, sye.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            vg1 vg1Var = this.Y;
            gd gdVar2 = this.e0;
            int i = ol.u;
            vg1Var.addView(gdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        long j;
        s87 s87Var;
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
                s87 s87Var2 = (s87) arrayList4.get(i3);
                if (s87Var2 != null && (tL_channelAdminLogEvent2 = s87Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (s87Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    s87Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    s87Var = (s87) arrayList4.get(i5);
                } else {
                    s87Var = null;
                }
                if (s87Var != null && (tL_channelAdminLogEvent = s87Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(s87Var2);
                } else {
                    arrayList2.add(s87Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = s87Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((s87) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((s87) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        s87 s87Var3 = (s87) z00.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(s87Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            d1(arrayList3.size() - 1, s87Var3);
                            arrayList2.add(s87Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                d1(0, (s87) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = s87Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            s87Var3.M1 = true;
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
                        long j3 = s87Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(I0(j3, s87Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        s87 s87Var4 = (s87) z00.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(I0(s87Var4.T, s87Var4.L1.user_id, arrayList5, true, false));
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
                    this.S.addListener(new z81(this, (byte) 4));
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
        us3 us3Var;
        if (Build.VERSION.SDK_INT >= 31 && (us3Var = this.d) != null) {
            if (a0e.a(i, 4)) {
                n25 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                us3Var.h(e);
            }
            vg1 vg1Var = this.Y;
            Objects.requireNonNull(vg1Var);
            us3Var.e(new js0(vg1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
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
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(ol.M(200.0f));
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
                    a8Var.setMinimumWidth(ol.M(200.0f));
                    a8Var.j((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        a8Var.d(getThemedColor(wtb.q7), getThemedColor(wtb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new qf(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            ig1 ig1Var = new ig1(this, this.Y.getContext(), (byte) 0);
            ig1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            ig1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            jg1 jg1Var = new jg1(this, ig1Var);
            this.H0 = jg1Var;
            jg1Var.e = true;
            jg1Var.c = (short) 220;
            jg1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            ig1Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - ig1Var.getMeasuredWidth()) + rect.left) - ol.M(28.0f);
            if (left < ol.M(6.0f)) {
                left = ol.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - ol.M(6.0f)) - ig1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - ol.M(6.0f)) - ig1Var.getMeasuredWidth();
            }
            if (ol.P1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = ol.M(48.0f) + ig1Var.getMeasuredHeight();
            int R = this.Y.R();
            if (R > ol.M(20.0f)) {
                height += R;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > ol.M(240.0f)) {
                    i += ol.M(240.0f) - M;
                }
                if (i < this.w.getY() + ol.M(24.0f)) {
                    i = (int) (this.w.getY() + ol.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - ol.M(8.0f)) {
                        i = i4 - ol.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = ol.m;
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
            getMessagesController().i4(tL_channels_channelParticipants.users, false);
            getMessagesController().b4(tL_channels_channelParticipants.chats, false);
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
        s87 s87Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        yg7.s1(this.currentAccount).i4(tL_channels_adminLogResults.users, false);
        yg7.s1(this.currentAccount).b4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            zl6 zl6Var = this.m0;
            if (zl6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                s87 s87Var2 = new s87(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (s87Var2.U >= 0) {
                    zl6Var.k(tL_channelAdminLogEvent.id, s87Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            s87 s87Var3 = (s87) arrayList.get(size);
            if (s87Var3 != null && s87Var3.U != 0 && s87Var3.L1() >= 0) {
                this.n0.k(s87Var3.L1(), s87Var3);
            }
            if (s87Var3 != null && (message = s87Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                s87Var = (s87) arrayList.get(i3);
                                if (s87Var.U != 1 && s87Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            s87Var = null;
                            break;
                        }
                    }
                    if (s87Var != null) {
                        s87Var3.C = s87Var;
                    }
                }
                arrayList2.add(s87Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            gw6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new fg1(this, (byte) 1), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        ol.U3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        ug1 ug1Var = this.F;
        if (ug1Var != null) {
            ug1Var.f();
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
        yg7.s1(this.currentAccount).i4(tL_channels_adminLogResults.users, false);
        yg7.s1(this.currentAccount).b4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            zl6 zl6Var = this.m0;
            if (zl6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                s87 s87Var = new s87(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (s87Var.U >= 0 && (((tL_channelAdminLogEvent = s87Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !zl6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, s87Var);
                    zl6Var.k(tL_channelAdminLogEvent2.id, s87Var);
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
                    ol.U3(frameLayout, true, 0.3f, true, true);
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
            tL_channels_getAdminLog.channel = yg7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(yg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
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
        tL_channels_getAdminLog.channel = yg7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(yg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new bg1(this, (byte) 0));
    }

    public final void a1(boolean z) {
        int i;
        long j;
        ru ruVar = this.w;
        if (ruVar != null && this.y != null && ruVar.getChildCount() > 0) {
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

    public final int b1(s87 s87Var) {
        ld2 ld2Var = this.K0;
        if (ld2Var != null) {
            ld2Var.xd = 0;
            ld2Var.yd = null;
        }
        return 0;
    }

    public final void c1(defpackage.s87 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg1.c1(s87):void");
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
        wtb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!ol.P1());
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        t92 t92Var = new t92(context, null, false, null);
        this.J = t92Var;
        ot1 ot1Var = t92Var.h;
        if (ot1Var != null) {
            ot1Var.setTextSizePx(ol.M(17.5f));
        }
        ot1 ot1Var2 = t92Var.r;
        if (ot1Var2 != null) {
            ot1Var2.setTextSizePx(ol.M(13.5f));
        }
        t92Var.m0 = true;
        this.J.setOccupyStatusBar(!ol.P1());
        this.actionBar.addView(this.J, 0, sye.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new o20(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(of6.M0(2131745551, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        t92 t92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        t92Var2.setTitle(chat.title);
        this.J.setSubtitle(of6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        ng1 ng1Var = new ng1(this, context);
        this.fragmentView = ng1Var;
        this.Y = ng1Var;
        ng1Var.setOccupyStatusBar(!ol.P1());
        this.Y.W(wtb.r0());
        a aVar = this.actionBar;
        nm0 o = h0e.o(this.resourceProvider);
        im0 im0Var = this.c;
        aVar.T(im0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, sye.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new tz9(this.M, this.Y, ol.M(12.0f), wtb.f2));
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
        this.M.setPadding(ol.M(8.0f), ol.M(5.0f), ol.M(8.0f), ol.M(5.0f));
        this.K.addView(this.M, sye.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, sye.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ru ruVar = new ru((byte) 5, context, this);
        this.w = ruVar;
        ruVar.setOnItemClickListener(new hf9(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ru ruVar2 = this.w;
        ug1 ug1Var = new ug1(this, context);
        this.F = ug1Var;
        ruVar2.setAdapter(ug1Var);
        this.w.setClipToPadding(false);
        ru ruVar3 = this.w;
        int i3 = ol.m;
        int i4 = this.e;
        ruVar3.setPadding(0, ol.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, ol.M(60.0f) + i4 + ol.n);
        ru ruVar4 = this.w;
        og1 og1Var = new og1(this, this.w, this.resourceProvider);
        this.E0 = og1Var;
        ruVar4.setItemAnimator(og1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ls lsVar = new ls(this);
        this.y = lsVar;
        lsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        d07 d07Var = new d07(this.w, this.y);
        this.E = d07Var;
        d07Var.n = new cg1(this);
        d07Var.r = this.M0;
        this.Y.addView(this.w, sye.c(-1.0f, -1));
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
        this.X.setFadeZoneTop(ol.M(2.0f) + a.getCurrentActionBarHeight() + ol.m);
        this.X.setFadeHeightTop(ol.M(60.0f));
        this.X.setFadeZoneBottom(ol.M(7.0f) + ol.M(44.0f) + ol.M(9.0f) + ol.n);
        this.X.setFadeHeightBottom(ol.M(60.0f));
        this.Y.addView(this.X, sye.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, sye.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new tz9(this.r, this.Y, ol.M(18.0f), wtb.f2));
        this.n.addView(this.r, sye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(ol.M(28.0f));
        this.s.setProgressColor(wtb.w0(null, i2, false));
        this.n.addView(this.s, sye.e(32, 32, 17));
        em1 em1Var = new em1(context);
        this.N = em1Var;
        em1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, sye.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        rtb rtbVar = this.resourceProvider;
        hw1 hw1Var = new hw1(context, rtbVar, h0e.b(rtbVar), im0Var);
        this.H = hw1Var;
        hw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-ol.n);
        this.H.c(4, true, false);
        hw1 hw1Var2 = this.H;
        gm0 c = hw1Var2.n.c(hw1Var2, null, false);
        c.q(hw1Var2.r);
        np8.r(c, ol.M(22.0f), 6.0f);
        hw1Var2.w = c;
        this.Y.addView(this.H, sye.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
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
                        pd pdVar = alertDialog$Builder.a;
                        if (z) {
                            pdVar.U = ol.T2(of6.M0(2131750934, null));
                        } else {
                            pdVar.U = ol.T2(of6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(of6.M0(2131747545, null), null);
                        pdVar.S = of6.M0(2131750932, null);
                        xg1Var.showDialog(pdVar);
                        return;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            ol.u1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ky0) qj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(ol.o());
        uub.X(this.G, wtb.sf, null);
        this.G.setText(of6.M0(2131745698, null));
        this.G.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
        this.H.getContainer().addView(this.G, sye.e(-2, -2, 17));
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
                        pd pdVar = alertDialog$Builder.a;
                        if (z) {
                            pdVar.U = ol.T2(of6.M0(2131750934, null));
                        } else {
                            pdVar.U = ol.T2(of6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(of6.M0(2131747545, null), null);
                        pdVar.S = of6.M0(2131750932, null);
                        xg1Var.showDialog(pdVar);
                        return;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            ol.u1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ky0) qj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, ol.M(3.0f), 0, 0);
        this.Y.addView(this.b0, sye.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232084);
        uub.s(this.c0, wtb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, sye.e(48, 48, 53));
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
                        pd pdVar = alertDialog$Builder.a;
                        if (z) {
                            pdVar.U = ol.T2(of6.M0(2131750934, null));
                        } else {
                            pdVar.U = ol.T2(of6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(of6.M0(2131747545, null), null);
                        pdVar.S = of6.M0(2131750932, null);
                        xg1Var.showDialog(pdVar);
                        return;
                    default:
                        if (xg1Var.getParentActivity() != null) {
                            ol.u1(xg1Var.O.getSearchField());
                            xg1Var.showDialog((ky0) qj.o(xg1Var.getParentActivity(), new ag1(xg1Var, (byte) 0), null).a);
                            return;
                        }
                        return;
                }
            }
        });
        tra traVar = new tra(context);
        this.d0 = traVar;
        uub.W(traVar, wtb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(ol.o());
        this.b0.addView(this.d0, sye.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            ol.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            ol.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        ru ruVar5 = this.w;
        ruVar5.X1 = true;
        ruVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(ol.M(51.0f));
        this.Y.addView(this.x, sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ld2 ld2Var;
        s87 messageObject;
        ld2 ld2Var2;
        s87 messageObject2;
        ld2 ld2Var3;
        s87 messageObject3;
        boolean z;
        if (i == ds7.l4) {
            ru ruVar = this.w;
            if (ruVar != null) {
                ruVar.m1();
                return;
            }
            return;
        }
        if (i == ds7.h2) {
            if (((s87) objArr[0]).g4()) {
                MediaController.y().r0(N0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof ld2) {
                            ld2 ld2Var4 = (ld2) childAt;
                            s87 messageObject4 = ld2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.g4() && MediaController.y().G(messageObject4)) {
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
                    s87 s87Var = MediaController.y().v0;
                    if (!z) {
                        this.e0.setTranslationY((-ol.u) - 100);
                        this.fragmentView.invalidate();
                        if (s87Var != null && s87Var.g4() && (this.W || MediaController.y().I0 != null)) {
                            MediaController.y().l0(false);
                        }
                    } else {
                        MediaController.y().l0(true);
                    }
                }
            }
            ru ruVar2 = this.w;
            if (ruVar2 != null) {
                int childCount2 = ruVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof ld2) && (messageObject3 = (ld2Var3 = (ld2) childAt2).getMessageObject()) != null) {
                        if (!s87.Q4(messageObject3.k) && !messageObject3.I3()) {
                            if (messageObject3.g4()) {
                                ld2Var3.p0(null, false);
                                if (!MediaController.y().G(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.G5();
                                    ld2Var3.invalidate();
                                }
                            }
                        } else {
                            ld2Var3.S3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != ds7.f2 && i != ds7.g2) {
            if (i == ds7.e2) {
                Integer num = (Integer) objArr[0];
                ru ruVar3 = this.w;
                if (ruVar3 != null) {
                    int childCount3 = ruVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof ld2) && (messageObject2 = (ld2Var2 = (ld2) childAt3).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                            s87 s87Var2 = MediaController.y().v0;
                            if (s87Var2 != null) {
                                messageObject2.b0 = s87Var2.b0;
                                messageObject2.i0 = s87Var2.i0;
                                messageObject2.j0 = s87Var2.j0;
                                ld2Var2.X3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == ds7.C4 && this.fragmentView != null) {
                this.Y.W(wtb.r0());
                this.r.invalidate();
                xb xbVar = this.M;
                if (xbVar != null) {
                    xbVar.invalidate();
                }
                this.w.m1();
            }
        } else {
            ru ruVar4 = this.w;
            if (ruVar4 != null) {
                int childCount4 = ruVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt4).getMessageObject()) != null) {
                        if (!s87.Q4(messageObject.k) && !messageObject.I3()) {
                            if (messageObject.g4() && !MediaController.y().G(messageObject)) {
                                ld2Var.p0(null, true);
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
        yg7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        ww5 ww5Var = new ww5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, ne2.T(chat));
        ww5Var.Z1 = new mg1(this);
        ww5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(ol.M(8.0f), ol.M(3.0f), ol.M(8.0f), ol.M(3.0f));
            this.M.setText(ol.T2(of6.M0(2131747919, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
            boolean z = this.f.megagroup;
            xb xbVar = this.M;
            if (z) {
                SpannableStringBuilder T2 = ol.T2(of6.M0(2131750969, null));
                f1(T2);
                xbVar.setText(T2);
                return;
            }
            SpannableStringBuilder T22 = ol.T2(of6.M0(2131750968, null));
            f1(T22);
            xbVar.setText(T22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(ol.M(8.0f), ol.M(3.0f), ol.M(8.0f), ol.M(3.0f));
            this.M.setText(ol.T2(of6.M0(2131747918, null)));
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
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Sb));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Nd));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Tb));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Vd));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Zb));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Wd));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.ac));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.nc));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.pc));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.oc));
        arrayList.add(new wub(this.w, 0, new Class[]{ld2.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.gf));
        arrayList.add(new wub(this.w, 131072, new Class[]{rg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (vub) null, wtb.xf));
        View view = this.r;
        int i = wtb.cd;
        arrayList.add(new wub(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    public final void h1() {
        em1 em1Var;
        s87 messageObject;
        int i;
        ru ruVar = this.w;
        if (ruVar == null) {
            return;
        }
        int childCount = ruVar.getChildCount();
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
                ld2Var2.E3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - ol.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                s87 messageObject2 = ld2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.g4() && MediaController.y().G(messageObject2)) {
                    ImageReceiver photoImage = ld2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof em1) {
                em1 em1Var2 = (em1) childAt;
                em1Var2.k0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (em1Var2.T()) {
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
        gd gdVar = this.e0;
        if (gdVar != null) {
            if (!z2) {
                gdVar.setTranslationY((-ol.u) - 100);
                this.fragmentView.invalidate();
                s87 s87Var = MediaController.y().v0;
                if (s87Var != null && s87Var.g4() && this.W) {
                    MediaController.y().l0(false);
                }
            } else {
                MediaController.y().l0(true);
            }
        }
        if (ld2Var != null) {
            if (ld2Var instanceof ld2) {
                messageObject = ld2Var.getMessageObject();
            } else {
                messageObject = ((em1) ld2Var).getMessageObject();
            }
            this.N.i0(messageObject.k.date, false, true);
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
        ru ruVar = this.w;
        if (ruVar != null) {
            int childCount = ruVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    s87 messageObject = ld2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.B()) {
                            ld2Var.setDrawSelectionBackground(false);
                            ld2Var.m3(false, true);
                            ld2Var.o3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ld2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            fg1 fg1Var = this.J0;
                            if (fg1Var != null) {
                                ol.r(fg1Var);
                            }
                            fg1 fg1Var2 = new fg1(this, (byte) 0);
                            this.J0 = fg1Var2;
                            ol.e3(fg1Var2, 1000L);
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
        ds7.e().b(this, ds7.l4);
        ds7.f(this.currentAccount).b(this, ds7.h2);
        ds7.f(this.currentAccount).b(this, ds7.g2);
        ds7.f(this.currentAccount).b(this, ds7.f2);
        ds7.f(this.currentAccount).b(this, ds7.e2);
        ds7.e().b(this, ds7.C4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = yg7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new bg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new nz((byte) 4));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.e().n(this, ds7.l4);
        ds7.f(this.currentAccount).n(this, ds7.h2);
        ds7.f(this.currentAccount).n(this, ds7.g2);
        ds7.f(this.currentAccount).n(this, ds7.f2);
        ds7.f(this.currentAccount).n(this, ds7.e2);
        ds7.e().n(this, ds7.C4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        vg1 vg1Var = this.Y;
        if (vg1Var != null) {
            d2d d2dVar = vg1Var.w;
            if (d2dVar != null) {
                d2dVar.b(false);
            }
            vg1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        pk4 pk4Var = pk4.f;
        if (pk4Var != null && pk4Var.a) {
            pk4 t = pk4.t();
            if (t.a) {
                int i = ad0.G;
                ((qc0) t.d).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.y().r0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        vg1 vg1Var = this.Y;
        if (vg1Var != null) {
            d2d d2dVar = vg1Var.w;
            if (d2dVar != null) {
                d2dVar.b(true);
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
                radialProgressView.setProgressColor(wtb.w0(null, wtb.Zc, false));
            }
        } catch (Exception e) {
            ue4.g(e, true);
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

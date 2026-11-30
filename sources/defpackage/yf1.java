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
public final class yf1 extends e implements ap7 {
    public static int R0 = 10;
    public static final int[] S0 = {ep7.T, ep7.r, ep7.s, ep7.C, ep7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final mf1 D0;
    public lx6 E;
    public pf1 E0;
    public vf1 F;
    public final ArrayList F0;
    public TextView G;
    public final ej6 G0;
    public iv1 H;
    public kf1 H0;
    public FrameLayout I;
    public int I0;
    public l82 J;
    public gf1 J0;
    public LinearLayout K;
    public ec2 K0;
    public ImageView L;
    public int L0;
    public wb M;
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
    public y57 Z;
    public final p05 a;
    public TLRPC.ChannelParticipant a0;
    public final ll0 b;
    public FrameLayout b0;
    public final ll0 c;
    public ImageView c0;
    public final dr3 d;
    public qoa d0;
    public final int e;
    public yc e0;
    public final TLRPC.Chat f;
    public ix f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final ej6 m0;
    public FrameLayout n;
    public final ej6 n0;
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
    public ej6 y0;
    public final on z0;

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
        this.m0 = new ej6();
        this.n0 = new ej6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new on(S0);
        this.A0 = new HashMap();
        this.D0 = new mf1(this);
        this.F0 = new ArrayList();
        this.G0 = new ej6();
        this.I0 = Integer.MAX_VALUE;
        this.M0 = new xf1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        sz4 sz4Var = this.glassEngine;
        sz4Var.a = new df1(this);
        sz4Var.d = new d05(gl.M(48.0f));
        ?? obj = new Object();
        this.a = obj;
        ll0 ll0Var = new ll0(obj, obj, obj);
        this.b = ll0Var;
        ll0Var.j = this.glassEngine;
        if (Build.VERSION.SDK_INT >= 31 && kha.f()) {
            dr3 dr3Var = new dr3(false);
            this.d = dr3Var;
            this.glassEngine.a(dr3Var);
            o05 o05Var = new o05(obj);
            o05Var.d = dr3Var;
            o05Var.e = -3;
            o05Var.f = obj;
            if (l96.e(262144)) {
                o05 o05Var2 = new o05(obj);
                o05Var2.d = dr3Var;
                o05Var2.e = -2;
                o05Var2.f = obj;
                ll0 ll0Var2 = new ll0(o05Var2, o05Var2, o05Var2);
                this.c = ll0Var2;
                ll0Var2.j = this.glassEngine;
                if (l96.e(262144)) {
                    M2 = gl.M(8.0f);
                } else {
                    M2 = gl.M(48.0f);
                }
                ll0Var2.d = M2;
                ll0Var2.e = M2;
                ll0Var2.k = true;
                this.e = 0;
            } else {
                ll0 ll0Var3 = new ll0(o05Var, o05Var, o05Var);
                this.c = ll0Var3;
                ll0Var3.j = this.glassEngine;
                if (l96.e(262144)) {
                    M = gl.M(8.0f);
                } else {
                    M = gl.M(48.0f);
                }
                ll0Var3.d = M;
                ll0Var3.e = M;
                this.e = gl.M(48.0f);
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

    public static mu8 O0(CharSequence charSequence) {
        fn2[] fn2VarArr;
        if (charSequence instanceof Spannable) {
            for (fn2 fn2Var : (fn2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), fn2.class)) {
                if (fn2Var != null) {
                    Drawable drawable = fn2Var.c;
                    if (drawable instanceof mu8) {
                        return (mu8) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static int a0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int b0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static int c0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static void c1(int i, y57 y57Var) {
        if (y57Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = y57Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = y57Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            y57Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = sc6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        y57Var.h5();
    }

    public static int d0(yf1 yf1Var) {
        return yf1Var.classGuid;
    }

    public static int e0(yf1 yf1Var) {
        return yf1Var.currentAccount;
    }

    public static CharSequence e1(SpannableStringBuilder spannableStringBuilder) {
        int t = gl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            xk1.j();
            spannableStringBuilder.setSpan(xk1.g(gl.M(8.0f)), t + 1, t + 2, 33);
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

    public static int j0(yf1 yf1Var) {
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
        return yf1Var.classGuid;
    }

    public static a u0(yf1 yf1Var) {
        return yf1Var.actionBar;
    }

    public static a w0(yf1 yf1Var) {
        return yf1Var.actionBar;
    }

    public static a x0(yf1 yf1Var) {
        return yf1Var.actionBar;
    }

    public final y57 H0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        y57 y57Var;
        y57 y57Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            y57Var = null;
            if (i < arrayList2.size()) {
                y57Var2 = (y57) arrayList2.get(i);
                if (y57Var2 != null && y57Var2.U == 1 && y57Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                y57Var2 = null;
                break;
            }
        }
        if (y57Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((y57) arrayList.get(0)).k.date;
            } catch (Exception e) {
                yc4.g(e, true);
            }
            y57Var2 = new y57(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        y57Var2.U = 1;
        if (z2 && arrayList.size() > 1) {
            y57Var2.J0 = j;
        } else {
            y57Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new xz((byte) 2)).distinct().map(new ef1(this, (byte) 0)).filter(new dh((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y57.D5(sc6.G(arrayList.size(), str, join), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            mu8 O0 = O0(y57Var2.v);
            int i2 = 2131750992;
            if (O0 == null) {
                if (z) {
                    i2 = 2131750993;
                }
                O0 = new mu8(sc6.M0(i2, null));
                Typeface o = gl.o();
                gn gnVar = O0.a;
                gnVar.x(o);
                gnVar.w(gl.M(10.0f));
                if (O0.c != -1) {
                    O0.c = -1;
                    O0.invalidateSelf();
                }
                O0.a(503316480);
            } else {
                gn gnVar2 = O0.a;
                if (z) {
                    i2 = 2131750993;
                }
                gnVar2.t(sc6.M0(i2, null), false, true);
            }
            O0.setBounds(0, 0, O0.getIntrinsicWidth(), gl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new fn2(0, O0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        y57Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            y57Var = (y57) b00.g(1, arrayList);
        }
        if (y57Var != null) {
            long j3 = y57Var.T;
            ej6 ej6Var = this.G0;
            if (!ej6Var.d(j3)) {
                long j4 = y57Var.T;
                int i3 = R0;
                R0 = i3 + 1;
                ej6Var.k(j4, Integer.valueOf(i3));
            }
            y57Var2.m1 = ((Integer) ej6Var.f(y57Var.T)).intValue();
        }
        return y57Var2;
    }

    public final void I0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.I0(android.os.Bundle, long):void");
    }

    public final void J0(y57 y57Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        if (y57Var.D == 3) {
            hdVar.U = sc6.M0(2131747901, null);
        } else {
            hdVar.U = sc6.a0(null, null, 2131747928, y57Var.F0().mime_type);
        }
        showDialog(hdVar);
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
            yc ycVar = new yc((byte) 7, getParentActivity(), this);
            this.e0 = ycVar;
            ycVar.setOutlineProvider(new xi((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ix ixVar = new ix(getParentActivity());
            this.f0 = ixVar;
            ixVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, que.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, que.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            wf1 wf1Var = this.Y;
            yc ycVar2 = this.e0;
            int i = gl.u;
            wf1Var.addView(ycVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void N0() {
        long j;
        y57 y57Var;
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
                y57 y57Var2 = (y57) arrayList4.get(i3);
                if (y57Var2 != null && (tL_channelAdminLogEvent2 = y57Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (y57Var2.m1 <= 0) {
                    int i4 = R0;
                    R0 = i4 + 1;
                    y57Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    y57Var = (y57) arrayList4.get(i5);
                } else {
                    y57Var = null;
                }
                if (y57Var != null && (tL_channelAdminLogEvent = y57Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(y57Var2);
                } else {
                    arrayList2.add(y57Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = y57Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((y57) arrayList3.get(size2)).U == 1; size2--) {
                        arrayList5.add((y57) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        y57 y57Var3 = (y57) b00.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.x0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(y57Var3.T);
                        HashSet hashSet = this.r0;
                        if (!hashSet.contains(valueOf) && z2) {
                            c1(arrayList3.size() - 1, y57Var3);
                            arrayList2.add(y57Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                c1(0, (y57) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = y57Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            y57Var3.M1 = true;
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
                        long j3 = y57Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(H0(j3, y57Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        y57 y57Var4 = (y57) b00.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(H0(y57Var4.T, y57Var4.L1.user_id, arrayList5, true, false));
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
        dr3 dr3Var;
        if (Build.VERSION.SDK_INT >= 31 && (dr3Var = this.d) != null) {
            if (svd.a(i, 4)) {
                c05 e = this.glassEngine.e();
                e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
                dr3Var.h(e);
            }
            wf1 wf1Var = this.Y;
            Objects.requireNonNull(wf1Var);
            dr3Var.e(new mr0(wf1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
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
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(gl.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232583).mutate().getPadding(rect);
            nrb.h(pqb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), que.o(-1, 8));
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
                    a8Var.setMinimumWidth(gl.M(200.0f));
                    a8Var.j((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        a8Var.d(getThemedColor(pqb.q7), getThemedColor(pqb.p7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8Var.setOnClickListener(new hf(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            jf1 jf1Var = new jf1(this, this.Y.getContext(), (byte) 0);
            jf1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, que.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            jf1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            kf1 kf1Var = new kf1(this, jf1Var);
            this.H0 = kf1Var;
            kf1Var.e = true;
            kf1Var.c = (short) 220;
            kf1Var.setOutsideTouchable(true);
            this.H0.setClippingEnabled(true);
            this.H0.setAnimationStyle(2131755192);
            this.H0.setFocusable(true);
            jf1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
            this.H0.setInputMethodMode(2);
            this.H0.setSoftInputMode(48);
            this.H0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - jf1Var.getMeasuredWidth()) + rect.left) - gl.M(28.0f);
            if (left < gl.M(6.0f)) {
                left = gl.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - gl.M(6.0f)) - jf1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - gl.M(6.0f)) - jf1Var.getMeasuredWidth();
            }
            if (gl.P1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.Y.getHeight();
            int M = gl.M(48.0f) + jf1Var.getMeasuredHeight();
            int Q = this.Y.Q();
            if (Q > gl.M(20.0f)) {
                height += Q;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > gl.M(240.0f)) {
                    i += gl.M(240.0f) - M;
                }
                if (i < this.w.getY() + gl.M(24.0f)) {
                    i = (int) (this.w.getY() + gl.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - gl.M(8.0f)) {
                        i = i4 - gl.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = gl.m;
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
            if (dialog instanceof ib) {
                ((ib) dialog).a1(this.v0);
            }
        }
    }

    public final void U0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        y57 y57Var;
        int i = 0;
        this.E0.N = false;
        Z0(false);
        ce7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ce7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            ej6 ej6Var = this.m0;
            if (ej6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                y57 y57Var2 = new y57(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (y57Var2.U >= 0) {
                    ej6Var.k(tL_channelAdminLogEvent.id, y57Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            y57 y57Var3 = (y57) arrayList.get(size);
            if (y57Var3 != null && y57Var3.U != 0 && y57Var3.L1() >= 0) {
                this.n0.k(y57Var3.L1(), y57Var3);
            }
            if (y57Var3 != null && (message = y57Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                y57Var = (y57) arrayList.get(i3);
                                if (y57Var.U != 1 && y57Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            y57Var = null;
                            break;
                        }
                    }
                    if (y57Var != null) {
                        y57Var3.C = y57Var;
                    }
                }
                arrayList2.add(y57Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            ot6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new gf1(this, (byte) 1), getClassGuid(), null);
        }
        N0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        gl.U3(this.n, false, 0.3f, true, true);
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
        ce7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        ce7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            ej6 ej6Var = this.m0;
            if (ej6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                y57 y57Var = new y57(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (y57Var.U >= 0 && (((tL_channelAdminLogEvent = y57Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !ej6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, y57Var);
                    ej6Var.k(tL_channelAdminLogEvent2.id, y57Var);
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
                    gl.U3(frameLayout, true, 0.3f, true, true);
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
            tL_channels_getAdminLog.channel = ce7.i1(this.f);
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
                    tL_channels_getAdminLog.admins.add(ce7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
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
        tL_channels_getAdminLog.channel = ce7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(ce7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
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
            ec2 ec2Var = null;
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
                        ec2Var = childAt;
                        i2 = S;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        ec2Var = childAt;
                        i2 = S;
                    }
                }
            }
            if (ec2Var != null) {
                if (ec2Var instanceof ec2) {
                    j = ec2Var.getMessageObject().T;
                } else if (ec2Var instanceof fl1) {
                    j = ec2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.N0 = j;
                this.O0 = i2;
                this.P0 = (this.w.getMeasuredHeight() - ec2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    public final int a1(y57 y57Var) {
        ec2 ec2Var = this.K0;
        if (ec2Var != null) {
            ec2Var.ud = 0;
            ec2Var.vd = null;
        }
        return 0;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.wf));
        hashSet.add(Integer.valueOf(pqb.vf));
        hashSet.add(Integer.valueOf(pqb.Gc));
        hashSet.add(Integer.valueOf(pqb.hf));
        hashSet.add(Integer.valueOf(pqb.Ic));
        hashSet.add(Integer.valueOf(pqb.Hc));
        hashSet.add(Integer.valueOf(pqb.kf));
        hashSet.add(Integer.valueOf(pqb.jf));
        hashSet.add(Integer.valueOf(pqb.md));
        hashSet.add(Integer.valueOf(pqb.af));
        hashSet.add(Integer.valueOf(pqb.ld));
        hashSet.add(Integer.valueOf(pqb.Ze));
        hashSet.add(Integer.valueOf(pqb.Hb));
        hashSet.add(Integer.valueOf(pqb.Fc));
        hashSet.add(Integer.valueOf(pqb.Gb));
        hashSet.add(Integer.valueOf(pqb.Ec));
        hashSet.add(Integer.valueOf(pqb.Rb));
        hashSet.add(Integer.valueOf(pqb.Ld));
        hashSet.add(Integer.valueOf(pqb.Be));
        hashSet.add(Integer.valueOf(pqb.Cc));
        hashSet.add(Integer.valueOf(pqb.Ae));
        hashSet.add(Integer.valueOf(pqb.Bc));
        hashSet.add(Integer.valueOf(pqb.ze));
        hashSet.add(Integer.valueOf(pqb.Ac));
        hashSet.add(Integer.valueOf(pqb.ye));
        hashSet.add(Integer.valueOf(pqb.zc));
        hashSet.add(Integer.valueOf(pqb.xe));
        hashSet.add(Integer.valueOf(pqb.yc));
        hashSet.add(Integer.valueOf(pqb.we));
        hashSet.add(Integer.valueOf(pqb.xc));
        hashSet.add(Integer.valueOf(pqb.ve));
        hashSet.add(Integer.valueOf(pqb.wc));
        hashSet.add(Integer.valueOf(pqb.ue));
        hashSet.add(Integer.valueOf(pqb.vc));
        hashSet.add(Integer.valueOf(pqb.te));
        hashSet.add(Integer.valueOf(pqb.uc));
        hashSet.add(Integer.valueOf(pqb.se));
        hashSet.add(Integer.valueOf(pqb.tc));
        hashSet.add(Integer.valueOf(pqb.re));
        hashSet.add(Integer.valueOf(pqb.sc));
        hashSet.add(Integer.valueOf(pqb.qe));
        hashSet.add(Integer.valueOf(pqb.rc));
        hashSet.add(Integer.valueOf(pqb.pe));
        hashSet.add(Integer.valueOf(pqb.qc));
        hashSet.add(Integer.valueOf(pqb.me));
        hashSet.add(Integer.valueOf(pqb.oe));
        hashSet.add(Integer.valueOf(pqb.ne));
        hashSet.add(Integer.valueOf(pqb.le));
        hashSet.add(Integer.valueOf(pqb.mc));
        hashSet.add(Integer.valueOf(pqb.ke));
        hashSet.add(Integer.valueOf(pqb.lc));
        hashSet.add(Integer.valueOf(pqb.je));
        hashSet.add(Integer.valueOf(pqb.kc));
        hashSet.add(Integer.valueOf(pqb.ie));
        hashSet.add(Integer.valueOf(pqb.cc));
        hashSet.add(Integer.valueOf(pqb.ge));
        hashSet.add(Integer.valueOf(pqb.ec));
        hashSet.add(Integer.valueOf(pqb.fe));
        hashSet.add(Integer.valueOf(pqb.jc));
        hashSet.add(Integer.valueOf(pqb.ee));
        hashSet.add(Integer.valueOf(pqb.be));
        hashSet.add(Integer.valueOf(pqb.ic));
        hashSet.add(Integer.valueOf(pqb.ae));
        hashSet.add(Integer.valueOf(pqb.hc));
        hashSet.add(Integer.valueOf(pqb.Zd));
        hashSet.add(Integer.valueOf(pqb.Yd));
        hashSet.add(Integer.valueOf(pqb.Yb));
        hashSet.add(Integer.valueOf(pqb.Ud));
        hashSet.add(Integer.valueOf(pqb.Xb));
        hashSet.add(Integer.valueOf(pqb.Td));
        hashSet.add(Integer.valueOf(pqb.Sd));
        hashSet.add(Integer.valueOf(pqb.Wb));
        hashSet.add(Integer.valueOf(pqb.Rd));
        hashSet.add(Integer.valueOf(pqb.Vb));
        hashSet.add(Integer.valueOf(pqb.Qd));
        hashSet.add(Integer.valueOf(pqb.Ub));
        hashSet.add(Integer.valueOf(pqb.Pd));
        hashSet.add(Integer.valueOf(pqb.Od));
        hashSet.add(Integer.valueOf(pqb.Md));
        hashSet.add(Integer.valueOf(pqb.Id));
        hashSet.add(Integer.valueOf(pqb.Qb));
        hashSet.add(Integer.valueOf(pqb.Hd));
        hashSet.add(Integer.valueOf(pqb.Pb));
        hashSet.add(Integer.valueOf(pqb.Fd));
        hashSet.add(Integer.valueOf(pqb.Ed));
        hashSet.add(Integer.valueOf(pqb.Dd));
        hashSet.add(Integer.valueOf(pqb.Cd));
        hashSet.add(Integer.valueOf(pqb.Ob));
        hashSet.add(Integer.valueOf(pqb.Bd));
        hashSet.add(Integer.valueOf(pqb.Ad));
        hashSet.add(Integer.valueOf(pqb.zd));
        hashSet.add(Integer.valueOf(pqb.xd));
        hashSet.add(Integer.valueOf(pqb.wd));
        hashSet.add(Integer.valueOf(pqb.qa));
        hashSet.add(Integer.valueOf(pqb.r7));
        hashSet.add(Integer.valueOf(pqb.zb));
        hashSet.add(Integer.valueOf(pqb.vd));
        hashSet.add(Integer.valueOf(pqb.ud));
        hashSet.add(Integer.valueOf(pqb.Nb));
        hashSet.add(Integer.valueOf(pqb.Mb));
        hashSet.add(Integer.valueOf(pqb.td));
        hashSet.add(Integer.valueOf(pqb.sd));
        hashSet.add(Integer.valueOf(pqb.rd));
        hashSet.add(Integer.valueOf(pqb.Lb));
        hashSet.add(Integer.valueOf(pqb.Kb));
        hashSet.add(Integer.valueOf(pqb.qd));
        hashSet.add(Integer.valueOf(pqb.pd));
        hashSet.add(Integer.valueOf(pqb.od));
        hashSet.add(Integer.valueOf(pqb.Jb));
        hashSet.add(Integer.valueOf(pqb.Ib));
        hashSet.add(Integer.valueOf(pqb.jd));
        hashSet.add(Integer.valueOf(pqb.Db));
        hashSet.add(Integer.valueOf(pqb.Cb));
        hashSet.add(Integer.valueOf(pqb.Bb));
        hashSet.add(Integer.valueOf(pqb.Ab));
        hashSet.add(Integer.valueOf(pqb.Yc));
        hashSet.add(Integer.valueOf(pqb.Xc));
        hashSet.add(Integer.valueOf(pqb.Wc));
        hashSet.add(Integer.valueOf(pqb.Vc));
        hashSet.add(Integer.valueOf(pqb.dd));
        hashSet.add(Integer.valueOf(pqb.cd));
        hashSet.add(Integer.valueOf(pqb.bd));
        hashSet.add(Integer.valueOf(pqb.ad));
        hashSet.add(Integer.valueOf(pqb.sb));
        hashSet.add(Integer.valueOf(pqb.wb));
        hashSet.add(Integer.valueOf(pqb.vb));
        hashSet.add(Integer.valueOf(pqb.ub));
        hashSet.add(Integer.valueOf(pqb.rb));
        hashSet.add(Integer.valueOf(pqb.tb));
        hashSet.add(Integer.valueOf(pqb.ta));
        hashSet.add(Integer.valueOf(pqb.Uc));
        hashSet.add(Integer.valueOf(pqb.ra));
        hashSet.add(Integer.valueOf(pqb.o8));
        hashSet.add(Integer.valueOf(pqb.n8));
        hashSet.add(Integer.valueOf(pqb.m8));
        hashSet.add(Integer.valueOf(pqb.l8));
        hashSet.add(Integer.valueOf(pqb.k8));
        hashSet.add(Integer.valueOf(pqb.j8));
        hashSet.add(Integer.valueOf(pqb.i8));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.B8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b1(defpackage.y57 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.b1(y57):void");
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new ec2(context, this.currentAccount));
            }
        }
        this.V = false;
        this.hasOwnBackground = true;
        pqb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!gl.P1());
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        l82 l82Var = new l82(context, null, false, null);
        this.J = l82Var;
        ps1 ps1Var = l82Var.h;
        if (ps1Var != null) {
            ps1Var.setTextSizePx(gl.M(17.5f));
        }
        ps1 ps1Var2 = l82Var.r;
        if (ps1Var2 != null) {
            ps1Var2.setTextSizePx(gl.M(13.5f));
        }
        l82Var.m0 = true;
        this.J.setOccupyStatusBar(!gl.P1());
        this.actionBar.addView(this.J, 0, que.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.u().a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 1);
        this.O = a;
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        l82 l82Var2 = this.J;
        TLRPC.Chat chat = this.f;
        l82Var2.setTitle(chat.title);
        this.J.setSubtitle(sc6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        of1 of1Var = new of1(this, context);
        this.fragmentView = of1Var;
        this.Y = of1Var;
        of1Var.setOccupyStatusBar(!gl.P1());
        this.Y.U(pqb.r0());
        a aVar = this.actionBar;
        ql0 o = awd.o(this.resourceProvider);
        ll0 ll0Var = this.c;
        aVar.P(ll0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, que.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new uw9(this.M, this.Y, gl.M(12.0f), pqb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(2131231618);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, que.t(54, 54, 17, 16, 20, 16, -4));
        wb wbVar = new wb(context, (byte) 14);
        this.M = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        wb wbVar2 = this.M;
        int i2 = pqb.Zc;
        nrb.X(wbVar2, i2, null);
        this.M.setPadding(gl.M(8.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        this.K.addView(this.M, que.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, que.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        fu fuVar = new fu((byte) 5, context, this);
        this.w = fuVar;
        fuVar.setOnItemClickListener(new wj6(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        fu fuVar2 = this.w;
        vf1 vf1Var = new vf1(this, context);
        this.F = vf1Var;
        fuVar2.setAdapter(vf1Var);
        this.w.setClipToPadding(false);
        fu fuVar3 = this.w;
        int i3 = gl.m;
        int i4 = this.e;
        fuVar3.setPadding(0, gl.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, gl.M(60.0f) + i4 + gl.n);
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
        lx6 lx6Var = new lx6(this.w, this.y);
        this.E = lx6Var;
        lx6Var.n = new df1(this);
        lx6Var.r = this.M0;
        this.Y.addView(this.w, que.c(-1.0f, -1));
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
        this.X.setFadeZoneTop(gl.M(2.0f) + a.getCurrentActionBarHeight() + gl.m);
        this.X.setFadeHeightTop(gl.M(60.0f));
        this.X.setFadeZoneBottom(gl.M(7.0f) + gl.M(44.0f) + gl.M(9.0f) + gl.n);
        this.X.setFadeHeightBottom(gl.M(60.0f));
        this.Y.addView(this.X, que.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, que.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new uw9(this.r, this.Y, gl.M(18.0f), pqb.f2));
        this.n.addView(this.r, que.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        this.s.setProgressColor(pqb.w0(null, i2, false));
        this.n.addView(this.s, que.e(32, 32, 17));
        fl1 fl1Var = new fl1(context);
        this.N = fl1Var;
        fl1Var.setAlpha(0.0f);
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, que.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        kqb kqbVar = this.resourceProvider;
        iv1 iv1Var = new iv1(context, kqbVar, awd.b(kqbVar), ll0Var);
        this.H = iv1Var;
        iv1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-gl.n);
        this.H.c(4, true, false);
        iv1 iv1Var2 = this.H;
        jl0 c = iv1Var2.n.c(iv1Var2, null, false);
        c.q(iv1Var2.r);
        km8.r(c, gl.M(22.0f), 6.0f);
        iv1Var2.w = c;
        this.Y.addView(this.H, que.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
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
                            ib ibVar = new ib(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            ibVar.a1(yf1Var.v0);
                            ibVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(ibVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(sc6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(sc6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.S = sc6.M0(2131750932, null);
                        yf1Var.showDialog(hdVar);
                        return;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            gl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) ij.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(gl.o());
        nrb.X(this.G, pqb.sf, null);
        this.G.setText(sc6.M0(2131745703, null));
        this.G.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, que.e(-2, -2, 17));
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
                            ib ibVar = new ib(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            ibVar.a1(yf1Var.v0);
                            ibVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(ibVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(sc6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(sc6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.S = sc6.M0(2131750932, null);
                        yf1Var.showDialog(hdVar);
                        return;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            gl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) ij.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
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
        this.b0.setPadding(0, gl.M(3.0f), 0, 0);
        this.Y.addView(this.b0, que.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(2131232084);
        nrb.s(this.c0, pqb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, que.e(48, 48, 53));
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
                            ib ibVar = new ib(yf1Var, yf1Var.w0, yf1Var.y0, yf1Var.f.megagroup);
                            ibVar.a1(yf1Var.v0);
                            ibVar.b2 = new df1(yf1Var);
                            yf1Var.showDialog(ibVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yf1Var.getParentActivity());
                        boolean z = yf1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(sc6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(sc6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.S = sc6.M0(2131750932, null);
                        yf1Var.showDialog(hdVar);
                        return;
                    default:
                        if (yf1Var.getParentActivity() != null) {
                            gl.u1(yf1Var.O.getSearchField());
                            yf1Var.showDialog((nx0) ij.o(yf1Var.getParentActivity(), new bf1(yf1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        qoa qoaVar = new qoa(context);
        this.d0 = qoaVar;
        nrb.W(qoaVar, pqb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(gl.o());
        this.b0.addView(this.d0, que.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            gl.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            gl.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        fu fuVar5 = this.w;
        fuVar5.X1 = true;
        fuVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(gl.M(51.0f));
        this.Y.addView(this.x, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        f1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ce7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        bu5 bu5Var = new bu5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, fd2.T(chat));
        bu5Var.d2 = new nf1(this);
        bu5Var.show();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ec2 ec2Var;
        y57 messageObject;
        ec2 ec2Var2;
        y57 messageObject2;
        ec2 ec2Var3;
        y57 messageObject3;
        boolean z;
        if (i == ep7.l4) {
            fu fuVar = this.w;
            if (fuVar != null) {
                fuVar.k1();
                return;
            }
            return;
        }
        if (i == ep7.h2) {
            if (((y57) objArr[0]).g4()) {
                MediaController.z().t0(M0(true), this.f0, this.e0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof ec2) {
                            ec2 ec2Var4 = (ec2) childAt;
                            y57 messageObject4 = ec2Var4.getMessageObject();
                            if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                                ImageReceiver photoImage = ec2Var4.getPhotoImage();
                                this.e0.setTranslationX(photoImage.L0);
                                this.e0.setTranslationY(ec2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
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
                    y57 y57Var = MediaController.z().v0;
                    if (!z) {
                        this.e0.setTranslationY((-gl.u) - 100);
                        this.fragmentView.invalidate();
                        if (y57Var != null && y57Var.g4() && (this.W || MediaController.z().I0 != null)) {
                            MediaController.z().n0(false);
                        }
                    } else {
                        MediaController.z().n0(true);
                    }
                }
            }
            fu fuVar2 = this.w;
            if (fuVar2 != null) {
                int childCount2 = fuVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof ec2) && (messageObject3 = (ec2Var3 = (ec2) childAt2).getMessageObject()) != null) {
                        if (!y57.Q4(messageObject3.k) && !messageObject3.I3()) {
                            if (messageObject3.g4()) {
                                ec2Var3.o0(null, false);
                                if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.F5();
                                    ec2Var3.invalidate();
                                }
                            }
                        } else {
                            ec2Var3.R3(false, true, false);
                        }
                    }
                }
            }
        } else if (i != ep7.f2 && i != ep7.g2) {
            if (i == ep7.e2) {
                Integer num = (Integer) objArr[0];
                fu fuVar3 = this.w;
                if (fuVar3 != null) {
                    int childCount3 = fuVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof ec2) && (messageObject2 = (ec2Var2 = (ec2) childAt3).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                            y57 y57Var2 = MediaController.z().v0;
                            if (y57Var2 != null) {
                                messageObject2.b0 = y57Var2.b0;
                                messageObject2.i0 = y57Var2.i0;
                                messageObject2.j0 = y57Var2.j0;
                                ec2Var2.W3();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == ep7.C4 && this.fragmentView != null) {
                this.Y.U(pqb.r0());
                this.r.invalidate();
                wb wbVar = this.M;
                if (wbVar != null) {
                    wbVar.invalidate();
                }
                this.w.k1();
            }
        } else {
            fu fuVar4 = this.w;
            if (fuVar4 != null) {
                int childCount4 = fuVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof ec2) && (messageObject = (ec2Var = (ec2) childAt4).getMessageObject()) != null) {
                        if (!y57.Q4(messageObject.k) && !messageObject.I3()) {
                            if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                ec2Var.o0(null, true);
                            }
                        } else {
                            ec2Var.R3(false, true, false);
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
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(sc6.M0(2131747924, null)));
        } else if (this.y0 == null && this.w0 == null) {
            this.L.setVisibility(0);
            this.M.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
            boolean z = this.f.megagroup;
            wb wbVar = this.M;
            if (z) {
                SpannableStringBuilder T2 = gl.T2(sc6.M0(2131750969, null));
                e1(T2);
                wbVar.setText(T2);
                return;
            }
            SpannableStringBuilder T22 = gl.T2(sc6.M0(2131750968, null));
            e1(T22);
            wbVar.setText(T22);
        } else {
            this.L.setVisibility(8);
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(sc6.M0(2131747923, null)));
        }
    }

    public final void g1() {
        fl1 fl1Var;
        y57 messageObject;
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
        ec2 ec2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof mc2) {
                mc2 mc2Var = (mc2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                mc2Var.f = y;
                mc2Var.h = backgroundSizeY;
            } else if (childAt instanceof ec2) {
                ec2 ec2Var2 = (ec2) childAt;
                int top = ec2Var2.getTop();
                ec2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = ec2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                ec2Var2.D3(i, measuredHeight2 - i, (this.Y.getHeightWithKeyboard() - gl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                y57 messageObject2 = ec2Var2.getMessageObject();
                if (this.e0 != null && messageObject2.g4() && MediaController.z().H(messageObject2)) {
                    ImageReceiver photoImage = ec2Var2.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof fl1) {
                fl1 fl1Var2 = (fl1) childAt;
                fl1Var2.j0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (fl1Var2.S()) {
                    fl1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof ec2) || (childAt instanceof fl1)) {
                        ec2Var = childAt;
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
        yc ycVar = this.e0;
        if (ycVar != null) {
            if (!z2) {
                ycVar.setTranslationY((-gl.u) - 100);
                this.fragmentView.invalidate();
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null && y57Var.g4() && this.W) {
                    MediaController.z().n0(false);
                }
            } else {
                MediaController.z().n0(true);
            }
        }
        if (ec2Var != null) {
            if (ec2Var instanceof ec2) {
                messageObject = ec2Var.getMessageObject();
            } else {
                messageObject = ((fl1) ec2Var).getMessageObject();
            }
            this.N.h0(messageObject.k.date, false, true);
        }
        this.Q = false;
        if (!(view2 instanceof ec2) && !(view2 instanceof fl1)) {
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
        arrayList.add(new prb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Ee));
        arrayList.add(new prb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G8));
        arrayList.add(new prb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.E8));
        arrayList.add(new prb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.F8));
        arrayList.add(new prb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.A8));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Sb));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Nd));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Tb));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Vd));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Zb));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Wd));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.ac));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.nc));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.pc));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.oc));
        arrayList.add(new prb(this.w, 0, new Class[]{ec2.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.gf));
        arrayList.add(new prb(this.w, 131072, new Class[]{kf2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (orb) null, pqb.xf));
        View view = this.r;
        int i = pqb.cd;
        arrayList.add(new prb(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.M, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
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
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    y57 messageObject = ec2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.z()) {
                            ec2Var.setDrawSelectionBackground(false);
                            ec2Var.m3(false, true);
                            ec2Var.o3(false, false, true);
                        }
                        if (this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ec2Var.setHighlighted(z);
                        if (this.I0 != Integer.MAX_VALUE) {
                            gf1 gf1Var = this.J0;
                            if (gf1Var != null) {
                                gl.r(gf1Var);
                            }
                            gf1 gf1Var2 = new gf1(this, (byte) 0);
                            this.J0 = gf1Var2;
                            gl.e3(gf1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.x0)) {
                            ec2Var.v3(this.x0);
                        } else {
                            ec2Var.v3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        ec2Var.setSpoilersSuppressed(z2);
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
        ep7.e().b(this, ep7.l4);
        ep7.f(this.currentAccount).b(this, ep7.h2);
        ep7.f(this.currentAccount).b(this, ep7.g2);
        ep7.f(this.currentAccount).b(this, ep7.f2);
        ep7.f(this.currentAccount).b(this, ep7.e2);
        ep7.e().b(this, ep7.C4);
        W0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ce7.i1(this.f);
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
        ep7.e().n(this, ep7.l4);
        ep7.f(this.currentAccount).n(this, ep7.h2);
        ep7.f(this.currentAccount).n(this, ep7.g2);
        ep7.f(this.currentAccount).n(this, ep7.f2);
        ep7.f(this.currentAccount).n(this, ep7.e2);
        ep7.e().n(this, ep7.C4);
        this.z0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            kyc kycVar = wf1Var.w;
            if (kycVar != null) {
                kycVar.b(false);
            }
            wf1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        si4 si4Var = si4.f;
        if (si4Var != null && si4Var.a) {
            si4 r = si4.r();
            if (r.a) {
                int i = dc0.G;
                ((tb0) r.d).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.z().t0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        wf1 wf1Var = this.Y;
        if (wf1Var != null) {
            kyc kycVar = wf1Var.w;
            if (kycVar != null) {
                kycVar.b(true);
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
                radialProgressView.setProgressColor(pqb.w0(null, pqb.Zc, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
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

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
import org.telegram.tlgen.TLMethod_channels_getAdminLog;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class yi1 extends e implements r28 {
    public static int U0 = 10;
    public static final int[] V0 = {v28.V, v28.r, v28.s, v28.C, v28.I0};
    public String A0;
    public jv6 B0;
    public final rp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final ni1 G0;
    public c97 H;
    public qi1 H0;
    public vi1 I;
    public final ArrayList I0;
    public TextView J;
    public final jv6 J0;
    public dy1 K;
    public li1 K0;
    public FrameLayout L;
    public int L0;
    public cc2 M;
    public hi1 M0;
    public LinearLayout N;
    public dg2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final xi1 P0;
    public do1 Q;
    public long Q0;
    public t7 R;
    public int R0;
    public long S;
    public int S0;
    public boolean T;
    public final RectF T0;
    public boolean U;
    public AnimatorSet V;
    public boolean W;
    public final int[] X;
    public boolean Y;
    public boolean Z;
    public final kb5 a;
    public n22 a0;
    public final jo0 b;
    public wi1 b0;
    public final jo0 c;
    public qh7 c0;
    public final ox3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public q4b g0;
    public final ArrayList h;
    public me h0;
    public iz i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final jv6 p0;
    public final jv6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public ew w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public au y;
    public ArrayList y0;
    public TLRPC.TL_channelAdminLogEventsFilter z0;

    public yi1(TLRPC.Chat chat) {
        super(null);
        int M;
        int M2;
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new jv6();
        this.q0 = new jv6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new rp(V0);
        this.D0 = new HashMap();
        this.G0 = new ni1(this);
        this.I0 = new ArrayList();
        this.J0 = new jv6();
        this.L0 = Integer.MAX_VALUE;
        this.P0 = new xi1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        ia5 ia5Var = this.glassEngine;
        ia5Var.a = new ei1(this);
        ?? obj = new Object();
        this.a = obj;
        jo0 jo0Var = new jo0(obj, obj, obj);
        this.b = jo0Var;
        jo0Var.j = ia5Var;
        if (Build.VERSION.SDK_INT >= 31 && xwa.f()) {
            ox3 ox3Var = new ox3(false);
            this.d = ox3Var;
            this.glassEngine.a(ox3Var);
            jb5 jb5Var = new jb5(obj);
            jb5Var.d = ox3Var;
            jb5Var.e = -3;
            jb5Var.f = obj;
            if (ml6.e(262144)) {
                jb5 jb5Var2 = new jb5(obj);
                jb5Var2.d = ox3Var;
                jb5Var2.e = -2;
                jb5Var2.f = obj;
                jo0 jo0Var2 = new jo0(jb5Var2, jb5Var2, jb5Var2);
                this.c = jo0Var2;
                jo0Var2.j = this.glassEngine;
                if (ml6.e(262144)) {
                    M2 = cn.M(8.0f);
                } else {
                    M2 = cn.M(48.0f);
                }
                jo0Var2.d = M2;
                jo0Var2.e = M2;
                jo0Var2.k = true;
                this.e = 0;
            } else {
                jo0 jo0Var3 = new jo0(jb5Var, jb5Var, jb5Var);
                this.c = jo0Var3;
                jo0Var3.j = this.glassEngine;
                if (ml6.e(262144)) {
                    M = cn.M(8.0f);
                } else {
                    M = cn.M(48.0f);
                }
                jo0Var3.d = M;
                jo0Var3.e = M;
                this.e = cn.M(48.0f);
            }
        } else {
            this.d = null;
            this.e = 0;
            jo0 jo0Var4 = new jo0(obj, obj, obj);
            this.c = jo0Var4;
            jo0Var4.j = this.glassEngine;
        }
        this.f = chat;
    }

    public static a D0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a E0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a F0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a G0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a K0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a L0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a M0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a N0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a O0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a P0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static s89 X0(CharSequence charSequence) {
        nr2[] nr2VarArr;
        if (charSequence instanceof Spannable) {
            for (nr2 nr2Var : (nr2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), nr2.class)) {
                if (nr2Var != null) {
                    Drawable drawable = nr2Var.c;
                    if (drawable instanceof s89) {
                        return (s89) drawable;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static a g0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static a h0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static int j0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int k0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int l0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static void l1(int i, qh7 qh7Var) {
        if (qh7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = qh7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = qh7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            qh7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = uo6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        qh7Var.w5();
    }

    public static int m0(yi1 yi1Var) {
        return yi1Var.classGuid;
    }

    public static int n0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = cn.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            yx1.p();
            spannableStringBuilder.setSpan(yx1.g(cn.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public static int o0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int p0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int q0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static a r0(yi1 yi1Var) {
        return yi1Var.actionBar;
    }

    public static int s0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int t0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int v0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int w0(yi1 yi1Var) {
        return yi1Var.currentAccount;
    }

    public static int x0(yi1 yi1Var) {
        return yi1Var.classGuid;
    }

    public final qh7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        qh7 qh7Var;
        qh7 qh7Var2;
        String str;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            qh7Var = null;
            if (i < arrayList2.size()) {
                qh7Var2 = (qh7) arrayList2.get(i);
                if (qh7Var2 != null && qh7Var2.U == ee2.b && qh7Var2.J0 == j) {
                    break;
                }
                i++;
            } else {
                qh7Var2 = null;
                break;
            }
        }
        if (qh7Var2 == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((qh7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                rk4.g(e, true);
            }
            qh7Var2 = new qh7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        qh7Var2.U = ee2.b;
        if (z2 && arrayList.size() > 1) {
            qh7Var2.J0 = j;
        } else {
            qh7Var2.J0 = -1L;
        }
        String join = TextUtils.join(", ", Collection.EL.stream(arrayList).map(new m20((byte) 2)).distinct().map(new fi1(this, (byte) 0)).filter(new zi((byte) 2)).limit(4L).toArray());
        if (z2) {
            str = "EventLogDeletedMultipleMessagesToExpand";
        } else {
            str = "EventLogDeletedMultipleMessages";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qh7.R5(uo6.G(arrayList.size(), str, join), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            s89 X0 = X0(qh7Var2.v);
            int i2 = 2131750958;
            if (X0 == null) {
                if (z) {
                    i2 = 2131750959;
                }
                X0 = new s89(uo6.M0(i2, null));
                Typeface o = cn.o();
                jp jpVar = X0.a;
                jpVar.x(o);
                jpVar.w(cn.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                jp jpVar2 = X0.a;
                if (z) {
                    i2 = 2131750959;
                }
                jpVar2.t(uo6.M0(i2, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), cn.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new nr2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        qh7Var2.v = spannableStringBuilder;
        if (arrayList.size() > 0) {
            qh7Var = (qh7) y50.g(1, arrayList);
        }
        if (qh7Var != null) {
            long j3 = qh7Var.T;
            jv6 jv6Var = this.J0;
            if (!jv6Var.d(j3)) {
                long j4 = qh7Var.T;
                int i3 = U0;
                U0 = i3 + 1;
                jv6Var.k(j4, Integer.valueOf(i3));
            }
            qh7Var2.m1 = ((Integer) jv6Var.f(qh7Var.T)).intValue();
        }
        return qh7Var2;
    }

    public final void R0(android.os.Bundle r6, long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.R0(android.os.Bundle, long):void");
    }

    public final void S0(qh7 qh7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
        if (qh7Var.D == 3) {
            efVar.X = uo6.M0(2131747747, null);
        } else {
            efVar.X = uo6.a0(null, null, 2131747774, qh7Var.I0().mime_type);
        }
        showDialog(efVar);
    }

    public final void T0(boolean z) {
        int abs;
        au auVar = this.y;
        if (auVar != null && !this.n0) {
            int K0 = auVar.K0();
            int i = 1;
            if (K0 == -1) {
                abs = 0;
            } else {
                abs = Math.abs(this.y.M0() - K0) + 1;
            }
            if (abs > 0) {
                this.I.getClass();
                if (z) {
                    i = 4;
                }
                if (K0 <= i && !this.w0 && !this.v0) {
                    f1(false);
                }
            }
        }
    }

    public final boolean U0(android.view.View r29, float r30, float r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.U0(android.view.View, float, float):boolean");
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            me meVar = new me((byte) 7, getParentActivity(), this);
            this.h0 = meVar;
            meVar.setOutlineProvider(new tk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            iz izVar = new iz(getParentActivity());
            this.i0 = izVar;
            izVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, eff.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, eff.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            wi1 wi1Var = this.b0;
            me meVar2 = this.h0;
            int i = cn.u;
            wi1Var.addView(meVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        long j;
        qh7 qh7Var;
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
        this.I0.clear();
        int i3 = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i3 < arrayList4.size()) {
                qh7 qh7Var2 = (qh7) arrayList4.get(i3);
                if (qh7Var2 != null && (tL_channelAdminLogEvent2 = qh7Var2.L1) != null && (tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j = tL_channelAdminLogEvent2.user_id;
                } else {
                    j = 0;
                }
                if (qh7Var2.m1 <= 0) {
                    int i4 = U0;
                    U0 = i4 + 1;
                    qh7Var2.m1 = i4;
                }
                int i5 = i3 + 1;
                if (i5 < arrayList4.size()) {
                    qh7Var = (qh7) arrayList4.get(i5);
                } else {
                    qh7Var = null;
                }
                if (qh7Var != null && (tL_channelAdminLogEvent = qh7Var.L1) != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) {
                    j2 = tL_channelAdminLogEvent.user_id;
                } else {
                    j2 = 0;
                }
                if (j != 0) {
                    arrayList3.add(qh7Var2);
                } else {
                    arrayList2.add(qh7Var2);
                }
                if (j != j2 && !arrayList3.isEmpty()) {
                    TLRPC.ReplyMarkup replyMarkup = qh7Var2.k.reply_markup;
                    if ((replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int size = arrayList2.size();
                    ArrayList arrayList5 = new ArrayList();
                    for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((qh7) arrayList3.get(size2)).U == ee2.b; size2--) {
                        arrayList5.add((qh7) arrayList3.remove(size2));
                    }
                    if (!arrayList3.isEmpty()) {
                        qh7 qh7Var3 = (qh7) y50.g(1, arrayList3);
                        if (TextUtils.isEmpty(this.A0) && arrayList3.size() > 3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Long valueOf = Long.valueOf(qh7Var3.T);
                        HashSet hashSet = this.u0;
                        if (!hashSet.contains(valueOf) && z2) {
                            l1(arrayList3.size() - 1, qh7Var3);
                            arrayList2.add(qh7Var3);
                        } else {
                            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                                l1(0, (qh7) arrayList3.get(i6));
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        TLRPC.ReplyMarkup replyMarkup2 = qh7Var3.k.reply_markup;
                        if ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z != z3) {
                            qh7Var3.M1 = true;
                            vi1 vi1Var = this.I;
                            if (z) {
                                i = arrayList3.size() - 1;
                            } else {
                                i = 0;
                            }
                            vi1Var.g(i + size);
                            vi1 vi1Var2 = this.I;
                            if (z) {
                                i2 = arrayList3.size() - 1;
                            } else {
                                i2 = 0;
                            }
                            vi1Var2.g(size + i2 + 1);
                        }
                        long j3 = qh7Var2.T;
                        arrayList = arrayList3;
                        arrayList2.add(Q0(j3, qh7Var2.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2));
                    } else {
                        arrayList = arrayList3;
                    }
                    if (!arrayList5.isEmpty()) {
                        qh7 qh7Var4 = (qh7) y50.g(1, arrayList5);
                        arrayList2.addAll(arrayList5);
                        arrayList2.add(Q0(qh7Var4.T, qh7Var4.L1.user_id, arrayList5, true, false));
                    }
                    arrayList.clear();
                } else {
                    arrayList = arrayList3;
                }
                i3 = i5;
                arrayList3 = arrayList;
            } else {
                ArrayList arrayList6 = this.t0;
                arrayList6.clear();
                arrayList6.addAll(arrayList2);
                return;
            }
        }
    }

    public final void Y0(boolean z) {
        if (this.Q.getTag() != null && !this.T) {
            if (!this.W || this.U) {
                this.Q.setTag(null);
                if (z) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    this.V = animatorSet;
                    animatorSet.setDuration(150L);
                    this.V.playTogether(ObjectAnimator.ofFloat(this.Q, "alpha", 0.0f));
                    this.V.addListener(new p01(this, (byte) 6));
                    this.V.setStartDelay(500L);
                    this.V.start();
                    return;
                }
                AnimatorSet animatorSet2 = this.V;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                    this.V = null;
                }
                this.Q.setAlpha(0.0f);
            }
        }
    }

    public final void Z0(int i) {
        ox3 ox3Var;
        if (Build.VERSION.SDK_INT >= 31 && (ox3Var = this.d) != null) {
            if (pge.a(i, 4)) {
                sa5 e = this.glassEngine.e();
                e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
                ox3Var.h(e);
            }
            wi1 wi1Var = this.b0;
            Objects.requireNonNull(wi1Var);
            ox3Var.e(new ud0(wi1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
        }
    }

    public final void a1(int r21, java.util.ArrayList r22, java.lang.Integer r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.a1(int, java.util.ArrayList, java.lang.Integer):void");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.qj));
        hashSet.add(Integer.valueOf(d7c.pj));
        hashSet.add(Integer.valueOf(d7c.oj));
        hashSet.add(Integer.valueOf(d7c.qf));
        hashSet.add(Integer.valueOf(d7c.pf));
        hashSet.add(Integer.valueOf(d7c.Ac));
        hashSet.add(Integer.valueOf(d7c.bf));
        hashSet.add(Integer.valueOf(d7c.Cc));
        hashSet.add(Integer.valueOf(d7c.Bc));
        hashSet.add(Integer.valueOf(d7c.df));
        hashSet.add(Integer.valueOf(d7c.cf));
        hashSet.add(Integer.valueOf(d7c.gd));
        hashSet.add(Integer.valueOf(d7c.Ue));
        hashSet.add(Integer.valueOf(d7c.fd));
        hashSet.add(Integer.valueOf(d7c.Te));
        hashSet.add(Integer.valueOf(d7c.Bb));
        hashSet.add(Integer.valueOf(d7c.zc));
        hashSet.add(Integer.valueOf(d7c.Ab));
        hashSet.add(Integer.valueOf(d7c.yc));
        hashSet.add(Integer.valueOf(d7c.Lb));
        hashSet.add(Integer.valueOf(d7c.Fd));
        hashSet.add(Integer.valueOf(d7c.ve));
        hashSet.add(Integer.valueOf(d7c.wc));
        hashSet.add(Integer.valueOf(d7c.ue));
        hashSet.add(Integer.valueOf(d7c.vc));
        hashSet.add(Integer.valueOf(d7c.te));
        hashSet.add(Integer.valueOf(d7c.uc));
        hashSet.add(Integer.valueOf(d7c.se));
        hashSet.add(Integer.valueOf(d7c.tc));
        hashSet.add(Integer.valueOf(d7c.re));
        hashSet.add(Integer.valueOf(d7c.sc));
        hashSet.add(Integer.valueOf(d7c.qe));
        hashSet.add(Integer.valueOf(d7c.rc));
        hashSet.add(Integer.valueOf(d7c.pe));
        hashSet.add(Integer.valueOf(d7c.qc));
        hashSet.add(Integer.valueOf(d7c.oe));
        hashSet.add(Integer.valueOf(d7c.pc));
        hashSet.add(Integer.valueOf(d7c.ne));
        hashSet.add(Integer.valueOf(d7c.oc));
        hashSet.add(Integer.valueOf(d7c.me));
        hashSet.add(Integer.valueOf(d7c.nc));
        hashSet.add(Integer.valueOf(d7c.le));
        hashSet.add(Integer.valueOf(d7c.mc));
        hashSet.add(Integer.valueOf(d7c.ke));
        hashSet.add(Integer.valueOf(d7c.lc));
        hashSet.add(Integer.valueOf(d7c.je));
        hashSet.add(Integer.valueOf(d7c.kc));
        hashSet.add(Integer.valueOf(d7c.ge));
        hashSet.add(Integer.valueOf(d7c.ie));
        hashSet.add(Integer.valueOf(d7c.he));
        hashSet.add(Integer.valueOf(d7c.fe));
        hashSet.add(Integer.valueOf(d7c.gc));
        hashSet.add(Integer.valueOf(d7c.ee));
        hashSet.add(Integer.valueOf(d7c.fc));
        hashSet.add(Integer.valueOf(d7c.de));
        hashSet.add(Integer.valueOf(d7c.ec));
        hashSet.add(Integer.valueOf(d7c.ce));
        hashSet.add(Integer.valueOf(d7c.Wb));
        hashSet.add(Integer.valueOf(d7c.ae));
        hashSet.add(Integer.valueOf(d7c.Yb));
        hashSet.add(Integer.valueOf(d7c.Zd));
        hashSet.add(Integer.valueOf(d7c.dc));
        hashSet.add(Integer.valueOf(d7c.Yd));
        hashSet.add(Integer.valueOf(d7c.Vd));
        hashSet.add(Integer.valueOf(d7c.cc));
        hashSet.add(Integer.valueOf(d7c.Ud));
        hashSet.add(Integer.valueOf(d7c.bc));
        hashSet.add(Integer.valueOf(d7c.Td));
        hashSet.add(Integer.valueOf(d7c.Sd));
        hashSet.add(Integer.valueOf(d7c.Sb));
        hashSet.add(Integer.valueOf(d7c.Od));
        hashSet.add(Integer.valueOf(d7c.Rb));
        hashSet.add(Integer.valueOf(d7c.Nd));
        hashSet.add(Integer.valueOf(d7c.Md));
        hashSet.add(Integer.valueOf(d7c.Qb));
        hashSet.add(Integer.valueOf(d7c.Ld));
        hashSet.add(Integer.valueOf(d7c.Pb));
        hashSet.add(Integer.valueOf(d7c.Kd));
        hashSet.add(Integer.valueOf(d7c.Ob));
        hashSet.add(Integer.valueOf(d7c.Jd));
        hashSet.add(Integer.valueOf(d7c.Id));
        hashSet.add(Integer.valueOf(d7c.Gd));
        hashSet.add(Integer.valueOf(d7c.Cd));
        hashSet.add(Integer.valueOf(d7c.Kb));
        hashSet.add(Integer.valueOf(d7c.Bd));
        hashSet.add(Integer.valueOf(d7c.Jb));
        hashSet.add(Integer.valueOf(d7c.zd));
        hashSet.add(Integer.valueOf(d7c.yd));
        hashSet.add(Integer.valueOf(d7c.xd));
        hashSet.add(Integer.valueOf(d7c.wd));
        hashSet.add(Integer.valueOf(d7c.Ib));
        hashSet.add(Integer.valueOf(d7c.vd));
        hashSet.add(Integer.valueOf(d7c.ud));
        hashSet.add(Integer.valueOf(d7c.td));
        hashSet.add(Integer.valueOf(d7c.rd));
        hashSet.add(Integer.valueOf(d7c.qd));
        hashSet.add(Integer.valueOf(d7c.ka));
        hashSet.add(Integer.valueOf(d7c.l7));
        hashSet.add(Integer.valueOf(d7c.tb));
        hashSet.add(Integer.valueOf(d7c.pd));
        hashSet.add(Integer.valueOf(d7c.od));
        hashSet.add(Integer.valueOf(d7c.Hb));
        hashSet.add(Integer.valueOf(d7c.Gb));
        hashSet.add(Integer.valueOf(d7c.nd));
        hashSet.add(Integer.valueOf(d7c.md));
        hashSet.add(Integer.valueOf(d7c.ld));
        hashSet.add(Integer.valueOf(d7c.Fb));
        hashSet.add(Integer.valueOf(d7c.Eb));
        hashSet.add(Integer.valueOf(d7c.kd));
        hashSet.add(Integer.valueOf(d7c.jd));
        hashSet.add(Integer.valueOf(d7c.id));
        hashSet.add(Integer.valueOf(d7c.Db));
        hashSet.add(Integer.valueOf(d7c.Cb));
        hashSet.add(Integer.valueOf(d7c.dd));
        hashSet.add(Integer.valueOf(d7c.xb));
        hashSet.add(Integer.valueOf(d7c.wb));
        hashSet.add(Integer.valueOf(d7c.vb));
        hashSet.add(Integer.valueOf(d7c.ub));
        hashSet.add(Integer.valueOf(d7c.Sc));
        hashSet.add(Integer.valueOf(d7c.Rc));
        hashSet.add(Integer.valueOf(d7c.Qc));
        hashSet.add(Integer.valueOf(d7c.Pc));
        hashSet.add(Integer.valueOf(d7c.Xc));
        hashSet.add(Integer.valueOf(d7c.Wc));
        hashSet.add(Integer.valueOf(d7c.Vc));
        hashSet.add(Integer.valueOf(d7c.Uc));
        hashSet.add(Integer.valueOf(d7c.mb));
        hashSet.add(Integer.valueOf(d7c.qb));
        hashSet.add(Integer.valueOf(d7c.pb));
        hashSet.add(Integer.valueOf(d7c.ob));
        hashSet.add(Integer.valueOf(d7c.lb));
        hashSet.add(Integer.valueOf(d7c.nb));
        hashSet.add(Integer.valueOf(d7c.na));
        hashSet.add(Integer.valueOf(d7c.Oc));
        hashSet.add(Integer.valueOf(d7c.la));
        hashSet.add(Integer.valueOf(d7c.i8));
        hashSet.add(Integer.valueOf(d7c.h8));
        hashSet.add(Integer.valueOf(d7c.g8));
        hashSet.add(Integer.valueOf(d7c.f8));
        hashSet.add(Integer.valueOf(d7c.e8));
        hashSet.add(Integer.valueOf(d7c.d8));
        hashSet.add(Integer.valueOf(d7c.c8));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.v8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        boolean z;
        boolean z2;
        ArrayList arrayList4 = arrayList;
        if (!arrayList4.isEmpty() && getParentActivity() != null) {
            int i2 = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, getResourceProvider(), getParentActivity());
            actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cn.M(200.0f));
            Rect rect = new Rect();
            getParentActivity().getResources().getDrawable(2131232595).mutate().getPadding(rect);
            f8c.h(d7c.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                if (arrayList4.get(i3) == null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), eff.o(-1, 8));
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
                    c8 c8Var = new c8(0, getResourceProvider(), parentActivity, z, z2);
                    c8Var.setMinimumWidth(cn.M(200.0f));
                    c8Var.k((CharSequence) arrayList2.get(i3), ((Integer) arrayList3.get(i3)).intValue(), null);
                    if (((Integer) arrayList4.get(i3)).intValue() == 35) {
                        c8Var.d(getThemedColor(d7c.k7), getThemedColor(d7c.j7));
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                    c8Var.setOnClickListener(new eh(this, i3, arrayList4, (Integer) arrayList4.get(i3), (byte) 1));
                }
                i3++;
                arrayList4 = arrayList;
            }
            ki1 ki1Var = new ki1(this, this.b0.getContext(), (byte) 0);
            ki1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, eff.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
            ki1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
            li1 li1Var = new li1(this, ki1Var);
            this.K0 = li1Var;
            li1Var.e = true;
            li1Var.c = (short) 220;
            li1Var.setOutsideTouchable(true);
            this.K0.setClippingEnabled(true);
            this.K0.setAnimationStyle(2131755192);
            this.K0.setFocusable(true);
            ki1Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
            this.K0.setInputMethodMode(2);
            this.K0.setSoftInputMode(48);
            this.K0.getContentView().setFocusableInTouchMode(true);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
            int left = (((view.getLeft() + ((int) f)) - ki1Var.getMeasuredWidth()) + rect.left) - cn.M(28.0f);
            if (left < cn.M(6.0f)) {
                left = cn.M(6.0f);
            } else if (left > (this.w.getMeasuredWidth() - cn.M(6.0f)) - ki1Var.getMeasuredWidth()) {
                left = (this.w.getMeasuredWidth() - cn.M(6.0f)) - ki1Var.getMeasuredWidth();
            }
            if (cn.S1()) {
                int[] iArr = new int[2];
                this.fragmentView.getLocationInWindow(iArr);
                left += iArr[0];
            }
            int height = this.b0.getHeight();
            int M = cn.M(48.0f) + ki1Var.getMeasuredHeight();
            int J = this.b0.J();
            if (J > cn.M(20.0f)) {
                height += J;
            }
            if (M < height) {
                i = (int) (this.w.getY() + view.getTop() + f2);
                if ((M - rect.top) - rect.bottom > cn.M(240.0f)) {
                    i += cn.M(240.0f) - M;
                }
                if (i < this.w.getY() + cn.M(24.0f)) {
                    i = (int) (this.w.getY() + cn.M(24.0f));
                } else {
                    int i4 = height - M;
                    if (i > i4 - cn.M(8.0f)) {
                        i = i4 - cn.M(8.0f);
                    }
                }
            } else {
                if (!this.inBubbleMode) {
                    i2 = cn.m;
                }
                i = i2;
            }
            ki1Var.setMaxHeight(height - i);
            this.K0.showAtLocation(this.w, 51, left, i);
            this.K0.b();
        }
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull P0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().p4(tL_channels_channelParticipants.users, false);
            getMessagesController().i4(tL_channels_channelParticipants.chats, false);
            this.y0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (P0 = getMessagesController().P0(chat.id)) != null && P0.antispam) {
                TLRPC.ChannelParticipant channelParticipant = new TLRPC.ChannelParticipant();
                channelParticipant.user_id = getMessagesController().R3;
                channelParticipant.peer = getMessagesController().C1(channelParticipant.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tLMethod_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_getUsers, new di1(this, (byte) 1));
                }
                this.y0.add(0, channelParticipant);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).V0(this.y0);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new dg2(context, this.currentAccount));
            }
        }
        this.Y = false;
        this.hasOwnBackground = true;
        d7c.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!cn.S1());
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        cc2 cc2Var = new cc2(context, null, false, null);
        this.M = cc2Var;
        iv1 iv1Var = cc2Var.h;
        if (iv1Var != null) {
            iv1Var.setTextSizePx(cn.M(17.5f));
        }
        iv1 iv1Var2 = cc2Var.r;
        if (iv1Var2 != null) {
            iv1Var2.setTextSizePx(cn.M(13.5f));
        }
        cc2Var.p0 = true;
        this.M.setOccupyStatusBar(!cn.S1());
        this.actionBar.addView(this.M, 0, eff.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.z().a(0, 2131232517);
        a.N();
        a.L = new j40(this, (byte) 1);
        this.R = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        cc2 cc2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        cc2Var2.setTitle(chat.title);
        this.M.setSubtitle(uo6.M0(2131750997, null));
        this.M.setChatAvatar(chat);
        pi1 pi1Var = new pi1(this, context);
        this.fragmentView = pi1Var;
        this.b0 = pi1Var;
        pi1Var.setOccupyStatusBar(!cn.S1());
        this.b0.O(d7c.q0());
        a aVar = this.actionBar;
        po0 p = che.p(this.resourceProvider);
        jo0 jo0Var = this.c;
        aVar.U(jo0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, eff.e(-1, -2, 17));
        this.L.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.O.setImageResource(2131231621);
        this.O.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.O.setVisibility(8);
        this.N.addView(this.O, eff.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(d7c.f0(cn.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = d7c.Tc;
        f8c.X(acVar, i2, null);
        this.P.setPadding(cn.M(8.0f), cn.M(5.0f), cn.M(8.0f), cn.M(5.0f));
        this.N.addView(this.P, eff.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, eff.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ew ewVar = new ew((byte) 5, context, this);
        this.w = ewVar;
        ewVar.setOnItemClickListener(new bw6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ew ewVar2 = this.w;
        vi1 vi1Var = new vi1(this, context);
        this.I = vi1Var;
        ewVar2.setAdapter(vi1Var);
        this.w.setClipToPadding(false);
        ew ewVar3 = this.w;
        int i3 = cn.m;
        int i4 = this.e;
        ewVar3.setPadding(0, cn.M(4.0f) + a.getCurrentActionBarHeight() + i3 + i4, 0, cn.M(60.0f) + i4 + cn.n);
        ew ewVar4 = this.w;
        qi1 qi1Var = new qi1(this, this.w, this.resourceProvider);
        this.H0 = qi1Var;
        ewVar4.setItemAnimator(qi1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        au auVar = new au(this);
        this.y = auVar;
        auVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        c97 c97Var = new c97(this.w, this.y);
        this.H = c97Var;
        c97Var.h = new ei1(this);
        c97Var.i = this.P0;
        this.b0.addView(this.w, eff.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        n22 n22Var = new n22(context);
        this.a0 = n22Var;
        n22Var.setup(this.b);
        this.a0.setFadeZoneTop(cn.M(2.0f) + a.getCurrentActionBarHeight() + cn.m);
        this.a0.setFadeHeightTop(cn.M(60.0f));
        this.a0.setFadeZoneBottom(cn.M(7.0f) + cn.M(44.0f) + cn.M(9.0f) + cn.n);
        this.a0.setFadeHeightBottom(cn.M(60.0f));
        this.b0.addView(this.a0, eff.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, eff.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(d7c.f0(cn.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, eff.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(cn.M(28.0f));
        this.s.setProgressColor(d7c.v0(null, i2, false));
        this.n.addView(this.s, eff.e(32, 32, 17));
        do1 do1Var = new do1(context);
        this.Q = do1Var;
        do1Var.setAlpha(0.0f);
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, eff.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        z6c z6cVar = this.resourceProvider;
        dy1 dy1Var = new dy1(context, z6cVar, che.b(z6cVar), jo0Var);
        this.K = dy1Var;
        dy1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-cn.n);
        this.K.c(4, true, false);
        dy1 dy1Var2 = this.K;
        ho0 c = dy1Var2.n.c(dy1Var2, null, false);
        c.q(dy1Var2.r);
        k09.s(c, cn.M(22.0f), 6.0f);
        dy1Var2.w = c;
        this.b0.addView(this.K, eff.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final yi1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yi1 yi1Var = this.b;
                switch (b) {
                    case 0:
                        if (yi1Var.getParentActivity() != null) {
                            mb mbVar = new mb(yi1Var, yi1Var.z0, yi1Var.B0, yi1Var.f.megagroup);
                            mbVar.V0(yi1Var.y0);
                            mbVar.a2 = new ei1(yi1Var);
                            yi1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                        boolean z = yi1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(uo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(uo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar.V = uo6.M0(2131750898, null);
                        yi1Var.showDialog(efVar);
                        return;
                    default:
                        if (yi1Var.getParentActivity() != null) {
                            cn.x1(yi1Var.R.getSearchField());
                            yi1Var.showDialog((h01) el.o(yi1Var.getParentActivity(), new ci1(yi1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(cn.o());
        f8c.X(this.J, d7c.mf, null);
        this.J.setText(uo6.M0(2131745545, null));
        this.J.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        this.K.getContainer().addView(this.J, eff.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) {
            public final yi1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yi1 yi1Var = this.b;
                switch (b) {
                    case 0:
                        if (yi1Var.getParentActivity() != null) {
                            mb mbVar = new mb(yi1Var, yi1Var.z0, yi1Var.B0, yi1Var.f.megagroup);
                            mbVar.V0(yi1Var.y0);
                            mbVar.a2 = new ei1(yi1Var);
                            yi1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                        boolean z = yi1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(uo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(uo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar.V = uo6.M0(2131750898, null);
                        yi1Var.showDialog(efVar);
                        return;
                    default:
                        if (yi1Var.getParentActivity() != null) {
                            cn.x1(yi1Var.R.getSearchField());
                            yi1Var.showDialog((h01) el.o(yi1Var.getParentActivity(), new ci1(yi1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.e0.setVisibility(4);
        this.e0.setFocusable(true);
        this.e0.setFocusableInTouchMode(true);
        this.e0.setClickable(true);
        this.e0.setPadding(0, cn.M(3.0f), 0, 0);
        this.b0.addView(this.e0, eff.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(2131232091);
        f8c.s(this.f0, d7c.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, eff.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) {
            public final yi1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                yi1 yi1Var = this.b;
                switch (b) {
                    case 0:
                        if (yi1Var.getParentActivity() != null) {
                            mb mbVar = new mb(yi1Var, yi1Var.z0, yi1Var.B0, yi1Var.f.megagroup);
                            mbVar.V0(yi1Var.y0);
                            mbVar.a2 = new ei1(yi1Var);
                            yi1Var.showDialog(mbVar);
                            return;
                        }
                        return;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yi1Var.getParentActivity());
                        boolean z = yi1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(uo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(uo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar.V = uo6.M0(2131750898, null);
                        yi1Var.showDialog(efVar);
                        return;
                    default:
                        if (yi1Var.getParentActivity() != null) {
                            cn.x1(yi1Var.R.getSearchField());
                            yi1Var.showDialog((h01) el.o(yi1Var.getParentActivity(), new ci1(yi1Var, (byte) 0), null).b);
                            return;
                        }
                        return;
                }
            }
        });
        q4b q4bVar = new q4b(context);
        this.g0 = q4bVar;
        f8c.W(q4bVar, d7c.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(cn.o());
        this.e0.addView(this.g0, eff.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            cn.X3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            cn.X3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        ew ewVar5 = this.w;
        ewVar5.a2 = true;
        ewVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(cn.M(51.0f));
        this.b0.addView(this.x, eff.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        qh7 qh7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        cq7.w1(this.currentAccount).p4(tL_channels_adminLogResults.users, false);
        cq7.w1(this.currentAccount).i4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i2 = 0; i2 < tL_channels_adminLogResults.events.size(); i2++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            jv6 jv6Var = this.p0;
            if (jv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                qh7 qh7Var2 = new qh7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (qh7Var2.U != ee2.y) {
                    jv6Var.k(tL_channelAdminLogEvent.id, qh7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            qh7 qh7Var3 = (qh7) arrayList.get(size);
            if (qh7Var3 != null && qh7Var3.U != ee2.a && qh7Var3.P1() >= 0) {
                this.q0.k(qh7Var3.P1(), qh7Var3);
            }
            if (qh7Var3 != null && (message = qh7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList.size()) {
                            if (size != i3) {
                                qh7Var = (qh7) arrayList.get(i3);
                                if (qh7Var.U != ee2.b && qh7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            qh7Var = null;
                            break;
                        }
                    }
                    if (qh7Var != null) {
                        qh7Var3.C = qh7Var;
                    }
                }
                arrayList2.add(qh7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            i57.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new hi1(this, (byte) 1), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        cn.X3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        vi1 vi1Var = this.I;
        if (vi1Var != null) {
            vi1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dg2 dg2Var;
        qh7 messageObject;
        dg2 dg2Var2;
        qh7 messageObject2;
        dg2 dg2Var3;
        qh7 messageObject3;
        boolean z;
        if (i == v28.r4) {
            ew ewVar = this.w;
            if (ewVar != null) {
                ewVar.n1();
                return;
            }
            return;
        }
        if (i == v28.j2) {
            if (((qh7) objArr[0]).s4()) {
                MediaController.x().o0(V0(true), this.i0, this.h0, true);
                int childCount = this.w.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 < childCount) {
                        View childAt = this.w.getChildAt(i3);
                        if (childAt instanceof dg2) {
                            dg2 dg2Var4 = (dg2) childAt;
                            qh7 messageObject4 = dg2Var4.getMessageObject();
                            if (this.h0 != null && messageObject4.s4() && MediaController.x().H(messageObject4)) {
                                ImageReceiver photoImage = dg2Var4.getPhotoImage();
                                this.h0.setTranslationX(photoImage.O0);
                                this.h0.setTranslationY(dg2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                                this.fragmentView.invalidate();
                                this.h0.invalidate();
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
                if (this.h0 != null) {
                    qh7 qh7Var = MediaController.x().y0;
                    if (!z) {
                        this.h0.setTranslationY((-cn.u) - 100);
                        this.fragmentView.invalidate();
                        if (qh7Var != null && qh7Var.s4() && (this.Z || MediaController.x().L0 != null)) {
                            MediaController.x().i0(false);
                        }
                    } else {
                        MediaController.x().i0(true);
                    }
                }
            }
            ew ewVar2 = this.w;
            if (ewVar2 != null) {
                int childCount2 = ewVar2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof dg2) && (messageObject3 = (dg2Var3 = (dg2) childAt2).getMessageObject()) != null) {
                        if (!qh7.d5(messageObject3.k) && !messageObject3.U3()) {
                            if (messageObject3.s4()) {
                                dg2Var3.o0(null, false);
                                if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                                    messageObject3.T5();
                                    dg2Var3.invalidate();
                                }
                            }
                        } else {
                            dg2Var3.h4(false, true, false);
                        }
                    }
                }
            }
        } else if (i != v28.h2 && i != v28.i2) {
            if (i == v28.g2) {
                Integer num = (Integer) objArr[0];
                ew ewVar3 = this.w;
                if (ewVar3 != null) {
                    int childCount3 = ewVar3.getChildCount();
                    for (int i5 = 0; i5 < childCount3; i5++) {
                        View childAt3 = this.w.getChildAt(i5);
                        if ((childAt3 instanceof dg2) && (messageObject2 = (dg2Var2 = (dg2) childAt3).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                            qh7 qh7Var2 = MediaController.x().y0;
                            if (qh7Var2 != null) {
                                messageObject2.b0 = qh7Var2.b0;
                                messageObject2.i0 = qh7Var2.i0;
                                messageObject2.j0 = qh7Var2.j0;
                                dg2Var2.n4();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else if (i == v28.I4 && this.fragmentView != null) {
                this.b0.O(d7c.q0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
            }
        } else {
            ew ewVar4 = this.w;
            if (ewVar4 != null) {
                int childCount4 = ewVar4.getChildCount();
                for (int i6 = 0; i6 < childCount4; i6++) {
                    View childAt4 = this.w.getChildAt(i6);
                    if ((childAt4 instanceof dg2) && (messageObject = (dg2Var = (dg2) childAt4).getMessageObject()) != null) {
                        if (!qh7.d5(messageObject.k) && !messageObject.U3()) {
                            if (messageObject.s4() && !MediaController.x().H(messageObject)) {
                                dg2Var.o0(null, true);
                            }
                        } else {
                            dg2Var.h4(false, true, false);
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

    public final void e1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        cq7.w1(this.currentAccount).p4(tL_channels_adminLogResults.users, false);
        cq7.w1(this.currentAccount).i4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            jv6 jv6Var = this.p0;
            if (jv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                qh7 qh7Var = new qh7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (qh7Var.U != ee2.y && (((tL_channelAdminLogEvent = qh7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !jv6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, qh7Var);
                    jv6Var.k(tL_channelAdminLogEvent2.id, qh7Var);
                    z = true;
                }
            }
        }
        if (this.I != null && z) {
            W0();
            this.I.f();
        }
    }

    public final void f1(boolean z) {
        vi1 vi1Var;
        if (!this.w0) {
            ArrayList arrayList = this.s0;
            if (z) {
                this.S = Long.MAX_VALUE;
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    cn.X3(frameLayout, true, 0.3f, true, true);
                    this.L.setVisibility(4);
                    this.w.setEmptyView(null);
                }
                this.p0.b();
                arrayList.clear();
                this.r0.clear();
                W0();
            }
            this.w0 = true;
            TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
            tLMethod_channels_getAdminLog.channel = cq7.k1(this.f);
            tLMethod_channels_getAdminLog.q = this.A0;
            tLMethod_channels_getAdminLog.limit = 50;
            if (!z && !arrayList.isEmpty()) {
                tLMethod_channels_getAdminLog.max_id = this.S;
            } else {
                tLMethod_channels_getAdminLog.max_id = 0L;
            }
            tLMethod_channels_getAdminLog.min_id = 0L;
            TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
            if (tL_channelAdminLogEventsFilter != null) {
                tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
            }
            if (this.B0 != null) {
                tLMethod_channels_getAdminLog.flags |= 2;
                for (int i = 0; i < this.B0.m(); i++) {
                    tLMethod_channels_getAdminLog.admins.add(cq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
                }
            }
            o1();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new di1(this, (byte) 3));
            if (z && (vi1Var = this.I) != null) {
                vi1Var.f();
            }
        }
    }

    public final void g1() {
        if (this.w != null && !this.s0.isEmpty()) {
            this.y.g1(this.t0.size() - 1, (-100000) - this.w.getPaddingTop());
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ye));
        arrayList.add(new h8c(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A8));
        arrayList.add(new h8c(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.y8));
        arrayList.add(new h8c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.z8));
        arrayList.add(new h8c(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.u8));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Mb));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Hd));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Nb));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Pd));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Tb));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Qd));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ub));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.hc));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.jc));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.ic));
        arrayList.add(new h8c(this.w, 0, new Class[]{dg2.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.af));
        arrayList.add(new h8c(this.w, 131072, new Class[]{oj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (g8c) null, d7c.rf));
        View view = this.r;
        int i = d7c.Wc;
        arrayList.add(new h8c(view, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.P, 536870912, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = cq7.k1(this.f);
        tLMethod_channels_getAdminLog.q = this.A0;
        tLMethod_channels_getAdminLog.limit = 10;
        tLMethod_channels_getAdminLog.max_id = 0L;
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.B0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(cq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new di1(this, (byte) 0));
    }

    public final void i1(boolean z) {
        int i;
        long j;
        ew ewVar = this.w;
        if (ewVar != null && this.y != null && ewVar.getChildCount() > 0) {
            if (z) {
                i = Integer.MAX_VALUE;
            } else {
                i = Integer.MIN_VALUE;
            }
            dg2 dg2Var = null;
            int i2 = -1;
            for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
                View childAt = this.w.getChildAt(i3);
                this.w.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    int top = childAt.getTop();
                    if (z) {
                        if (top >= i) {
                        }
                        i = childAt.getTop();
                        dg2Var = childAt;
                        i2 = U;
                    } else {
                        if (top <= i) {
                        }
                        i = childAt.getTop();
                        dg2Var = childAt;
                        i2 = U;
                    }
                }
            }
            if (dg2Var != null) {
                if (dg2Var instanceof dg2) {
                    j = dg2Var.getMessageObject().T;
                } else if (dg2Var instanceof do1) {
                    j = dg2Var.getMessageObject().T;
                } else {
                    j = 0;
                }
                this.Q0 = j;
                this.R0 = i2;
                this.S0 = (this.w.getMeasuredHeight() - dg2Var.getBottom()) - this.w.getPaddingBottom();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(qh7 qh7Var) {
        dg2 dg2Var = this.N0;
        if (dg2Var != null) {
            dg2Var.ie = 0;
            dg2Var.je = null;
        }
        return 0;
    }

    public final void k1(defpackage.qh7 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.k1(qh7):void");
    }

    public final void m1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        cq7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull P0 = messagesController.P0(chat.id);
        x56 x56Var = new x56(this.b0.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, P0, hashMap, this, P0.id, false, fh2.T(chat));
        x56Var.c2 = new oi1(this);
        x56Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(cn.M(8.0f), cn.M(3.0f), cn.M(8.0f), cn.M(3.0f));
            this.P.setText(cn.W2(uo6.M0(2131747770, null)));
        } else if (this.B0 == null && this.z0 == null) {
            this.O.setVisibility(0);
            this.P.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
            boolean z = this.f.megagroup;
            ac acVar = this.P;
            if (z) {
                SpannableStringBuilder W2 = cn.W2(uo6.M0(2131750935, null));
                n1(W2);
                acVar.setText(W2);
                return;
            }
            SpannableStringBuilder W22 = cn.W2(uo6.M0(2131750934, null));
            n1(W22);
            acVar.setText(W22);
        } else {
            this.O.setVisibility(8);
            this.P.setPadding(cn.M(8.0f), cn.M(3.0f), cn.M(8.0f), cn.M(3.0f));
            this.P.setText(cn.W2(uo6.M0(2131747769, null)));
        }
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
        v28.e().b(this, v28.r4);
        v28.f(this.currentAccount).b(this, v28.j2);
        v28.f(this.currentAccount).b(this, v28.i2);
        v28.f(this.currentAccount).b(this, v28.h2);
        v28.f(this.currentAccount).b(this, v28.g2);
        v28.e().b(this, v28.I4);
        f1(true);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = cq7.k1(this.f);
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = 200;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getParticipants, new di1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new f10((byte) 3));
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.e().n(this, v28.r4);
        v28.f(this.currentAccount).n(this, v28.j2);
        v28.f(this.currentAccount).n(this, v28.i2);
        v28.f(this.currentAccount).n(this, v28.h2);
        v28.f(this.currentAccount).n(this, v28.g2);
        v28.e().n(this, v28.I4);
        this.C0.e();
    }

    @Override
    public final void onPause() {
        super.onPause();
        wi1 wi1Var = this.b0;
        if (wi1Var != null) {
            hid hidVar = wi1Var.w;
            if (hidVar != null) {
                hidVar.b(false);
            }
            wi1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        tq4 tq4Var = tq4.f;
        if (tq4Var != null && tq4Var.a) {
            tq4 q = tq4.q();
            if (q.a) {
                int i = xe0.J;
                ((ne0) q.d).b(false);
            }
        }
    }

    @Override
    public final void onRemoveFromParent() {
        MediaController.x().o0(this.j0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        wi1 wi1Var = this.b0;
        if (wi1Var != null) {
            hid hidVar = wi1Var.w;
            if (hidVar != null) {
                hidVar.b(true);
            }
            wi1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            vi1 vi1Var = this.I;
            if (vi1Var != null) {
                vi1Var.f();
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(d7c.v0(null, d7c.Tc, false));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.C0.e();
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.C0.d();
        }
    }

    public final void p1() {
        do1 do1Var;
        qh7 messageObject;
        int i;
        ew ewVar = this.w;
        if (ewVar == null) {
            return;
        }
        int childCount = ewVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i2 = Integer.MAX_VALUE;
        boolean z = false;
        int i3 = Integer.MAX_VALUE;
        boolean z2 = false;
        dg2 dg2Var = null;
        View view = null;
        View view2 = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.w.getChildAt(i4);
            if (childAt instanceof lg2) {
                lg2 lg2Var = (lg2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                lg2Var.f = y;
                lg2Var.h = backgroundSizeY;
            } else if (childAt instanceof dg2) {
                dg2 dg2Var2 = (dg2) childAt;
                int top = dg2Var2.getTop();
                dg2Var2.getBottom();
                if (top >= 0) {
                    i = 0;
                } else {
                    i = -top;
                }
                int measuredHeight2 = dg2Var2.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i + measuredHeight;
                }
                dg2Var2.T3(i, measuredHeight2 - i, (this.b0.getHeightWithKeyboard() - cn.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                qh7 messageObject2 = dg2Var2.getMessageObject();
                if (this.h0 != null && messageObject2.s4() && MediaController.x().H(messageObject2)) {
                    ImageReceiver photoImage = dg2Var2.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof do1) {
                do1 do1Var2 = (do1) childAt;
                do1Var2.f0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (do1Var2.T()) {
                    do1Var2.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i2) {
                    if ((childAt instanceof dg2) || (childAt instanceof do1)) {
                        dg2Var = childAt;
                    }
                    i2 = bottom;
                    view2 = childAt;
                }
                qi1 qi1Var = this.H0;
                if ((qi1Var == null || (!qi1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof do1) && ((do1) childAt).getMessageObject().l0) {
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
        me meVar = this.h0;
        if (meVar != null) {
            if (!z2) {
                meVar.setTranslationY((-cn.u) - 100);
                this.fragmentView.invalidate();
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null && qh7Var.s4() && this.Z) {
                    MediaController.x().i0(false);
                }
            } else {
                MediaController.x().i0(true);
            }
        }
        if (dg2Var != null) {
            if (dg2Var instanceof dg2) {
                messageObject = dg2Var.getMessageObject();
            } else {
                messageObject = ((do1) dg2Var).getMessageObject();
            }
            this.Q.b0(messageObject.k.date, false, true);
        }
        this.T = false;
        if (!(view2 instanceof dg2) && !(view2 instanceof do1)) {
            z = true;
        }
        this.U = z;
        if (view != null) {
            if (view.getTop() <= this.w.getPaddingTop() && !this.U) {
                if (view.getAlpha() != 0.0f) {
                    view.setAlpha(0.0f);
                }
                AnimatorSet animatorSet = this.V;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.V = null;
                }
                if (this.Q.getTag() == null) {
                    this.Q.setTag(1);
                }
                if (this.Q.getAlpha() != 1.0f) {
                    this.Q.setAlpha(1.0f);
                }
                this.T = true;
            } else {
                if (view.getAlpha() != 1.0f) {
                    view.setAlpha(1.0f);
                }
                Y0(!this.U);
            }
            int bottom2 = view.getBottom() - this.w.getPaddingTop();
            if (bottom2 > this.Q.getMeasuredHeight() && bottom2 < (this.Q.getMeasuredHeight() << 1)) {
                this.Q.setTranslationY(((-do1Var.getMeasuredHeight()) << 1) + bottom2);
                return;
            }
            this.Q.setTranslationY(0.0f);
            return;
        }
        Y0(true);
        this.Q.setTranslationY(0.0f);
    }

    public final void q1() {
        boolean z;
        ew ewVar = this.w;
        if (ewVar != null) {
            int childCount = ewVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                boolean z2 = true;
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    qh7 messageObject = dg2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.E()) {
                            dg2Var.setDrawSelectionBackground(false);
                            dg2Var.y3(false, true);
                            dg2Var.A3(false, false, true);
                        }
                        if (this.L0 != Integer.MAX_VALUE && messageObject.P1() == this.L0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dg2Var.setHighlighted(z);
                        if (this.L0 != Integer.MAX_VALUE) {
                            hi1 hi1Var = this.M0;
                            if (hi1Var != null) {
                                cn.r(hi1Var);
                            }
                            hi1 hi1Var2 = new hi1(this, (byte) 0);
                            this.M0 = hi1Var2;
                            cn.h3(hi1Var2, 1000L);
                        }
                        if (!TextUtils.isEmpty(this.A0)) {
                            dg2Var.H3(this.A0);
                        } else {
                            dg2Var.H3(null);
                        }
                        if (this.w.getScrollState() == 0) {
                            z2 = false;
                        }
                        dg2Var.setSpoilersSuppressed(z2);
                    }
                } else if (childAt instanceof do1) {
                    do1 do1Var = (do1) childAt;
                    do1Var.setMessageObject(do1Var.getMessageObject());
                    if (this.w.getScrollState() == 0) {
                        z2 = false;
                    }
                    do1Var.setSpoilersSuppressed(z2);
                }
            }
        }
    }
}

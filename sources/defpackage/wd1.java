package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.z;
public final class wd1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public wd1(u53 u53Var, Context context, l3c l3cVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = l3cVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        co9 W;
        int b;
        int i;
        String G2;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        int length;
        View view3;
        byte b2 = this.a;
        int i2 = 2;
        ?? r11 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                yd1 yd1Var = (yd1) obj2;
                z zVar = (z) obj;
                y56 y56Var = yd1Var.a1;
                if (y56Var != null && y56Var.G()) {
                    yd1Var.a1.v();
                    yd1Var.a1 = null;
                    return;
                }
                yd1Var.g1.f(true);
                y56 I = y56.I(zVar, new y93(), yd1Var.Y0);
                yd1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, cm.M(200.0f), on6.M0(2131743655, null));
                yd1Var.a1.k();
                for (int i3 : yd1Var.f1) {
                    if (i3 == 0) {
                        G = on6.M0(2131743656, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = on6.M0(2131743654, null);
                    } else {
                        G = on6.G(i3, "Seconds", new Object[0]);
                    }
                    yd1Var.a1.b(0, G, new ce(yd1Var, i3, (byte) 11), false);
                    if (yd1Var.e1 == i3) {
                        yd1Var.a1.O();
                    }
                }
                yd1Var.a1.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((jz0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.i3(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                k10 k10Var = (k10) obj2;
                Runnable runnable = (Runnable) obj;
                i3b i3bVar = (i3b) k10Var.d;
                if (i3bVar.L) {
                    k10Var.w = runnable;
                    i3bVar.a(true);
                    return;
                }
                return;
            case 3:
                rl1 rl1Var = (rl1) obj2;
                njb njbVar = (njb) obj;
                f71 f71Var = rl1Var.D0;
                if (view.isEnabled() && !f71Var.U) {
                    gl1 gl1Var = rl1Var.J0;
                    if (gl1Var == null || !gl1Var.U) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        xk1 xk1Var = new xk1(rl1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = xk1Var;
                        f71Var.setLoading(true);
                        twoStepVerificationActivity.F0(new yk1(rl1Var, njbVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                l21.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((zw1) obj2).O9((String) obj);
                return;
            case 6:
                ((zw1) obj2).P9((y56) obj);
                return;
            case 7:
                gk2 gk2Var = (gk2) obj2;
                boolean z3 = !gk2Var.b();
                gk2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                zw1 zw1Var = (zw1) obj2;
                l47 mediaDataController = zw1Var.getMediaDataController();
                TLRPC.Document F0 = ((ug7) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(F0.id) == null) {
                        if (F0.size > ep7.s1(mediaDataController.currentAccount).q4.b1.f()) {
                            v18.e().k(298, 4, on6.a0("TooLargeError", null, 2131743563, new Object[0]), on6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(ep7.s1(ztc.w0).q4.b1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < F0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > ep7.s1(mediaDataController.currentAccount).q4.c1.f()) {
                                    v18.e().k(298, 4, on6.a0("TooLongError", null, 2131743562, new Object[0]), on6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(ep7.s1(ztc.w0).q4.c1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new i24(mediaDataController, F0, (byte) 26));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    zw1Var.o6();
                    UndoView undoView = zw1Var.Q3;
                    if (undoView != null) {
                        long j = zw1Var.o6;
                        int i5 = UndoView.m0;
                        undoView.j(83, j, new hy(zw1Var, (byte) 1));
                    }
                }
                zw1Var.S5(true);
                return;
            case 9:
                ((zw1) obj2).U8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.j9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (f6c) obj, chatActivityEnterView.getContext());
                String M0 = on6.M0(2131754021, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131754022, null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.j(on6.M0(2131751557, null), new hy1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((k72) obj2).k0((f6c) obj);
                return;
            case 12:
                y92 y92Var = (y92) ((w92) obj2).e;
                a7c a7cVar = y92Var.O;
                View I2 = a7cVar.I((v92) obj);
                if (I2 == null) {
                    W = null;
                } else {
                    W = a7cVar.W(I2);
                }
                if (W != null && (b = W.b() - y92Var.I0) >= 0 && b < y92Var.c0.length) {
                    y92Var.s0(b);
                    return;
                }
                return;
            case 13:
                db2 db2Var = (db2) obj2;
                f6c f6cVar = (f6c) obj;
                zw1 zw1Var2 = db2Var.K;
                if (db2Var.a0) {
                    zw1Var2.showDialog(ek.S(db2Var.getContext(), zw1Var2.h, f6cVar).a);
                    return;
                }
                za2 za2Var = db2Var.e;
                if (zw1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = zw1Var2.e;
                    if (chat != null && !dg2.y(13, chat)) {
                        if (db2Var.a.f && zw1Var2.getParentActivity() != null && zw1Var2.fragmentView != null && zw1Var2.v8 != null) {
                            if (zw1Var2.G2 == null) {
                                pr5 D4 = zw1Var2.D4(310.0f, 1, -1, false);
                                zw1Var2.G2 = D4;
                                D4.d = 4000L;
                            }
                            int i6 = zw1Var2.v8.ttl_period;
                            if (i6 > 86400) {
                                G2 = on6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = on6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = on6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = on6.G(i6, "Seconds", new Object[0]);
                            }
                            zw1Var2.G2.v(on6.a0("AutoDeleteSetInfo", null, 2131753830, G2));
                            zw1Var2.G2.z(zw1Var2.s1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = zw1Var2.v8;
                    TLRPC.UserFull userFull = zw1Var2.w8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    u80 u80Var = new u80(db2Var.getContext(), null, new ab2(db2Var, r4), true, 0, db2Var.h0);
                    u80Var.u(i);
                    bb2 bb2Var = new bb2(db2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) u80Var.b);
                    o8[] o8VarArr = {bb2Var};
                    bb2Var.e = true;
                    bb2Var.c = (short) 220;
                    bb2Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) u80Var.b).measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(za2Var, 0, (int) (db2Var.getX() + za2Var.getX()), (int) za2Var.getY());
                    zw1Var2.E6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                jb2 jb2Var = ((kb2) obj2).w;
                if (jb2Var != null) {
                    zp0 zp0Var = ((rp0) jb2Var).a;
                    zp0Var.W1.remove(chat2);
                    zp0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                ic2 ic2Var = (ic2) obj2;
                Context context = (Context) obj;
                sud sudVar = new sud(context, (f6c) null);
                Object obj3 = sudVar.b;
                ((jz0) obj3).w0 = false;
                LinearLayout k = le9.k(context, 1);
                qq5 qq5Var = new qq5(context, j6c.h5, 23, 15, false, null);
                qq5Var.setHeight(47);
                qq5Var.setText(on6.M0(2131752192, "ChatHistory"));
                k.addView(qq5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                k.addView(linearLayout, zdf.o(-1, -2));
                hi9[] hi9VarArr = new hi9[2];
                int i7 = 0;
                while (i7 < i2) {
                    hi9 hi9Var = new hi9(context, true);
                    hi9VarArr[i7] = hi9Var;
                    hi9Var.setTag(Integer.valueOf(i7));
                    m7c.R(hi9VarArr[i7], j6c.K0(false), r11, m7c.M(j6c.c6), r11);
                    if (i7 == 0) {
                        hi9VarArr[i7].b(on6.M0(2131752187, "ChatHistoryVisible"), on6.M0(2131752186, "ChatHistoryVisibleInfo"), true, !ic2Var.N0);
                    } else if (dg2.T(ic2Var.A0)) {
                        hi9VarArr[i7].b(on6.M0(2131752191, "ChatHistoryHidden"), on6.M0(2131752190, "ChatHistoryHiddenInfo"), false, ic2Var.N0);
                    } else {
                        hi9VarArr[i7].b(on6.M0(2131752191, "ChatHistoryHidden"), on6.M0(2131752189, "ChatHistoryHiddenInfo2"), false, ic2Var.N0);
                    }
                    linearLayout.addView(hi9VarArr[i7], zdf.o(-1, -2));
                    hi9VarArr[i7].setOnClickListener(new b0(ic2Var, hi9VarArr, sudVar, (byte) 22));
                    i7++;
                    i2 = 2;
                    r11 = 0;
                }
                jz0 jz0Var = (jz0) obj3;
                jz0Var.Q = k;
                ic2Var.showDialog(jz0Var);
                return;
            case 16:
                ((ic2) obj2).o0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                bd2 bd2Var = ((cd2) obj2).d;
                if (bd2Var != null) {
                    bd2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                bd2 bd2Var2 = ((b61) obj2).d;
                if (bd2Var2 != null) {
                    bd2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((ah2) obj2).o0((sud) obj, view);
                return;
            case 20:
                yh2 yh2Var = (yh2) obj2;
                zw1 zw1Var3 = (zw1) obj;
                if (yh2Var.o1 != null) {
                    yh2Var.o1 = null;
                    yh2Var.dismiss();
                    ki2.e(yh2Var.a).a(zw1Var3.a(), true, false);
                    return;
                }
                yh2Var.dismiss();
                return;
            case 21:
                qj2 qj2Var = (qj2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                u61 u61Var = qj2Var.T1;
                f71 f71Var2 = qj2Var.X1;
                if (!f71Var2.U) {
                    f71Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = ep7.s1(qj2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = u61Var.b();
                    ConnectionsManager.getInstance(qj2Var.a).sendRequest(updateconnectedbot, new ep0(qj2Var, tL_connectedBot, u61Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                jq2 jq2Var = (jq2) obj2;
                Context context2 = (Context) obj;
                ty tyVar = jq2Var.q1;
                switch (tyVar.a) {
                    case 6:
                        z = tyVar.b;
                        break;
                    default:
                        z = tyVar.b;
                        break;
                }
                if (!z) {
                    ty tyVar2 = jq2Var.q1;
                    switch (tyVar2.a) {
                        case 6:
                            view2 = (sr8) tyVar2.d;
                            break;
                        default:
                            view2 = (vsb) tyVar2.d;
                            break;
                    }
                    Bitmap K3 = cm.K3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(K3.getWidth(), K3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    ty tyVar3 = jq2Var.q1;
                    switch (tyVar3.a) {
                        case 6:
                            ja6 ja6Var = ((sr8) tyVar3.d).A0;
                            Matrix matrix = ja6Var.getMatrix();
                            canvas.save();
                            canvas.translate(ja6Var.getX(), ja6Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) tyVar3.c;
                            canvas.scale(ja6Var.getWidth() / bitmap.getWidth(), ja6Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(K3, 0.0f, 0.0f, (Paint) null);
                            K3.recycle();
                            yp2 yp2Var = new yp2(jq2Var, context2, createBitmap);
                            ty tyVar4 = jq2Var.q1;
                            switch (tyVar4.a) {
                                case 6:
                                    frameLayout = ((sr8) tyVar4.d).I0;
                                    break;
                                default:
                                    frameLayout = ((vsb) tyVar4.d).z0;
                                    break;
                            }
                            frameLayout.addView(yp2Var, zdf.c(-1.0f, -1));
                            ty tyVar5 = jq2Var.q1;
                            Objects.requireNonNull(tyVar5);
                            yp2Var.setColorListener(new fx(tyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(i83.f);
                            duration.addUpdateListener(new yk6(yp2Var, (byte) 22));
                            duration.start();
                            ty tyVar6 = jq2Var.q1;
                            switch (tyVar6.a) {
                                case 6:
                                    tyVar6.b = true;
                                    break;
                                default:
                                    tyVar6.b = true;
                                    break;
                            }
                            jq2Var.dismiss();
                            return;
                        default:
                            cc8 cc8Var = ((vsb) tyVar3.d).s0;
                            Matrix matrix2 = cc8Var.getMatrix();
                            canvas.save();
                            canvas.translate(cc8Var.getX(), cc8Var.getY());
                            canvas.concat(matrix2);
                            cc8Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((or2) obj2).dismiss();
                return;
            case 24:
                yx2 yx2Var = (yx2) obj2;
                yx2Var.showDialog((jz0) ek.l(yx2Var.getParentActivity(), on6.a0(null, null, 2131743198, muc.l((TLRPC.User) obj)), on6.M0(2131743199, null), null, new di2(yx2Var, (byte) 27), null, false, false, yx2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                n03 n03Var = ((j03) obj2).a;
                if (n03Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        l03 l03Var = n03Var.l;
                        Object obj4 = n03Var.W;
                        if (obj4 == null) {
                            obj4 = n03Var.Z;
                        }
                        l03Var.z(obj4, n03Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        l03 l03Var2 = n03Var.l;
                        Object obj5 = n03Var.W;
                        if (obj5 == null) {
                            obj5 = n03Var.Z;
                        }
                        l03Var2.z(obj5, n03Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        l47 d0 = l47.d0(n03Var.r);
                        TLRPC.Document document3 = n03Var.W;
                        int size = d0.m0.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size) {
                                if (((TLRPC.Document) d0.m0.get(i8)).id == document3.id) {
                                    d0.m0.remove(i8);
                                } else {
                                    i8++;
                                }
                            }
                        }
                        TLRPC.TL_messages_saveGif tL_messages_saveGif = new TLRPC.TL_messages_saveGif();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_messages_saveGif.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tL_messages_saveGif.unsave = true;
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new i24(d0, tL_messages_saveGif, (byte) 25));
                        d0.getMessagesStorage().a.b(new n17(d0, document3, (byte) 0));
                        n03Var.l.S();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        l47.d0(n03Var.r).c(n03Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        ep7.s1(n03Var.r).F4("gif", n03Var.W);
                        n03Var.l.S();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = n03Var.W;
                        TLRPC.BotInlineResult botInlineResult = n03Var.Z;
                        Object obj6 = n03Var.b0;
                        l03 l03Var3 = n03Var.l;
                        ek.I(n03Var.w, l03Var3.a(), new ou(l03Var3, document4, botInlineResult, obj6, (byte) 7), n03Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        l03 l03Var4 = n03Var.l;
                        Object obj7 = n03Var.W;
                        if (obj7 == null) {
                            obj7 = n03Var.Z;
                        }
                        l03Var4.P(obj7, n03Var.b0);
                    }
                    n03Var.d();
                    return;
                }
                return;
            case 26:
                v53 v53Var = (v53) obj2;
                v53Var.T1 = ep7.s1(v53Var.a).j1(ug7.C1((TLRPC.Peer) obj));
                v53Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                cm.g(((l3c) obj).a.getText().toString());
                if (cm.F3()) {
                    Toast.makeText(context3, on6.M0(2131743714, null), 0).show();
                    return;
                }
                return;
            case 28:
                i93 i93Var = (i93) obj2;
                String str = (String) obj;
                if (i93Var.b == null && (view3 = i93Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        i93Var.b = (EditText) findFocus;
                    }
                }
                if (i93Var.b != null) {
                    try {
                        i93Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = i93Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = i93Var.b.getText();
                    if (i93Var.b.getSelectionEnd() == i93Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + i93Var.b.getSelectionStart();
                    }
                    if (i93Var.b.getSelectionStart() != -1 && i93Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = i93Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), i93Var.b.getSelectionEnd(), str));
                        EditText editText3 = i93Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        i93Var.b.setText(str);
                        EditText editText4 = i93Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = i93Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                wj3 wj3Var = (wj3) obj2;
                vj3 vj3Var = (vj3) obj;
                wj3Var.N0();
                vj3Var.f = !vj3Var.f;
                vj3Var.j.R1.O(true);
                wj3Var.x0();
                return;
        }
    }

    public wd1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

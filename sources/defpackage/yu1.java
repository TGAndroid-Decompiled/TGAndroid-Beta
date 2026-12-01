package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class yu1 implements sc2 {
    public final ov1 a;

    public yu1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final void A(yc2 yc2Var) {
        z77 messageObject;
        if (yc2Var != null && (messageObject = yc2Var.getMessageObject()) != null && messageObject.k != null) {
            int e1 = messageObject.e1();
            ov1 ov1Var = this.a;
            if (ov1Var.pc != e1 || ov1Var.qc != 7) {
                TLRPC.InputPeer j1 = ov1Var.getMessagesController().j1(z77.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = e1;
                x01 x01Var = ov1Var.tc;
                if (x01Var != null) {
                    x01Var.a(true);
                    ov1Var.tc = null;
                }
                rq1 rq1Var = new rq1(ov1Var, e1, yc2Var, (byte) 2);
                rq1Var.b = new xj1(ov1Var, r3, (byte) 14);
                ov1Var.tc = rq1Var;
                rq1Var.d();
                int[] iArr = {ov1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new hc((byte) 0), new dn1(ov1Var, rq1Var, iArr, yc2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final boolean A0(long j) {
        TLRPC.ChatFull N0;
        ov1 ov1Var = this.a;
        TLRPC.Chat chat = ov1Var.e;
        if (chat == null || ae2.V(chat)) {
            return false;
        }
        fg7 messagesController = ov1Var.getMessagesController();
        long j2 = ov1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        fl6 fl6Var = (fl6) messagesController.q1.f(j2);
        if (fl6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) fl6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = tq0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            ov1 ov1Var = this.a;
            if (b == 1) {
                long n = bh3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 28);
                Pattern pattern = ij.a;
                Activity parentActivity = ov1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = ue6.M0(2131744030, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ue6.a0(null, null, 2131744029, fg7.s1(dgc.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                cub.X(editText, etb.G6, null);
                editText.setHint(ue6.M0(2131744028, null));
                cub.D(editText, etb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(etb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new zi(parentActivity)});
                if (ue6.a0) {
                    i3 = gl.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = gl.M(8.0f);
                if (ue6.a0) {
                    M = 0;
                } else {
                    M = gl.M(24.0f);
                }
                editText.setPadding(i3, M2, M, gl.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(ue6.M0(2131751561, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                hdVar.O = new ve(editText, (byte) 0);
                frameLayout.addView(editText, vxe.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                gl.e3(new c1(editText, (byte) 11), 100L);
                ov1Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) ov1Var).currentAccount;
                    boolean A = ae2.A(i, ov1Var.e, 24);
                    if (A) {
                        i2 = ((e) ov1Var).currentAccount;
                        ae2.A(i2, ov1Var.e, 5);
                    }
                    kg kgVar = new kg(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    ov1Var.s5(kgVar, nj.m(starsAmount), !A);
                }
            } else if (b == 3) {
                ov1Var.Y5(yc2Var, true, false, yc2Var.getLastTouchX(), yc2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                ov1Var.g2.k(messageObject.Y1(), true);
            }
        }
    }

    @Override
    public final void C1() {
        atb atbVar;
        ov1 ov1Var = this.a;
        if (ov1Var.m1 != null && ov1Var.getParentActivity() != null) {
            Context context = ov1Var.m1.getContext();
            atbVar = ((e) ov1Var).resourceProvider;
            wg5.U0(context, ov1Var, atbVar, null);
        }
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
        f(yc2Var, z, true, false);
    }

    @Override
    public final boolean D1(gm gmVar) {
        TLRPC.InputStickerSet i1;
        int i;
        ov1 ov1Var = this.a;
        if (!ov1Var.getMessagesController().M3() && gmVar != null && !gmVar.standard) {
            long documentId = gmVar.getDocumentId();
            TLRPC.Document document = gmVar.document;
            if (document == null) {
                i = ((e) ov1Var).currentAccount;
                document = vl.e(i, documentId);
            }
            if (document != null && (i1 = z77.i1(document)) != null) {
                nv6.d0(dgc.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                tz3 tz3Var = new tz3(ov1Var, ov1Var.getParentActivity(), ov1Var.Da, arrayList);
                lz3 lz3Var = tz3Var.l1;
                lz3Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(lz3Var);
                lz3Var.w = imageReceiver;
                if (lz3Var.d) {
                    imageReceiver.I();
                }
                lz3Var.x = true;
                lz3Var.y.e(true, 1.0f);
                lz3Var.w.Z(iq5.b(document), "140_140", iq5.c(ud4.x(document.thumbs, 90, false, null, false), document), "140_140", rq3.d(document.thumbs, etb.m6, 0.2f, true), 0L, null, null, 0);
                lz3Var.w.m0(7);
                ImageReceiver imageReceiver2 = lz3Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = lz3Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(lz3Var);
                boolean X7 = ov1Var.X7();
                tz3Var.g0 = X7;
                tz3Var.h = X7;
                ov1Var.showDialog(tz3Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean E(defpackage.yc2 r39, org.telegram.tgnet.TLRPC.TodoItem r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.E(yc2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (yc2Var != null && document != null) {
            ov1 ov1Var = this.a;
            if (ov1Var.getParentLayout() != null && Z1(yc2Var)) {
                boolean J3 = z77.J3(document);
                yc2Var.setScrimBlockBounds(rectF);
                hx5 K = hx5.K(ov1Var, yc2Var);
                if (J3) {
                    i = 2131745629;
                } else {
                    i = 2131745649;
                }
                K.b(2131232122, ue6.M0(i, null), new co1(this, yc2Var, document, (byte) 6), false);
                K.p = new ju1(yc2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void F0(defpackage.yc2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.F0(yc2):void");
    }

    @Override
    public final void G(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.f6(true);
        ov1 ov1Var = this.a;
        ov1Var.getMessagesStorage().Z1(z77.B0(messageObject.k), messageObject.k);
        ov1Var.getMessagesController().j4.g(messageObject, true, false);
        f(yc2Var, true, false, true);
    }

    @Override
    public final void H(defpackage.yc2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.H(yc2, int, float, float, boolean):void");
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
        wn5 wn5Var;
        int i;
        long j;
        int i2;
        wn5 wn5Var2;
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() != null && tLObject != null) {
            wn5Var = ((e) ov1Var).parentLayout;
            if (wn5Var != null) {
                wn5Var2 = ((e) ov1Var).parentLayout;
                if (((ActionBarLayout) wn5Var2).w()) {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            boolean z2 = tLObject instanceof TLRPC.Chat;
            if (z2) {
                bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
            } else if (tLObject instanceof TLRPC.User) {
                bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
            } else {
                return;
            }
            TLRPC.Chat chat = null;
            if (z && z2) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232587, 2, ov1Var.getResourceProvider(), ov1Var.getParentActivity());
                cub.h(etb.G8, ov1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                a8 a8Var = new a8(ov1Var.getParentActivity(), false, false);
                a8Var.j(ue6.M0(2131747528, null), 2131232096, null);
                a8Var.setMinimumWidth(160);
                a8Var.setOnClickListener(new f91(this, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(ov1Var.getParentActivity(), false, false);
                a8Var2.j(ue6.M0(2131746379, null), 2131232052, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, yc2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                ov1 ov1Var2 = new ov1(bundle);
                ov1Var2.ia = true;
                ov1Var.presentFragmentAsPreviewWithMenu(ov1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                ov1Var.p5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (ae2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) ov1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) ov1Var).currentAccount;
                ec4 ec4Var = new ec4(j2, j, 0, "open_channel", null, "channel_rec", null, bc4.g(i2), Utilities.b.nextLong());
                String i3 = bc4.i(i);
                if (i3 != null) {
                    bc4.e.postRunnable(new ub4(i3, ec4Var, (byte) 0));
                }
            }
            ov1Var.presentFragment(new ov1(bundle));
        }
    }

    @Override
    public final boolean J0(yc2 yc2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean l3 = z77.l3(yc2Var.getMessageObject().k);
        ov1 ov1Var = this.a;
        if (l3) {
            TLRPC.Message message = yc2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = bh3.n(peer2);
            p31 b0 = p31.b0(ov1Var);
            i2 = ((e) ov1Var).currentAccount;
            b0.Q(2131624115, 36, gl.T2(ue6.a0(null, null, 2131743730, bh3.k(i2, n)))).k(true);
            return false;
        } else if (!yc2Var.getMessageObject().q()) {
            TLRPC.Message message2 = yc2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = bh3.n(peer);
            p31 b02 = p31.b0(ov1Var);
            i = ((e) ov1Var).currentAccount;
            b02.Q(2131624115, 36, gl.T2(ue6.a0(null, null, 2131743731, bh3.k(i, n2)))).k(true);
            return false;
        } else if (!ov1Var.getUserConfig().p()) {
            p31.b0(ov1Var).Q(2131624213, 36, gl.O2(ue6.M0(2131743707, null), -1, 2, new hu1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = ae2.M(ov1Var.e, ov1Var.s8, true);
            final oca sendMessagesHelper = ov1Var.getSendMessagesHelper();
            final z77 messageObject = yc2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(z77.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(z77.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    oca ocaVar = oca.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final vi7 messagesStorage = ocaVar.getMessagesStorage();
                        z77 z77Var = messageObject;
                        final long B0 = z77.B0(z77Var.k);
                        final int e1 = z77Var.e1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        zp3 zp3Var = messagesStorage.a;
                        final long j = M;
                        zp3Var.c(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.ai7.run():void");
                            }
                        });
                        ocaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    }
                    gl.d3(new z74(ocaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void J1(yc2 yc2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = yc2Var.getCurrentUser();
        ov1 ov1Var = this.a;
        if (gl.D1(ov1Var.getParentActivity()) && (chat = ov1Var.e) != null && currentUser != null && !ae2.V(chat)) {
            fg7 messagesController = ov1Var.getMessagesController();
            long j = ov1Var.e.id;
            long j2 = currentUser.id;
            fl6 fl6Var = (fl6) messagesController.q1.f(j);
            if (fl6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) fl6Var.f(j2);
            e(yc2Var, chatParticipant);
        }
    }

    @Override
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        ov1 ov1Var = this.a;
        if (!ov1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (ov1Var.getParentActivity() != null) {
                if (ov1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    as1 as1Var = ov1Var.a0;
                    z77 messageObject = yc2Var.getMessageObject();
                    z77 messageObject2 = yc2Var.getMessageObject();
                    qq1 qq1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    x01 x01Var = ov1Var.tc;
                    if (x01Var != null) {
                        x01Var.a(true);
                        ov1Var.tc = null;
                    }
                    if (str != null && yc2Var.getMessageObject() != null) {
                        qq1Var = new qq1(ov1Var, yc2Var.getMessageObject().e1(), str, yc2Var, (byte) 1);
                        ov1Var.tc = qq1Var;
                    } else {
                        ov1Var.tc = null;
                    }
                    as1Var.v0(keyboardButtonProto, messageObject, messageObject2, qq1Var);
                }
            }
        }
    }

    @Override
    public final void L1(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        ov1 ov1Var = this.a;
        ov1Var.v5 = messageObject;
        ov1Var.C7();
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        g02 g02Var;
        String str;
        ov1 ov1Var = this.a;
        if (!z && (g02Var = ov1Var.c4) != null) {
            z77 messageObject = yc2Var.getMessageObject();
            if (characterStyle instanceof odc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof mq4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            g02Var.b(messageObject, str);
        }
        ov1Var.m6(characterStyle, z, yc2Var.getMessageObject(), yc2Var);
    }

    @Override
    public final void M0(yc2 yc2Var) {
        int i;
        int i2;
        mr1 mr1Var;
        z77 primaryMessageObject = yc2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            ov1 ov1Var = this.a;
            jr1 jr1Var = ov1Var.A0;
            if (jr1Var != null && (mr1Var = ov1Var.C0) != null && mr1Var.y < 0) {
                for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = ov1Var.A0.getChildAt(childCount);
                    ov1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof yc2) {
                            if (((yc2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = ov1Var.h7(childAt);
                                break;
                            }
                        } else if (childAt instanceof rl1) {
                            i2 = ov1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            ov1Var.Yc(primaryMessageObject, false);
            kj5 kj5Var = ov1Var.P1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            if (i >= 0 && yc2Var.getCurrentMessagesGroup() == null) {
                ov1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final si8 M1() {
        return this.a.Va;
    }

    @Override
    public final boolean N() {
        ov1 ov1Var = this.a;
        if (!rgc.B(ov1Var.f) && !rgc.D(ov1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(yc2 yc2Var, float f, float f2) {
        this.a.Y5(yc2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void N1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ml2(str2, str, false), 0, spannableString.length(), 33);
        gl.g(spannableString);
        p31.b0(this.a).i(ue6.M0(2131751979, null)).j();
    }

    @Override
    public final int O() {
        return this.a.g4;
    }

    @Override
    public final boolean O1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.O1(long):boolean");
    }

    @Override
    public final void P(yc2 yc2Var) {
        z77 primaryMessageObject = yc2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Yc(primaryMessageObject, false);
    }

    @Override
    public final String P0(yc2 yc2Var) {
        ov1 ov1Var;
        int i;
        if (yc2Var.getMessageObject() != null && (i = (ov1Var = this.a).pc) != 0 && i == yc2Var.getMessageObject().e1() && ov1Var.qc == 3) {
            return ov1Var.sc;
        }
        return null;
    }

    @Override
    public final void P1(yc2 yc2Var, b88 b88Var) {
        TLRPC.Message message;
        if (yc2Var == null) {
            b88Var.run();
            return;
        }
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.n4() || messageObject.Y2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        b88Var.run();
    }

    @Override
    public final int Q(yc2 yc2Var) {
        nl8 nl8Var;
        ov1 ov1Var = this.a;
        if (ov1Var.wd.f && (nl8Var = ov1Var.Cd) != null && nl8Var.n == yc2Var && nl8Var.a.getWidth() > 0) {
            return ov1Var.Cd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void Q0(yc2 yc2Var) {
        float f;
        if (yc2Var.getMessageObject().y3()) {
            T0();
            return;
        }
        ov1 ov1Var = this.a;
        if (!ov1Var.A3 && ov1Var.A0 != null && ov1Var.getParentActivity() != null && ov1Var.fragmentView != null) {
            if (ov1Var.J2 == null) {
                int indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U);
                if (indexOfChild != -1) {
                    kj5 x4 = ov1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    ov1Var.J2 = x4;
                    x4.u(ue6.M0(2131749075, null));
                } else {
                    return;
                }
            }
            z77 messageObject = yc2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = yc2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (yc2Var.getMeasuredHeight() - Math.max(0, yc2Var.getBottom() - ((View) yc2Var.getParent()).getMeasuredHeight())) - gl.M(50.0f);
                } else {
                    float M = gl.M(22.0f);
                    if (!messageObject.O3() && yc2Var.w9 && yc2Var.h9 != null) {
                        f = gl.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (ov1Var.w7(yc2Var, f) > gl.M(80.0f)) {
                    ov1Var.J2.x(ov1Var.v7(yc2Var, yc2Var.getForwardNameCenterX()), ov1Var.w7(yc2Var, f) - gl.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void Q1(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.X5();
            messageObject.M1 = true;
            yc2Var.J1();
            yc2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void R(yc2 yc2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() != null) {
            if (ov1Var.wa == null) {
                b69 b69Var = new b69(ov1Var.getParentActivity());
                ov1Var.wa = b69Var;
                ov1Var.m1.addView(b69Var, vxe.e(-1, -1, 48));
            }
            b69 b69Var2 = ov1Var.wa;
            HashMap hashMap = b69Var2.a;
            ArrayList arrayList = b69Var2.c;
            arrayList.clear();
            int i = b69Var2.d;
            dgc h = dgc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = nv6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && fg7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = fg7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !bh3.B(j3)) {
                        if (bh3.D(dialog.id)) {
                            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !rgc.v(X1) && !rgc.z(X1) && !rgc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !ae2.r0(M0) && ((!M0.gigagroup || ae2.N(M0)) && (!ae2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String b = b69.b(yc2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && bh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                a69 a69Var = new a69(b69Var2, yc2Var, arrayList5, new b49(b69Var2, b, (byte) 10));
                a69Var.setBounds(0, 0, b69Var2.getMeasuredWidth(), b69Var2.getMeasuredHeight());
                a69Var.setCallback(b69Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, a69Var);
                }
            }
        }
    }

    @Override
    public final xv1 S() {
        return this.a.Jc;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        z77 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (yc2Var != null && pageBlock != null) {
            ov1 ov1Var = this.a;
            if (ov1Var.getParentActivity() != null && (messageObject = yc2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    xo9 xo9Var = (xo9) arrayList2.get(i);
                    if (xo9Var instanceof kp9) {
                        arrayList.add(((kp9) xo9Var).t0);
                    } else if (xo9Var instanceof wp9) {
                        arrayList.add(((wp9) xo9Var).t0);
                    } else if (xo9Var instanceof cp9) {
                        ArrayList arrayList3 = ((cp9) xo9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((ro9) obj).b);
                        }
                    } else if (xo9Var instanceof op9) {
                        ArrayList arrayList4 = ((op9) xo9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((ro9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, ov1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new fu1(ov1Var, arrayList), null, 0L, 0L, 0L, true, new eu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void T(z77 z77Var) {
        this.a.s.put(z77Var, Boolean.TRUE);
    }

    @Override
    public final void T0() {
        ov1 ov1Var = this.a;
        ov1Var.i6();
        UndoView undoView = ov1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, ov1Var.l6, null);
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        rq1 rq1Var;
        int i;
        xh7 xh7Var;
        z77 messageObject = yc2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            ov1 ov1Var = this.a;
            x01 x01Var = ov1Var.tc;
            if (x01Var != null) {
                x01Var.a(true);
                ov1Var.tc = null;
            }
            if (yc2Var.getMessageObject() == null) {
                ov1Var.tc = null;
                rq1Var = null;
            } else {
                rq1Var = new rq1(ov1Var, yc2Var.getMessageObject().e1(), yc2Var, (byte) 1);
                ov1Var.tc = rq1Var;
            }
            i = ((e) this.a).currentAccount;
            j2b v = j2b.v(i, false);
            Objects.requireNonNull(rq1Var);
            no1 no1Var = new no1(rq1Var, (byte) 10);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            atb F = j2b.F();
            if (messageObject != null && context != null) {
                long B0 = z77.B0(messageObject.k);
                int e1 = messageObject.e1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = fg7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = e1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = ix0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                xh7Var = new xh7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new mu0(v, messageObject, tL_inputInvoiceMessage, no1Var, (byte) 22)), (byte) 18);
            } else {
                xh7Var = null;
            }
            if (xh7Var != null) {
                rq1Var.b = xh7Var;
                rq1Var.d();
                return;
            }
            return;
        }
        TLRPC.Message message = messageObject.k;
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            ArrayList arrayList = new ArrayList();
            int i2 = -1;
            for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                    if (tL_messageExtendedMedia == messageExtendedMedia) {
                        i2 = arrayList.size();
                    }
                    TLRPC.TL_message O5 = ov1.O5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        O5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        O5.attachPath = message.attachPath;
                    }
                    O5.media = tL_messageExtendedMedia.media;
                    O5.noforwards = true;
                    arrayList.add(new z77(messageObject.K1, O5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                ov1 ov1Var2 = this.a;
                r0.T1(null, ov1Var2, ov1Var2.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
            }
        }
    }

    @Override
    public final void U0(yc2 yc2Var) {
        ov1 ov1Var = this.a;
        if (!ov1Var.getMessagesController().g5()) {
            hd hdVar = new hd(3, null, ov1Var.getParentActivity());
            hdVar.q(200L);
            ov1Var.getMessagesController().R0(new et(this, hdVar, yc2Var, (byte) 10));
            return;
        }
        if (yc2Var.getMessageObject() != null) {
            yc2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        yc2Var.K3();
    }

    @Override
    public final boolean U1(z77 z77Var) {
        return !this.a.s.containsKey(z77Var);
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(yc2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        ov1 ov1Var = this.a;
        aVar = ((e) ov1Var).actionBar;
        boolean z = true;
        if (!aVar.C() && !ov1Var.b8()) {
            if (yc2Var != null && yc2Var.getMessageObject() != null && yc2Var.getMessageObject().q4()) {
                t1(yc2Var, 10);
                return;
            }
            if (!ae2.c0(ov1Var.e) && !ov1Var.j8()) {
                z = false;
            }
            o(user, z);
            return;
        }
        ov1Var.Ra(yc2Var, f, f2, true);
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        z77 messageObject;
        if (chat == null) {
            return;
        }
        ov1 ov1Var = this.a;
        aVar = ((e) ov1Var).actionBar;
        if (!aVar.C() && !ov1Var.b8()) {
            if (!z && chat.signature_profiles && (messageObject = yc2Var.getMessageObject()) != null && z77.B0(messageObject.k) != 1271266957) {
                ov1Var.Ea(bh3.n(messageObject.k.from_id));
                return;
            } else {
                j(yc2Var, chat, i, z);
                return;
            }
        }
        ov1Var.Ra(yc2Var, f, f2, true);
    }

    @Override
    public final void X0(yc2 yc2Var) {
        z77 z77Var;
        long j;
        int i;
        ArrayList arrayList;
        xf2 xf2Var;
        u77 u77Var;
        int i2;
        ov1 ov1Var = this.a;
        b69 b69Var = ov1Var.wa;
        if (b69Var != null) {
            HashMap hashMap = b69Var.a;
            a69 a69Var = (a69) hashMap.get(b69.b(yc2Var));
            h31 h31Var = null;
            if (a69Var != null) {
                z77Var = a69Var.F;
            } else {
                z77Var = null;
            }
            a69 a69Var2 = (a69) ov1Var.wa.a.get(b69.b(yc2Var));
            if (a69Var2 != null && (i2 = a69Var2.S) != -1) {
                j = a69Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (z77Var != null && j != 0) {
                Activity parentActivity = ov1Var.getParentActivity();
                i = ((e) ov1Var).currentAccount;
                boolean z = false;
                if (!ij.h(parentActivity, i, j, false)) {
                    if (z77Var.c1() != 0 && (u77Var = (u77) ov1Var.P6.f(z77Var.c1())) != null) {
                        arrayList = u77Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = nf4.u(z77Var);
                    }
                    if (j == dgc.h(dgc.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    xf2 xf2Var2 = new xf2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        xf2Var2.run();
                        xf2Var = null;
                    } else {
                        xf2Var = xf2Var2;
                    }
                    h31Var = p31.v(ov1Var.getParentActivity(), ov1Var, null, 1, j2, 1, ov1Var.getThemedColor(etb.wj), ov1Var.getThemedColor(etb.yj), 5000, false, xf2Var);
                    h31Var.k = true;
                    h31Var.k(h31Var.e instanceof s21);
                }
            }
            a69 a69Var3 = (a69) hashMap.get(b69.b(yc2Var));
            if (a69Var3 != null) {
                if (h31Var == null) {
                    a69Var3.S = -1;
                    a69Var3.d();
                    return;
                }
                l21 l21Var = h31Var.e;
                if (!(l21Var instanceof o21)) {
                    a69Var3.d();
                    return;
                }
                o21 o21Var = (o21) l21Var;
                a69Var3.X = o21Var;
                o21Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = a69Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(a69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        ov1 ov1Var = this.a;
        ov1Var.getSendMessagesHelper().m0(true, yc2Var.getMessageObject(), keyboardInlineButton, null, null, ov1Var);
    }

    @Override
    public final void Y(int i) {
        CharSequence O2;
        int i2;
        SpannableStringBuilder T2;
        int i3;
        ov1 ov1Var = this.a;
        try {
            if (i == 0) {
                ov1Var.t5();
                zs1 zs1Var = ov1Var.O3;
                if (zs1Var != null) {
                    zs1Var.l(0L, 84, null, new hu1(this, (byte) 1));
                    ov1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = ue6.x(ov1Var.getMessagesController().I3, true);
                if (ov1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) ov1Var).currentAccount;
                    T2 = gl.T2(ue6.G(z7c.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) ov1Var).currentAccount;
                    T2 = gl.T2(ue6.G(z7c.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                p31.b0(ov1Var).G(2131624297, 6, T2).k(true);
                ov1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = ue6.x(ov1Var.getMessagesController().I3, true);
                p31 b0 = p31.b0(ov1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) gl.T2(ue6.G(ov1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    O2 = gl.O2(ue6.M0(2131743613, null), -1, 0, new hu1(this, (byte) 2), null);
                } else if (ov1Var.getMessagesController().I3 <= 0) {
                    O2 = "";
                } else {
                    O2 = gl.O2(ue6.a0(null, null, 2131743612, x2), -1, 0, new hu1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(O2);
                b0.getClass();
                o21 o21Var = new o21(b0.X(), b0.c);
                o21Var.g(2131624297, 36, 36, new String[0]);
                if (append2 != null) {
                    String charSequence = append2.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append2.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append2.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                o21Var.b.setText(append2);
                o21Var.b.setSingleLine(false);
                o21Var.b.setMaxLines(6);
                b0.b(o21Var, 7000).k(true);
                jx0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean Y1(yc2 yc2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        ic0 b;
        int i2;
        es1 es1Var;
        ds1 ds1Var;
        if (!i()) {
            return false;
        }
        ov1 ov1Var = this.a;
        if (ov1Var.e != null && (((es1Var = ov1Var.d1) == null || es1Var.getVisibility() != 0) && ((ds1Var = ov1Var.T) == null || ds1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = ov1Var.e;
        if (chat != null && ((ov1Var.s4 == 0 || ov1Var.x4) && (!ae2.T(chat) || ov1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        oc0[] oc0VarArr = new oc0[r2 + 2 + r4];
        oc0VarArr[0] = oc0.d;
        oc0VarArr[1] = oc0.h;
        if (r2 != 0) {
            oc0VarArr[2] = oc0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            oc0VarArr[c] = oc0.r;
        }
        TLRPC.UserFull Y1 = ov1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) ov1Var).classGuid;
            b = ic0.b(user, i, oc0VarArr);
        } else {
            b = ic0.c(user, Y1, oc0VarArr);
            if (!wj4.j(b)) {
                i2 = ((e) ov1Var).classGuid;
                b = ic0.b(user, i2, oc0VarArr);
            }
        }
        if (wj4.j(b)) {
            wj4.t().J((ViewGroup) ov1Var.fragmentView, ov1Var.Da, b, new he(this, yc2Var, user, (byte) 15));
            return true;
        }
        hx5 K = hx5.K(ov1Var, yc2Var);
        K.b(2131232274, ue6.M0(2131747503, null), new Runnable(this) {
            public final yu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                yu1 yu1Var = this.b;
                switch (b2) {
                    case 0:
                        yu1Var.o(user2, false);
                        return;
                    case 1:
                        yu1Var.c(user2);
                        return;
                    default:
                        yu1Var.a.Ca(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232121, ue6.M0(2131745319, null), new co1(this, yc2Var, user, (byte) 7), false);
        K.l(2131232230, ue6.M0(2131748355, null), new Runnable(this) {
            public final yu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                yu1 yu1Var = this.b;
                switch (b2) {
                    case 0:
                        yu1Var.o(user2, false);
                        return;
                    case 1:
                        yu1Var.c(user2);
                        return;
                    default:
                        yu1Var.a.Ca(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232362, ue6.M0(2131753743, null), new Runnable(this) {
            public final yu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                yu1 yu1Var = this.b;
                switch (b2) {
                    case 0:
                        yu1Var.o(user2, false);
                        return;
                    case 1:
                        yu1Var.c(user2);
                        return;
                    default:
                        yu1Var.a.Ca(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -gl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final boolean Z() {
        if (this.a.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void Z0(defpackage.yc2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.Z0(yc2):void");
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        z77 messageObject;
        if (yc2Var == null) {
            messageObject = null;
        } else {
            messageObject = yc2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            ov1 ov1Var = this.a;
            if (ov1Var.g4 != 1 && !ov1Var.Z7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        ov1 ov1Var = this.a;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            CharSequence fieldText = as1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = ae2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                ov1Var.a0.setFieldText(spannableStringBuilder);
                gl.e3(new hu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        ov1 ov1Var;
        int i;
        if (yc2Var.getMessageObject() != null && (i = (ov1Var = this.a).pc) != 0 && i == yc2Var.getMessageObject().e1() && ov1Var.qc == 1) {
            return ov1Var.rc;
        }
        return null;
    }

    @Override
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        ov1 ov1Var = this.a;
        aVar = ((e) ov1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) ov1Var).actionBar;
            if (!aVar2.C() && !ov1Var.b8()) {
                z = ((e) ov1Var).inPreviewMode;
                if (!z) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null) {
            int a = en8.a(messageObject);
            boolean a2 = bzd.a(a, 7);
            ov1 ov1Var = this.a;
            if (a2) {
                p31.b0(ov1Var).Q(2131624007, 36, en8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                ov1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                yc2Var.a0(true);
            } else if (ov1Var.getParentActivity() != null) {
                if (ov1Var.C2 == null) {
                    int indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    kj5 x4 = ov1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    ov1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<xc2> pollButtons = yc2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        xc2 xc2Var = pollButtons.get(i4);
                        float y = ((yc2Var.getY() + xc2Var.b) - gl.M(4.0f)) - ov1Var.R9;
                        ov1Var.F2 = gl.M(13.3f) + xc2Var.a;
                        int A = m00.A(6.0f, xc2Var.b, i3);
                        ov1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = ov1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        ov1Var.A0.A0(0, (int) f, null);
                        ov1Var.E2 = yc2Var;
                        return;
                    }
                }
                ov1Var.pc(yc2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        ov1 ov1Var = this.a;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            CharSequence fieldText = as1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = rgc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(nf4.p(rgc.k(user, false), " "));
                spannableString.setSpan(new odc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            ov1Var.a0.setFieldText(spannableStringBuilder);
            gl.e3(new hu1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void d() {
        this.a.m1.getClass();
    }

    @Override
    public final boolean d0() {
        boolean z;
        ov1 ov1Var = this.a;
        if (!ov1Var.b8()) {
            z = ((e) ov1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d2(yc2 yc2Var, float f, float f2) {
        z77 messageObject = yc2Var.getMessageObject();
        int i = messageObject.D;
        ov1 ov1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(ov1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(bh3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
                hd hdVar = new hd(3, null, ov1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = ov1Var.getMessagesController().l4.F3.f();
                hdVar.setOnCancelListener(new st0(this, ov1Var.getConnectionsManager().sendRequest(getgroupcall, new tn0(this, hdVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                hdVar.q(600L);
                return;
            }
            TLRPC.User user = ov1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = ov1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                gqc.m(user, I4, i2, ov1Var.getParentActivity(), ov1Var.getMessagesController().Y1(ov1Var.f.id), ov1Var.getAccountInstance());
                return;
            }
            return;
        }
        ov1Var.Y5(yc2Var, true, false, f, f2, messageObject.I3(), false, false);
    }

    public final void e(yc2 yc2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        atb atbVar;
        TLRPC.User currentUser = yc2Var.getCurrentUser();
        ov1 ov1Var = this.a;
        ov1Var.getUserConfig().f();
        if (gl.D1(ov1Var.getParentActivity()) && (chat = ov1Var.e) != null && currentUser != null && !ae2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == ov1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = channelParticipant.rank;
            } else if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    z5 = true;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant2.promoted_by == ov1Var.getUserConfig().e()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z6 = z4;
                boolean z7 = z5;
                Activity parentActivity = ov1Var.getParentActivity();
                i = ((e) ov1Var).currentAccount;
                atbVar = ((e) ov1Var).resourceProvider;
                wob.b(parentActivity, i, -ov1Var.e.id, currentUser, str2, z6, z7, z3, atbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == ov1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (ae2.T(ov1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                ov1Var.getMessagesController();
                tL_channels_getParticipant.channel = fg7.i1(ov1Var.e);
                tL_channels_getParticipant.participant = ov1Var.getMessagesController().j1(currentUser.id);
                ov1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new hc((byte) 0), new tf2(this, yc2Var, (byte) 7));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = ov1Var.getParentActivity();
            i = ((e) ov1Var).currentAccount;
            atbVar = ((e) ov1Var).resourceProvider;
            wob.b(parentActivity2, i, -ov1Var.e.id, currentUser, str2, z62, z72, z3, atbVar);
        }
    }

    @Override
    public final void e0(z77 z77Var) {
        if (z77.K4(z77Var.k)) {
            this.a.Eb(z77Var, true);
        }
    }

    public final void f(yc2 yc2Var, boolean z, boolean z2, boolean z3) {
        z77 primaryMessageObject;
        int i;
        int i2;
        mr1 mr1Var;
        if (yc2Var == null || (primaryMessageObject = yc2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        ov1 ov1Var = this.a;
        jr1 jr1Var = ov1Var.A0;
        if (jr1Var != null && (mr1Var = ov1Var.C0) != null && mr1Var.y < 0) {
            for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = ov1Var.A0.getChildAt(childCount);
                ov1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof yc2) {
                        if (((yc2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = ov1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof rl1) {
                        i2 = ov1Var.h7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && yc2Var.getCurrentMessagesGroup() == null) {
            mr1 mr1Var2 = ov1Var.C0;
            if (z3) {
                ov1Var.A0.getClass();
                mr1Var2.h1(RecyclerView.S(yc2Var), yc2Var.getTop() - ((int) ov1Var.R9), false);
            } else {
                mr1Var2.g1(i, i2);
            }
        }
        ov1Var.c1 = z2;
        ov1Var.Yc(primaryMessageObject, false);
        ov1Var.c1 = false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void g2() {
        this.a.P7();
    }

    @Override
    public final void h() {
        a.t();
        boolean z = r11.a;
        a.q();
        y01.u(this.a.getParentActivity(), r11.g);
    }

    @Override
    public final void h0(String str) {
        ov1 ov1Var = this.a;
        es1 es1Var = ov1Var.d1;
        if (es1Var == null || es1Var.getVisibility() != 0) {
            ds1 ds1Var = ov1Var.T;
            if ((ds1Var == null || ds1Var.getVisibility() != 0) && ov1Var.a0 != null && str != null && str.length() > 0) {
                as1 as1Var = ov1Var.a0;
                as1Var.setFieldText("@" + str + " ");
                ov1Var.a0.o1();
            }
        }
    }

    public final boolean i() {
        ov1 ov1Var = this.a;
        if (!rgc.D(ov1Var.f)) {
            TLRPC.Chat chat = ov1Var.e;
            if (chat != null) {
                if (ae2.T(chat) && !ov1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
        boolean z = yc2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        ov1 ov1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) yc2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (ov1Var.l6 != j) {
                ov1Var.presentFragment(ov1.ga(j));
            } else {
                ov1Var.p1.e(false, false);
            }
        }
        if (yc2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            ov1Var.presentFragment(ProfileActivity.Q2(((TLRPC.TL_messageMediaGiveawayResults) yc2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void i1(yc2 yc2Var, float f, float f2) {
        a69 a69Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        b69 b69Var = this.a.wa;
        if (b69Var != null && (a69Var = (a69) b69Var.a.get(b69.b(yc2Var))) != null) {
            x59[] x59VarArr = a69Var.x;
            RectF rectF = a69Var.r;
            if (a69Var.N) {
                float f4 = (f - rectF.left) + a69Var.V;
                float f5 = (f2 - rectF.top) + a69Var.W;
                int floor = (int) Math.floor((f4 - (gl.M(9.0f) - (gl.M(11.0f) / 2.0f))) / gl.M(53.0f));
                if ((-gl.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = bze.b(floor, 0, x59VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (a69Var.S != i) {
                    a69Var.a.performHapticFeedback(3, 1);
                    a69Var.S = i;
                    for (int i2 = 0; i2 < x59VarArr.length; i2++) {
                        x59 x59Var = x59VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (x59Var.p != z) {
                            ValueAnimator valueAnimator = x59Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            x59Var.p = z;
                            float f7 = x59Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            x59Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            x59Var.n.addUpdateListener(x59Var);
                            x59Var.n.setInterpolator(z59.a);
                            x59Var.n.start();
                        }
                        x59 x59Var2 = x59VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (x59Var2.m != z2) {
                            ValueAnimator valueAnimator2 = x59Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            x59Var2.m = z2;
                            float f8 = x59Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            x59Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            x59Var2.k.addUpdateListener(x59Var2);
                            x59Var2.k.setInterpolator(z59.a);
                            x59Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void i2(yc2 yc2Var) {
        ov1 ov1Var = this.a;
        ov1Var.Wa.k(yc2Var, ov1Var, true);
        ov1Var.A0.M0(false);
    }

    public final void j(defpackage.yc2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.j(yc2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    public final void k(yc2 yc2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, yc2Var.getMessageObject(), null)) {
                eVar.presentFragment(new ov1(bundle));
            }
        }
    }

    @Override
    public final void k0(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = ue6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = ue6.M0(2131746311, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            z77.d(spannableStringBuilder, false);
            u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
            ov1 ov1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((r77) arrayList.get(i)).l & 1) != 0) {
                        z77 z77Var = (z77) currentMessagesGroup.d.get(i);
                        if (z77Var != messageObject) {
                            int childCount = ov1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = ov1Var.A0.getChildAt(i2);
                                if (childAt instanceof yc2) {
                                    yc2 yc2Var2 = (yc2) childAt;
                                    if (z77Var.T(yc2Var2.getMessageObject())) {
                                        yc2Var = yc2Var2;
                                    }
                                }
                            }
                            messageObject = z77Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            ov1Var.kc(messageObject, spannableStringBuilder, 1);
            yc2Var.J3(1, false, true);
        }
    }

    @Override
    public final void k1(yc2 yc2Var) {
        nl8 nl8Var = this.a.Cd;
        if (nl8Var != null && nl8Var.n == yc2Var) {
            nl8Var.x.getClass();
        }
    }

    @Override
    public final void l(yc2 yc2Var) {
        ov1 ov1Var = this.a;
        ov1Var.getNotificationCenter().k(or7.o3, Long.valueOf(ov1Var.l6), yc2Var);
    }

    @Override
    public final boolean l0(defpackage.yc2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.l0(yc2, boolean):boolean");
    }

    @Override
    public final boolean l1() {
        ov1 ov1Var = this.a;
        if (ov1Var.m1.getMeasuredWidth() > ov1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
        f(yc2Var, z, true, z2);
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        boolean z;
        boolean z2;
        int i9;
        atb atbVar;
        atb atbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        z77 messageObject = yc2Var.getMessageObject();
        TLRPC.MessageMedia m1 = z77.m1(messageObject);
        if (messageMedia != null && messageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                x1(yc2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            ov1 ov1Var = this.a;
            if (geoPoint != null) {
                if (gl.I1(ov1Var)) {
                    ag6 ag6Var = new ag6(3);
                    atbVar2 = ((e) ov1Var).resourceProvider;
                    ag6Var.setResourceProvider(atbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = ov1Var.getMessagesController().y1(ov1Var.a());
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = messageMedia.geo;
                    String str = messageMedia.address;
                    if (str == null) {
                        if (pollAnswer != null && (tL_textWithEntities = pollAnswer.text) != null) {
                            str = tL_textWithEntities.text;
                        } else {
                            str = "";
                        }
                    }
                    tL_messageMediaGeo.address = str;
                    tL_message.media = tL_messageMediaGeo;
                    ag6Var.V0 = false;
                    ag6Var.G0(new z77(dgc.t0, tL_message, false, false));
                    ov1Var.presentFragment(ag6Var);
                }
            } else if (z77.N2(messageMedia.document)) {
                vx2.e().m(ov1Var.getParentActivity());
                vx2.e().l(new wu1(this, tL_messageMediaPoll, pollAnswer, yc2Var));
                vx2 e = vx2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (z77.H2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                z77 messageObject2 = yc2Var.getMessageObject();
                atbVar = ((e) ov1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, atbVar, 200);
            } else if (z77.J3(messageMedia.document)) {
                z77 z77Var = MediaController.z().v0;
                if (MediaController.z().H(messageObject) && z77Var != null) {
                    boolean z3 = z77Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.z().G()) {
                            MediaController.z().V(z77Var);
                            return;
                        } else {
                            MediaController.z().U(z77Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message O5 = ov1.O5(message);
                O5.media = messageMedia;
                O5.attachPath = yl8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) ov1Var).currentAccount;
                z77 z77Var2 = new z77(i8, O5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                z77Var2.m0 = z;
                arrayList.add(z77Var2);
                if (MediaController.z().H(messageObject)) {
                    MediaController.z().m(false, true, false, false);
                }
                MediaController.z().q0(arrayList, z77Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !z77.J4(document5)) {
                    i6 = ((e) ov1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    ve4 ve4Var = new ve4(i6, messageObject, document6, yl8.c(i, messageObject.k));
                    if (ve4Var.g) {
                        ud4.H(i6).g(document6);
                        ve4Var.a();
                        yc2Var.Z();
                        return;
                    } else if (!ve4Var.f) {
                        ud4.H(i6).Z(document6, messageObject, 2, 0);
                        ve4Var.a();
                        yc2Var.Z();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message O52 = ov1.O5(message2);
                        O52.media = messageMedia;
                        O52.attachPath = yl8.c(i, message2);
                        i7 = ((e) ov1Var).currentAccount;
                        z77 z77Var3 = new z77(i7, O52, false, true);
                        if (z77.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, ov1Var, ov1Var.Da);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (z77Var3.D != 0) {
                                j = ov1Var.l6;
                                j2 = ov1Var.d7;
                                j3 = ov1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(z77Var3, ov1Var, j, j2, j3, ov1Var.fb);
                            return;
                        }
                        try {
                            gl.s2(z77Var3, ov1Var.getParentActivity(), ov1Var.Da, false);
                            return;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            ov1Var.F4(z77Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || z77.J4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message O53 = ov1.O5(message3);
                    O53.media = messageMedia3;
                    O53.attachPath = yl8.c(-2, message3);
                    i5 = ((e) ov1Var).currentAccount;
                    arrayList3.add(new z77(i5, O53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || z77.J4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message O54 = ov1.O5(message3);
                    O54.media = messageMedia2;
                    O54.attachPath = yl8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    O54.message = pollResults2.solution;
                    O54.entities = pollResults2.solution_entities;
                    i4 = ((e) ov1Var).currentAccount;
                    arrayList3.add(new z77(i4, O54, false, true));
                    arrayList2.add(-3);
                }
                gyb.b(tL_messageMediaPoll.poll, ov1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || z77.J4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message O55 = ov1.O5(message3);
                        O55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        O55.message = tL_textWithEntities2.text;
                        O55.entities = tL_textWithEntities2.entities;
                        O55.attachPath = yl8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) ov1Var).currentAccount;
                        arrayList3.add(new z77(i3, O55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, ov1Var, ov1Var.Da);
                    PhotoViewer.r0().n1(arrayList3, i10, ov1Var.a(), 0L, 0L, ov1Var.gb);
                }
            }
        }
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ov1 ov1Var = this.a;
        if (!ov1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) hmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (ov1Var.getParentActivity() != null) {
                if (ov1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        yx0 yx0Var = new yx0(1, (atb) ov1Var.Da, (Context) ov1Var.getParentActivity(), false);
                        yx0Var.G();
                        yx0Var.O = str;
                        yx0Var.P = false;
                        yx0Var.Q = true;
                        CharSequence[] charSequenceArr = {ue6.M0(2131751724, null)};
                        nh nhVar = new nh(ov1Var, str, (byte) 3);
                        yx0Var.L = charSequenceArr;
                        yx0Var.K = nhVar;
                        ov1Var.showDialog(yx0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        ov1Var.oa(null, tL_inlineButtonTypeUrl.url, true, yc2Var, yc2Var.getMessageObject());
                        try {
                            yc2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean m1(z77 z77Var) {
        xt1 xt1Var;
        ov1 ov1Var = this.a;
        if (ov1Var.Ab == 0 || z77Var.e1() != ov1Var.Ab || z77.B0(z77Var.k) != ov1Var.l6 || ov1Var.g4 != 0) {
            if ((z77.B0(z77Var.k) == 1271266957 || ((xt1Var = ov1Var.D0) != null && xt1Var.O)) && ov1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean m2(int i) {
        boolean z;
        wn5 wn5Var;
        wn5 wn5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        ov1 ov1Var = this.a;
        z = ((e) ov1Var).inPreviewMode;
        if (z && ov1Var.ia) {
            wn5Var = ((e) ov1Var).parentLayout;
            if (wn5Var != null) {
                wn5Var2 = ((e) ov1Var).parentLayout;
                ((ActionBarLayout) wn5Var2).p();
            }
            return true;
        }
        return !b();
    }

    public final void n(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final boolean n1(yc2 yc2Var, int i) {
        ov1 ov1Var = this.a;
        if (ov1Var.pc != 0 && yc2Var.getMessageObject() != null && ov1Var.pc == yc2Var.getMessageObject().e1() && ov1Var.qc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        tm1 tm1Var;
        xf2 xf2Var;
        boolean z;
        atb atbVar;
        long j;
        d3a d3aVar;
        int i;
        boolean z2;
        int i2;
        e3a e3aVar;
        int i3;
        float f;
        kj5 kj5Var;
        int i4;
        g02 g02Var;
        boolean z3;
        long j2;
        g02 g02Var2;
        ArrayList arrayList = null;
        if (!z77Var.R4() && !z77Var.f4()) {
            if (!z77.Q4(z77Var.k) && !z77Var.g4()) {
                if (z77Var.I3()) {
                    MediaController z4 = MediaController.z();
                    ArrayList G = this.a.D0.G();
                    ov1 ov1Var = this.a;
                    long j3 = ov1Var.d7;
                    boolean z5 = !ov1Var.D0.O;
                    if (ov1Var.x4) {
                        long c = ov1Var.c();
                        z3 = z5;
                        j2 = c;
                    } else {
                        z3 = z5;
                        j2 = 0;
                    }
                    boolean q0 = z4.q0(G, z77Var, j3, z3, null, j2);
                    if (q0 && (g02Var2 = this.a.c4) != null) {
                        g02Var2.a(z77Var, "open_media", bc4.f(z77Var), null, true);
                    }
                    return q0;
                }
            } else {
                boolean V = MediaController.z().V(z77Var);
                MediaController z6 = MediaController.z();
                if (V) {
                    arrayList = this.a.j6(z77Var, false);
                }
                z6.u0(arrayList, false);
                if (V && (g02Var = this.a.c4) != null) {
                    g02Var.a(z77Var, "open_media", bc4.f(z77Var), null, true);
                }
                return V;
            }
        } else {
            f3a f3aVar = this.a.ya;
            if (f3aVar == null || f3aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!z77Var.O3()) {
                            p31.b0(this.a).w(2131232815, ue6.M0(2131743155, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new f3a(this.a.getParentActivity());
                f3a f3aVar2 = this.a.ya;
                if (!z77Var.O3()) {
                    tm1Var = this.a.Eb(z77Var, true);
                } else {
                    tm1Var = null;
                }
                if (!z77Var.O3()) {
                    xf2Var = this.a.Db(z77Var);
                } else {
                    xf2Var = null;
                }
                Activity activity = f3aVar2.a;
                d3a d3aVar2 = f3aVar2.c;
                f3aVar2.Y = tm1Var;
                f3aVar2.Z = xf2Var;
                e3a e3aVar2 = f3aVar2.O;
                if (e3aVar2 != null) {
                    d3aVar2.removeView(e3aVar2);
                    f3aVar2.O = null;
                }
                f3aVar2.P = yc2Var;
                z77 messageObject = yc2Var.getMessageObject();
                f3aVar2.N = messageObject;
                if (messageObject != null && messageObject.g4()) {
                    z = true;
                } else {
                    z = false;
                }
                f3aVar2.T = z;
                yc2 yc2Var2 = f3aVar2.P;
                if (yc2Var2 != null) {
                    atbVar = yc2Var2.getResourcesProvider();
                } else {
                    atbVar = null;
                }
                f3aVar2.M = atbVar;
                if (f3aVar2.P != null) {
                    f3aVar2.U = 0.0f;
                    f3aVar2.V = yc2Var.n;
                    if (yc2Var.getParent() instanceof View) {
                        View view = (View) yc2Var.getParent();
                        f3aVar2.U = view.getY() + f3aVar2.U;
                        f3aVar2.V = view.getY() + f3aVar2.V;
                    }
                    int width = f3aVar2.P.getWidth();
                    int height = f3aVar2.P.getHeight();
                    if (f3aVar2.T) {
                        height = Math.min(gl.M(360.0f), Math.min(width, gl.q.y));
                    }
                    f3aVar2.L = height - f3aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / gl.p);
                    j = 0;
                    int i5 = height;
                    d3aVar = d3aVar2;
                    e3a e3aVar3 = new e3a(f3aVar2, f3aVar2.getContext(), dgc.t0, f3aVar2.P.getResourcesProvider(), width, i5);
                    f3aVar2.O = e3aVar3;
                    f3aVar2.P.t0(e3aVar3);
                    f3aVar2.O.s0(f3aVar2.P);
                    f3aVar2.O.setDelegate(new mof((byte) 25));
                    e3a e3aVar4 = f3aVar2.O;
                    z77 z77Var2 = f3aVar2.N;
                    u77 currentMessagesGroup = f3aVar2.P.getCurrentMessagesGroup();
                    yc2 yc2Var3 = f3aVar2.P;
                    e3aVar4.z3(z77Var2, currentMessagesGroup, yc2Var3.G, yc2Var3.F, false, false);
                    if (!f3aVar2.T) {
                        y40 y40Var = new y40();
                        f3aVar2.W = y40Var;
                        e3a e3aVar5 = f3aVar2.O;
                        y40Var.i = e3aVar5;
                        e3aVar5.Jc = y40Var;
                        if (e3aVar5.getSeekBarWaveform() != null) {
                            s3a seekBarWaveform = f3aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = f3aVar2.s;
                            yc2 yc2Var4 = seekBarWaveform.n;
                            if (yc2Var4 != null) {
                                yc2Var4.invalidate();
                            }
                        }
                    }
                    f3aVar2.I = false;
                    d3aVar.addView(f3aVar2.O, new FrameLayout.LayoutParams(f3aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    d3aVar = d3aVar2;
                    i = 360;
                }
                TextureView textureView = f3aVar2.Q;
                if (textureView != null) {
                    d3aVar.removeView(textureView);
                    f3aVar2.Q = null;
                }
                if (f3aVar2.T) {
                    f3aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    f3aVar2.Q = textureView2;
                    d3aVar.addView(textureView2, 0, vxe.c(i, i));
                }
                rkc rkcVar = MediaController.z().j0;
                if (rkcVar != null) {
                    rkcVar.f0();
                }
                rkc rkcVar2 = f3aVar2.x;
                if (rkcVar2 != null) {
                    rkcVar2.f0();
                    f3aVar2.x.l0();
                    f3aVar2.x = null;
                }
                yc2 yc2Var5 = f3aVar2.P;
                if (yc2Var5 != null && yc2Var5.getMessageObject() != null) {
                    ud4.H(f3aVar2.P.getMessageObject().K1);
                    File J = ud4.J(f3aVar2.P.getMessageObject().F0());
                    if (J != null && !J.exists()) {
                        J = new File(J.getPath() + ".enc");
                    }
                    if (J == null || !J.exists()) {
                        ud4.H(f3aVar2.P.getMessageObject().K1);
                        J = ud4.O(f3aVar2.P.getMessageObject().k, false, true);
                        if (J != null && !J.exists()) {
                            J = new File(J.getPath() + ".enc");
                        }
                    }
                    if ((J == null || !J.exists()) && f3aVar2.P.getMessageObject().k.attachPath != null) {
                        J = new File(f3aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (J != null && J.exists()) {
                        rkc rkcVar3 = new rkc();
                        f3aVar2.x = rkcVar3;
                        rkcVar3.K = new jc9(f3aVar2, (byte) 8);
                        if (f3aVar2.W != null) {
                            rkcVar3.L = new bc9(f3aVar2, (byte) 9);
                        }
                        if (f3aVar2.T) {
                            rkcVar3.z0(f3aVar2.Q);
                        }
                        f3aVar2.x.i0(Uri.fromFile(J), "other");
                        f3aVar2.x.g0();
                        ku3 ku3Var = f3aVar2.F;
                        if (ku3Var != null) {
                            ku3Var.s = f3aVar2.x;
                            ku3Var.a();
                        }
                    }
                    ov1 ov1Var2 = this.a;
                    ov1Var2.showDialog(ov1Var2.ya);
                    return false;
                }
                kj5 kj5Var2 = f3aVar2.y;
                if (kj5Var2 != null) {
                    d3aVar.removeView(kj5Var2);
                    f3aVar2.y = null;
                }
                z77 z77Var3 = f3aVar2.N;
                if (z77Var3 != null && z77Var3.O3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z77 z77Var4 = f3aVar2.N;
                if (z77Var4 != null && z77.B0(z77Var4.k) != dgc.h(f3aVar2.N.K1).e()) {
                    kj5 kj5Var3 = new kj5(activity, 3);
                    f3aVar2.y = kj5Var3;
                    kj5Var3.q(true);
                    if (z2) {
                        long B0 = z77.B0(f3aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        z77 z77Var5 = f3aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = fg7.s1(z77Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = rgc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = fg7.s1(z77Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        kj5 kj5Var4 = f3aVar2.y;
                        if (f3aVar2.T) {
                            i4 = 2131743235;
                        } else {
                            i4 = 2131743156;
                        }
                        kj5Var4.u(gl.T2(ue6.a0(null, null, i4, str)));
                    } else {
                        kj5 kj5Var5 = f3aVar2.y;
                        if (f3aVar2.T) {
                            i3 = 2131743236;
                        } else {
                            i3 = 2131743157;
                        }
                        kj5Var5.u(gl.T2(ue6.M0(i3, null)));
                    }
                    f3aVar2.y.r(12.0f);
                    kj5 kj5Var6 = f3aVar2.y;
                    if (!z2 && !f3aVar2.P.G) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    kj5Var6.setPadding(gl.M(f), 0, 0, 0);
                    boolean z7 = f3aVar2.T;
                    kj5 kj5Var7 = f3aVar2.y;
                    if (z7) {
                        kj5Var7.p(0.5f, 0.0f);
                        kj5Var = f3aVar2.y;
                        kj5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        kj5Var7.p(0.0f, gl.M(34.0f));
                        kj5Var = f3aVar2.y;
                        kj5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    kj5Var.v(14.0f);
                    kj5 kj5Var8 = f3aVar2.y;
                    kj5Var8.h = kj5.a(kj5Var8.getText(), f3aVar2.y.getTextPaint());
                    boolean z8 = f3aVar2.T;
                    kj5 kj5Var9 = f3aVar2.y;
                    yc2 yc2Var6 = f3aVar2.P;
                    if (z8) {
                        d3aVar.addView(kj5Var9, vxe.d((int) ((yc2Var6.getWidth() / gl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((f3aVar2.P.getHeight() + f3aVar2.L) / gl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        d3aVar.addView(kj5Var9, vxe.d((int) ((yc2Var6.getWidth() / gl.p) * 0.6f), 150.0f, 17, ((((f3aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + f3aVar2.P.getBoundsLeft()) / gl.p) + 1.0f, ((-75.0f) - ((f3aVar2.P.getHeight() / gl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    f3aVar2.y.w();
                }
                TextView textView = f3aVar2.E;
                if (textView != null) {
                    d3aVar.removeView(textView);
                    f3aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                f3aVar2.E = textView2;
                textView2.setTextColor(-1);
                f3aVar2.E.setTypeface(gl.o());
                boolean o = etb.I.o();
                TextView textView3 = f3aVar2.E;
                if (o) {
                    textView3.setBackground(etb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(etb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                f3aVar2.E.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(6.0f));
                g4f.a(f3aVar2.E);
                TextView textView4 = f3aVar2.E;
                if (z2) {
                    i2 = 2131743161;
                } else {
                    i2 = 2131743158;
                }
                textView4.setText(ue6.M0(i2, null));
                f3aVar2.E.setOnClickListener(new b3a(f3aVar2, (byte) 1));
                d3aVar.addView(f3aVar2.E, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (e3aVar = f3aVar2.O) != null && e3aVar.getMessageObject() != null && f3aVar2.O.getMessageObject().k != null) {
                    f3aVar2.O.getMessageObject().k.media_unread = false;
                    f3aVar2.O.invalidate();
                }
                ov1 ov1Var22 = this.a;
                ov1Var22.showDialog(ov1Var22.ya);
                return false;
            }
        }
        return false;
    }

    public final void o(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                ov1 ov1Var = this.a;
                TLRPC.User user2 = ov1Var.f;
                if (user2 != null && user2.id == j && ov1Var.g4 == 0 && ov1Var.p1 != null) {
                    i3 = ((e) ov1Var).currentAccount;
                    if (cs0.f0(i3, user.id) != null) {
                        ov1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) ov1Var).currentAccount;
                    cs0 f0 = cs0.f0(i, user.id);
                    if (f0 != null) {
                        ov1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = ov1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.y3(i4);
                Activity parentActivity = ov1Var.getParentActivity();
                i2 = ((e) ov1Var).classGuid;
                gl.h3(parentActivity, i2);
                ov1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
        z77 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        ov1 ov1Var = this.a;
        kj5 kj5Var = ov1Var.P1;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
        if (ov1Var.getParentActivity() != null && (messageObject = yc2Var.getMessageObject()) != null && (R0 = messageObject.R0()) != null && R0.country != null) {
            try {
                str = new Locale("", R0.country).getDisplayCountry(ue6.D0().y);
            } catch (Exception e) {
                zd4.g(e, true);
                str = R0.country;
            }
            kj5 kj5Var2 = new kj5(ov1Var.getParentActivity(), 3);
            kj5Var2.q(true);
            kj5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            kj5Var2.d = -1L;
            kj5Var2.U = true;
            kj5Var2.e = true;
            kj5Var2.r(12.0f);
            ov1Var.P1 = kj5Var2;
            kj5Var2.r0 = new xj1(this, kj5Var2, (byte) 22);
            kj5Var2.u(gl.T2(ue6.a0(null, null, 2131750805, str)));
            ov1Var.P1.l(ov1Var.L);
            ov1Var.m1.addView(ov1Var.P1, vxe.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            ov1Var.m1.post(new oq1(this, yc2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
        f(yc2Var, z, false, false);
    }

    @Override
    public final void o2() {
        ov1 ov1Var = this.a;
        if (ov1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", ov1Var.l6);
            bundle.putInt("start_from", 10);
            ov1Var.presentFragment(new jp6(bundle, ov1Var.p1.getSharedMediaPreloader()));
            return;
        }
        p31.b0(ov1Var).Q(2131624213, 36, gl.O2(ue6.H(',', "UnlockSimilarChannelsPremium", ov1Var.getMessagesController().l4.a2.f()), -1, 0, new hu1(this, (byte) 4), null)).j();
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        BitmapDrawable bitmapDrawable;
        int i6;
        int i7;
        int i8;
        String str2;
        ic0 ic0Var;
        int i9;
        int i10;
        oc0 oc0Var;
        es1 es1Var;
        ds1 ds1Var;
        if (!i()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(ae2.K(chat, false));
        ov1 ov1Var = this.a;
        if (!isEmpty && ov1Var.e != null && (((es1Var = ov1Var.d1) == null || es1Var.getVisibility() != 0) && ((ds1Var = ov1Var.T) == null || ds1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = ov1Var.e;
        if (chat2 != null && ((ov1Var.s4 == 0 || ov1Var.x4) && (!ae2.T(chat2) || ov1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = ov1Var.e;
        if (chat3 != null && chat3.id == chat.id && !ov1Var.j8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        oc0[] oc0VarArr = new oc0[i3 + 1 + i + i2];
        oc0VarArr[0] = oc0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                oc0Var = oc0.e;
            } else {
                oc0Var = oc0.f;
            }
            oc0VarArr[1] = oc0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            oc0VarArr[i4] = oc0.n;
            i4++;
        }
        if (i2 != 0) {
            oc0VarArr[i4] = oc0.r;
        }
        TLRPC.ChatFull N0 = ov1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) ov1Var).classGuid;
            iq5 m = iq5.m(dgc.t0, 0, chat);
            iq5 m2 = iq5.m(dgc.t0, 1, chat);
            if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
                str = "b";
            } else {
                str = null;
            }
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                bitmapDrawable = chatPhoto.strippedBitmap;
            } else {
                bitmapDrawable = null;
            }
            i6 = i3;
            i7 = i;
            i8 = i2;
            str2 = null;
            ic0Var = new ic0(m, m2, null, str, null, null, bitmapDrawable, chat, oc0VarArr, new kc0(i5, or7.T, chat));
        } else {
            ic0Var = ic0.a(chat, N0, oc0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (wj4.j(ic0Var)) {
            wj4.t().J((ViewGroup) ov1Var.fragmentView, ov1Var.Da, ic0Var, new he(this, chat, yc2Var, (byte) 16));
            return true;
        }
        hx5 K = hx5.K(ov1Var, yc2Var);
        K.b(2131232274, ue6.M0(2131747503, str2), new ku1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232096;
            i10 = 2131747528;
        } else {
            i9 = 2131232121;
            i10 = 2131747516;
        }
        K.l(i9, ue6.M0(i10, str2), new co1(this, yc2Var, chat, (byte) 8), i6);
        K.l(2131232230, ue6.M0(2131748355, str2), new ku1(this, chat, (byte) 2), i7);
        K.l(2131232362, ue6.M0(2131753743, str2), new ku1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -gl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final hrb p2() {
        return this.a.w9;
    }

    @Override
    public final void q() {
        this.a.Cc();
    }

    @Override
    public final void q1(w77 w77Var) {
        StaticLayout staticLayout = w77Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = w77Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new ml2(w77Var.L, charSequence, false), 0, spannableString.length(), 33);
            gl.g(spannableString);
            p31.b0(this.a).i(ue6.M0(2131751979, null)).j();
        }
    }

    @Override
    public final void q2(yc2 yc2Var) {
        this.a.La(yc2Var);
    }

    @Override
    public final void r0(defpackage.yc2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.r0(yc2, float, float, boolean):void");
    }

    @Override
    public final void s0() {
        yc2 yc2Var;
        z77 messageObject;
        km m;
        ov1 ov1Var = this.a;
        if (!ov1Var.A3 && !wja.w0 && ov1Var.A0 != null && ov1Var.getParentActivity() != null && ov1Var.fragmentView != null) {
            kj5 kj5Var = ov1Var.I2;
            if (kj5Var != null) {
                if (kj5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U);
                if (indexOfChild != -1) {
                    kj5 x4 = ov1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    ov1Var.I2 = x4;
                    x4.d = 10000L;
                    x4.m(ov1Var.getParentActivity().getResources().getDrawable(2131232815).mutate());
                    ov1Var.I2.u(ue6.M0(2131753747, null));
                } else {
                    return;
                }
            }
            int childCount = ov1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ov1Var.A0.getChildAt(i);
                if ((childAt instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && z77.K4(messageObject.k) && (m = yc2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !ov1Var.I2.W) {
                    ImageReceiver photoImage = yc2Var.getPhotoImage();
                    float w7 = ov1Var.w7(yc2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) yc2Var.getParent();
                    float w72 = ov1Var.w7(yc2Var, -yc2Var.getTop());
                    if (w7 <= gl.M(80.0f)) {
                        continue;
                    } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        ov1Var.ac = yc2Var;
                        kj5 kj5Var2 = ov1Var.I2;
                        kj5Var2.r0 = new un1(ov1Var, (byte) 9);
                        kj5Var2.x(ov1Var.v7(yc2Var, yc2Var.getNoSoundIconCenterX()), w7, true);
                        wja.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        ov1 ov1Var = this.a;
        if (!rgc.w(ov1Var.f)) {
            TLRPC.Chat chat = ov1Var.e;
            if (chat != null && !ae2.V(chat) && (C0 = ov1Var.getMessagesController().C0(ov1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = ov1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return ue6.M0(2131743667, null);
            }
        }
        return null;
    }

    @Override
    public final boolean t0(defpackage.yc2 r49, org.telegram.tgnet.TLRPC.PollAnswer r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu1.t0(yc2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String M0;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage2;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        final boolean z;
        z77 messageObject = yc2Var.getMessageObject();
        boolean z2 = false;
        ru1 ru1Var = null;
        ru1 ru1Var2 = null;
        File file = null;
        ru1 ru1Var3 = null;
        ru1 ru1Var4 = null;
        if (i == 19) {
            x01 x01Var = this.a.tc;
            if (x01Var != null) {
                x01Var.a(true);
            }
            ov1 ov1Var = this.a;
            if (yc2Var.getMessageObject() != null) {
                ru1Var2 = new ru1(this, yc2Var, (byte) 2);
            }
            ov1Var.tc = ru1Var2;
            ov1 ov1Var2 = this.a;
            final x01 x01Var2 = ov1Var2.tc;
            final Activity parentActivity = ov1Var2.getParentActivity();
            final atb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            x01Var2.d();
            x01Var2.b = new fn0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b = jn0.b(messageObject);
            TLRPC.Chat M02 = fg7.s1(dgc.t0).M0(Long.valueOf(-messageObject.Z0()));
            if (M02 != null && ae2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            zn0.e(messageObject, new vhc(atomicBoolean, x01Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final x01 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final atb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (!this.a.get()) {
                        this.b.b();
                        boolean z3 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                        boolean z4 = this.c;
                        String str = this.d;
                        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                        Activity activity = this.f;
                        atb atbVar = this.g;
                        if (z3) {
                            jn0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, atbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            jn0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, atbVar);
                        }
                    }
                }
            }, new ym0(atomicBoolean, x01Var2, (byte) 0));
        } else if (i == 21) {
            a.t();
            boolean z3 = r11.a;
            a.q();
            y01.u(this.a.getParentActivity(), r11.g);
        } else if (i == 84) {
            this.a.Ka(yc2Var);
        } else if (i == 80) {
            ov1 ov1Var3 = this.a;
            pm pmVar = mn8.H1;
            if (ov1Var3.getParentActivity() != null) {
                ov1Var3.showDialog(new mn8(ov1Var3.getContext(), ov1Var3.getCurrentAccount(), messageObject, ov1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                g02 g02Var = this.a.c4;
                if (g02Var != null) {
                    String str = webPage2.url;
                    jc4 jc4Var = g02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(jc4Var.a) || uptimeMillis - jc4Var.b >= 1000) {
                        jc4Var.a = str;
                        jc4Var.b = uptimeMillis;
                        g02Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = fg7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            ov1 ov1Var4 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                ov1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File g1 = gl.g1();
                    g1.mkdirs();
                    file = new File(g1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                ov1Var4.showDialog(new bc8(ov1Var4, null, user2, null, file, pb8.h(str2, false), str4, str5, ov1Var4.Da));
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new ov1(rw6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = fg7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = psb.l(new StringBuilder("+"), user.phone, pb8.f());
                } else {
                    String str6 = z77.n1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = pb8.f().e(str6);
                    } else {
                        M0 = ue6.M0(2131747549, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new fv2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.q4()) {
                this.a.Y9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    x01 x01Var3 = this.a.tc;
                    if (x01Var3 != null) {
                        x01Var3.a(true);
                    }
                    ov1 ov1Var5 = this.a;
                    if (yc2Var.getMessageObject() != null) {
                        ru1Var3 = new ru1(this, yc2Var, (byte) 4);
                    }
                    ov1Var5.tc = ru1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    ov1 ov1Var6 = this.a;
                    y01.t(parentActivity2, parse, true, false, false, ov1Var6.tc, null, false, ov1Var6.getMessagesController().l4.J2.f, false, false);
                    return;
                }
                return;
            }
            TLRPC.WebPage W1 = messageObject.W1();
            if (W1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                W1 = messageMedia2.webpage;
            }
            TLRPC.WebPage webPage3 = W1;
            if (webPage3 != null) {
                if (webPage3.attributes != null) {
                    for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                        if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = bh3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, mbb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ta(webPage3.url, yc2Var, null, messageObject.e1(), 2)) {
                    x01 x01Var4 = this.a.tc;
                    if (x01Var4 != null) {
                        x01Var4.a(true);
                    }
                    ov1 ov1Var7 = this.a;
                    if (yc2Var.getMessageObject() != null) {
                        ru1Var4 = new ru1(this, yc2Var, (byte) 5);
                    }
                    ov1Var7.tc = ru1Var4;
                    y01.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.tc, null, false, true, false, false);
                }
            }
        } else {
            if (i == 24) {
                z2 = true;
            }
            TLRPC.Message message2 = messageObject.k;
            if (message2 != null && (messageMedia = message2.media) != null) {
                webPage = messageMedia.webpage;
            } else {
                webPage = null;
            }
            if (webPage != null && webPage.url != null) {
                Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage.url);
                x01 x01Var5 = this.a.tc;
                if (x01Var5 != null) {
                    x01Var5.a(true);
                }
                ov1 ov1Var8 = this.a;
                if (yc2Var.getMessageObject() != null) {
                    ru1Var = new ru1(this, yc2Var, (byte) 3);
                }
                ov1Var8.tc = ru1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (nv6.d0(i2).q0(group) == null) {
                        this.a.tc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.tc.b = new yd(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new e91((byte) 1, this, z2)), (byte) 21);
                        return;
                    }
                }
                y01.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.tc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void u(yc2 yc2Var, float f, float f2) {
        ov1 ov1Var = this.a;
        ov1Var.Y5(yc2Var, false, false, f, f2, true, false, false);
        ov1Var.A0.getClass();
        ov1Var.Ec(RecyclerView.S(yc2Var));
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
        f(yc2Var, z, false, z2);
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
        Bundle k = rw6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, yc2Var.getMessageObject(), null)) {
            eVar.presentFragment(new ov1(k));
        }
    }

    @Override
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            ov1 ov1Var = this.a;
            rw3.D0(ov1Var, z77Var, ov1Var.fb, str2, str3, str4, str, i, i2, -1, ov1Var.X7());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        int i;
        z77 messageObject;
        TLRPC.Message message;
        if (yc2Var != null) {
            ov1 ov1Var = this.a;
            if (ov1Var.getParentActivity() != null) {
                i = ((e) ov1Var).currentAccount;
                if (fg7.s1(i).D4() && (messageObject = yc2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(ov1Var.e);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        uu1 uu1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && y01.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        ov1 ov1Var = this.a;
        g02 g02Var = ov1Var.c4;
        if (g02Var != null) {
            g02Var.b(yc2Var.getMessageObject(), str);
        }
        x01 x01Var = ov1Var.tc;
        if (x01Var != null) {
            x01Var.a(true);
        }
        if (yc2Var.getMessageObject() == null) {
            uu1Var = null;
        } else {
            uu1Var = new uu1(this, yc2Var);
        }
        ov1Var.tc = uu1Var;
        if (!z2 && !y01.g(parse, false, null)) {
            ij.o0(ov1Var, str, true, true, true, !z2, ov1Var.tc, webPage, ov1Var.Da);
        } else {
            y01.t(ov1Var.getParentActivity(), parse, true, true, false, ov1Var.tc, null, false, true, false, false);
        }
    }

    @Override
    public final void y1(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        vf7 vf7Var;
        Integer num;
        iq5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        ov1 ov1Var = this.a;
        if (isEmpty) {
            i = ((e) ov1Var).currentAccount;
            bq8 bq8Var = new bq8(ov1Var, i, user, null, null, ov1Var.Da);
            yc2Var.getLocationOnScreen(new int[2]);
            bq8Var.m2 = yc2Var.getNameStatusX();
            bq8Var.n2 = yc2Var.getNameStatusY();
            bq8Var.q2 = yc2Var.getScaleX();
            bq8Var.o2 = yc2Var.getLeft();
            bq8Var.p2 = yc2Var.getTop();
            bq8Var.r2 = yc2Var;
            int f = rgc.f(user);
            if (f >= 7) {
                i2 = ((e) ov1Var).currentAccount;
                wf7 wf7Var = fg7.s1(i2).F3;
                if (wf7Var != null) {
                    vf7Var = wf7Var.d(f);
                } else {
                    vf7Var = null;
                }
                if (vf7Var != null) {
                    num = Integer.valueOf(vf7Var.f());
                } else {
                    num = null;
                }
                bq8Var.l2 = num;
            } else {
                bq8Var.l2 = Integer.valueOf(ov1Var.getThemedColor(etb.r8[f]));
            }
            tl tlVar = yc2Var.Da;
            if (tlVar != null && (tlVar.f[0] instanceof vl)) {
                bq8Var.q2 *= 0.95f;
                if (document != null) {
                    ne0 ne0Var = new ne0(ov1Var.getParentActivity());
                    jlb d = rq3.d(document.thumbs, etb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = iq5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && z77.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = iq5.b(document);
                        str2 = "160_160";
                    }
                    iq5 iq5Var = b;
                    String str3 = str2;
                    ne0Var.setLayerNum(7);
                    ne0Var.setRoundRadius(gl.M(4.0f));
                    ne0Var.k(iq5Var, str3, iq5.c(x, document), "140_140", d, document);
                    if (z77.B4(document)) {
                        Integer num2 = bq8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = ov1Var.getThemedColor(etb.v6);
                        }
                        ne0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        bq8Var.t2 = z77.i1(document);
                    } else {
                        bq8Var.t2 = z77.i1(document);
                    }
                    bq8Var.s2 = ne0Var;
                    bq8Var.v2 = true;
                }
            }
            ov1Var.showDialog(bq8Var);
            return;
        }
        y01.u(ov1Var.getParentActivity(), "https://" + ov1Var.getMessagesController().N2 + "/nft/" + str);
    }

    @Override
    public final boolean z1() {
        ov1 ov1Var = this.a;
        if (ov1Var.m1.getKeyboardHeight() + ov1Var.Na >= gl.M(20.0f)) {
            return true;
        }
        return false;
    }
}

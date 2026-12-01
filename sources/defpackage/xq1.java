package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class xq1 implements ib9 {
    public final ov1 a;

    public xq1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override
    public final void H(View view, float f, float f2) {
        a87 messageObject;
        TLRPC.ChatFull chatFull;
        TLRPC.ChatFull chatFull2;
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() != null && !ov1Var.y() && !ov1Var.V7() && !ov1Var.isInPreviewMode() && !ov1Var.Z7()) {
            if (view instanceof yc2) {
                messageObject = ((yc2) view).getPrimaryMessageObject();
            } else if (view instanceof rl1) {
                messageObject = ((rl1) view).getMessageObject();
                if (messageObject.l0) {
                    return;
                }
            } else {
                return;
            }
            a87 a87Var = messageObject;
            if (!(a87Var.k instanceof TLRPC.TL_message_secret) && a87Var.z() && !a87Var.g3() && a87Var.D != 27) {
                TLRPC.Chat chat = ov1Var.e;
                if (chat == null || ae2.V(chat) || ae2.w(26, ov1Var.e)) {
                    boolean z = false;
                    i99.b(false);
                    String S = ov1Var.getMediaDataController().S();
                    if (S.startsWith("animated_")) {
                        if (ov1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull2 = ov1Var.s8) != null) {
                            z = ae2.w0(chatFull2, S);
                        }
                        if (z) {
                            ov1Var.vb(view, a87Var, null, null, f, f2, m99.b(S), true, false, false, false);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov1Var.getMediaDataController().r.get(S);
                    if (tL_availableReaction != null && !a87Var.q4()) {
                        if (ov1Var.l6 >= 0) {
                            z = true;
                        }
                        if (!z && (chatFull = ov1Var.s8) != null) {
                            z = ae2.w0(chatFull, tL_availableReaction.reaction);
                        }
                        if (z) {
                            ov1Var.vb(view, a87Var, null, null, f, f2, m99.c(tL_availableReaction), true, false, false, false);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean f0(View view) {
        boolean z;
        boolean z2;
        a87 messageObject;
        a aVar;
        TLRPC.ChatFull chatFull;
        ov1 ov1Var = this.a;
        if (!ov1Var.Z7() && (!((z = view instanceof yc2)) || !((yc2) view).S2())) {
            String S = ov1Var.getMediaDataController().S();
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov1Var.getMediaDataController().r.get(S);
            if (tL_availableReaction != null || (S != null && S.startsWith("animated_"))) {
                if (ov1Var.l6 >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && (chatFull = ov1Var.s8) != null) {
                    if (tL_availableReaction != null) {
                        S = tL_availableReaction.reaction;
                    }
                    z2 = ae2.w0(chatFull, S);
                }
                if (z2) {
                    if (z) {
                        messageObject = ((yc2) view).getPrimaryMessageObject();
                    } else if (view instanceof rl1) {
                        messageObject = ((rl1) view).getMessageObject();
                    }
                    if (messageObject != null && !messageObject.l0 && !messageObject.n4() && messageObject.z() && !messageObject.Y2()) {
                        aVar = ((e) ov1Var).actionBar;
                        if (!aVar.C() && !ov1Var.y() && !ov1Var.V7() && !messageObject.q4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        a aVar;
        yc2 yc2Var;
        a87 messageObject;
        a87 messageObject2;
        int i2;
        ysb ysbVar;
        ov1 ov1Var = this.a;
        z = ((e) ov1Var).inPreviewMode;
        if (!z) {
            ov1Var.R4 = true;
            boolean z2 = view instanceof rl1;
            if (z2 && (messageObject2 = ((rl1) view).getMessageObject()) != null) {
                TLRPC.MessageAction messageAction = messageObject2.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                    TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                    if (tL_messageActionWalletTonConnectRequest.expires > ov1Var.getConnectionsManager().getCurrentTime() && !messageObject2.N3() && a87.B0(messageObject2.k) == 777000) {
                        Activity parentActivity = ov1Var.getParentActivity();
                        i2 = ((e) ov1Var).currentAccount;
                        long j = tL_messageActionWalletTonConnectRequest.session_id;
                        int e1 = messageObject2.e1();
                        ysbVar = ((e) ov1Var).resourceProvider;
                        y75.q(parentActivity, i2, j, e1, ysbVar, null);
                        return;
                    }
                    return;
                }
            }
            boolean z3 = false;
            if (z2) {
                rl1 rl1Var = (rl1) view;
                if (rl1Var.getMessageObject().l0) {
                    if (!ov1Var.ob) {
                        Bundle bundle = new Bundle();
                        int i3 = rl1Var.getMessageObject().k.date;
                        bundle.putLong("dialog_id", ov1Var.l6);
                        bundle.putLong("topic_id", ov1Var.c());
                        bundle.putInt("type", 0);
                        x81 x81Var = new x81(0, i3, bundle);
                        x81Var.O = ov1Var;
                        ov1Var.presentFragment(x81Var);
                        return;
                    }
                    return;
                } else if (rl1Var.getMessageObject() != null && (rl1Var.getMessageObject().k.action instanceof TLRPC.TL_messageActionBoostApply)) {
                    ov1Var.getNotificationCenter().k(nr7.o3, Long.valueOf(ov1Var.l6));
                    return;
                }
            }
            if (z2) {
                rl1 rl1Var2 = (rl1) view;
                if (rl1Var2.getMessageObject() != null && (rl1Var2.getMessageObject().k.action instanceof TLRPC.TL_messageActionSetSameChatWallPaper)) {
                    gl.e3(new yd(this, rl1Var2.getMessageObject().N1(), (byte) 15), 16L);
                    return;
                }
            }
            aVar = ((e) ov1Var).actionBar;
            if (!aVar.C() && !ov1Var.a8()) {
                if ((view instanceof yc2) && (messageObject = (yc2Var = (yc2) view).getMessageObject()) != null && messageObject.D == 27) {
                    messageObject.X5();
                    messageObject.M1 = true;
                    yc2Var.J1();
                    view.requestLayout();
                    if (i >= 0) {
                        ov1Var.D0.g(i);
                        return;
                    }
                    return;
                }
                ov1Var.X5(view, true, false, f, f2, true, false, false);
                return;
            }
            if (view instanceof yc2) {
                du1 du1Var = ov1Var.w9;
                yc2 yc2Var2 = (yc2) view;
                if (du1Var.y(yc2Var2.getMessageObject())) {
                    return;
                }
                z3 = !yc2Var2.E2(f);
            }
            ov1Var.Qa(view, f, f2, z3);
        }
    }
}

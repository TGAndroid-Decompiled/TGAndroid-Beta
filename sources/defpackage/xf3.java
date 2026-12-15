package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import android.widget.ImageView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;
public final class xf3 implements Runnable {
    public final byte a;
    public final Object b;

    public xf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        dya dyaVar;
        ba4 ba4Var;
        int i;
        on0 on0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hg3 hg3Var = (hg3) obj;
                if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (dyaVar = hg3Var.i) != null && dyaVar.b && (ba4Var = hg3Var.a) != null) {
                    ba4Var.h.c(10, null).b();
                    return;
                }
                return;
            case 1:
                ((lg3) obj).i.t();
                return;
            case 2:
                vy0[] vy0VarArr = (vy0[]) obj;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                    return;
                }
                return;
            case 3:
                lt3 q = lt3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new ht3(q, (byte) 0));
                return;
            case 4:
                ((mn3) obj).updateColors();
                return;
            case 5:
                ((ejc) obj).updateColors();
                return;
            case 6:
                ((o9) obj).updateColors();
                return;
            case 7:
                ((om3) ((ui2) obj).b).g0.setAlpha(1.0f);
                return;
            case 8:
                Bundle bundle = new Bundle();
                om3 om3Var = ((zl3) obj).a;
                i = ((e) om3Var).currentAccount;
                bundle.putLong("user_id", glc.h(i).e());
                bundle.putBoolean("my_profile", true);
                om3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                om3 om3Var2 = ((cm3) obj).I0;
                om3Var2.showDialog(new st8((e) om3Var2, 9, true));
                om3Var2.A0.setIsEditing(false);
                om3Var2.e5(false);
                return;
            case 10:
                om3 om3Var3 = ((fm3) obj).b;
                om3Var3.A0.setIsEditing(true);
                om3Var3.e5(true);
                return;
            case 11:
                pm3 pm3Var = (pm3) obj;
                pm3Var.a.a(!on0Var.f, true);
                bm.g3(pm3Var.f, 3000L);
                return;
            case 12:
                ((f6a) obj).W(false);
                return;
            case 13:
                d6a d6aVar = (d6a) obj;
                pk4 pk4Var = d6aVar.B0;
                if (pk4Var != null) {
                    ((tj3) pk4Var).i(false, null, d6aVar.z0, d6aVar.A0);
                    return;
                }
                return;
            case 14:
                lo3 lo3Var = (lo3) obj;
                lo3Var.c = io3.d;
                lo3Var.J.clear();
                int i2 = lo3Var.G0;
                if (i2 >= 0 && i2 < lo3Var.b()) {
                    lo3Var.g(lo3Var.G0);
                }
                lo3Var.P();
                return;
            case 15:
                ro3 ro3Var = ((po3) obj).d;
                ro3Var.s = false;
                ro3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(ro3Var);
                ro3Var.G = 0L;
                p2d p2dVar = (p2d) ro3Var;
                q2d q2dVar = p2dVar.M;
                if (q2dVar.d == p2dVar) {
                    q2dVar.h();
                    return;
                }
                return;
            case 16:
                ((to3) obj).c(null, null);
                return;
            case 17:
                bm.H3((az1) obj);
                return;
            case 18:
                ((vt3) obj).a(false);
                return;
            case 19:
                ((iw3) obj).a();
                return;
            case 20:
                bm.w1(((uda) obj).b.getEditText());
                return;
            case 21:
                ((mx3) obj).e();
                return;
            case 22:
                ((ux3) obj).removeSelfFromStack();
                return;
            case 23:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 24:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            case 25:
                EglRenderer.h((EglRenderer) obj);
                return;
            case 26:
                ((EglBase.EglConnection) obj).release();
                return;
            case 27:
                v11.u(((ky3) ((pv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 28:
                ky3 ky3Var = ((jy3) obj).a;
                ky3Var.n1.setVisibility(4);
                ky3Var.m1.setVisibility(4);
                ImageView imageView = ky3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            default:
                vy3 vy3Var = (vy3) obj;
                ArrayList arrayList = vy3Var.y;
                ArrayList arrayList2 = vy3Var.x;
                if (vy3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = vy3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = vy3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i3)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList2.get(i3)).longValue()) / 1000.0f);
                            jSONArray.put(i3, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j = vy3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = mj7.s1(vy3Var.b).j1(vy3Var.J);
                        ConnectionsManager.getInstance(vy3Var.b).sendRequest(tL_messages_setTyping, null);
                        vy3Var.r = 0;
                        vy3Var.w = null;
                        vy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        vy3Var.r = 0;
                        vy3Var.w = null;
                        vy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        cg4.g(e, true);
                    }
                }
                vy3Var.E = null;
                return;
        }
    }
}

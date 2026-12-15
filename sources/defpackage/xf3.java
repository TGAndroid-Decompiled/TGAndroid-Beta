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
        zxa zxaVar;
        y94 y94Var;
        on0 on0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hg3 hg3Var = (hg3) obj;
                if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (zxaVar = hg3Var.i) != null && zxaVar.b && (y94Var = hg3Var.a) != null) {
                    y94Var.h.c(10, null).b();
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
                it3 q = it3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new et3(q, (byte) 0));
                return;
            case 4:
                ((mn3) obj).updateColors();
                return;
            case 5:
                ((vic) obj).updateColors();
                return;
            case 6:
                ((o9) obj).updateColors();
                return;
            case 7:
                ((nm3) ((ui2) obj).b).g0.setAlpha(1.0f);
                return;
            case 8:
                Bundle bundle = new Bundle();
                nm3 nm3Var = ((yl3) obj).a;
                bundle.putLong("user_id", wkc.h(((e) nm3Var).currentAccount).e());
                bundle.putBoolean("my_profile", true);
                nm3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                nm3 nm3Var2 = ((bm3) obj).I0;
                nm3Var2.showDialog(new ot8((e) nm3Var2, 9, true));
                nm3Var2.A0.setIsEditing(false);
                nm3Var2.e5(false);
                return;
            case 10:
                nm3 nm3Var3 = ((em3) obj).b;
                nm3Var3.A0.setIsEditing(true);
                nm3Var3.e5(true);
                return;
            case 11:
                om3 om3Var = (om3) obj;
                om3Var.a.a(!on0Var.f, true);
                bm.g3(om3Var.f, 3000L);
                return;
            case 12:
                ((b6a) obj).W(false);
                return;
            case 13:
                z5a z5aVar = (z5a) obj;
                mk4 mk4Var = z5aVar.B0;
                if (mk4Var != null) {
                    ((sj3) mk4Var).i(false, null, z5aVar.z0, z5aVar.A0);
                    return;
                }
                return;
            case 14:
                lo3 lo3Var = (lo3) obj;
                lo3Var.c = io3.d;
                lo3Var.J.clear();
                int i = lo3Var.G0;
                if (i >= 0 && i < lo3Var.b()) {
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
                e2d e2dVar = (e2d) ro3Var;
                f2d f2dVar = e2dVar.M;
                if (f2dVar.d == e2dVar) {
                    f2dVar.h();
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
                ((st3) obj).a(false);
                return;
            case 19:
                ((fw3) obj).a();
                return;
            case 20:
                bm.w1(((qda) obj).b.getEditText());
                return;
            case 21:
                ((jx3) obj).e();
                return;
            case 22:
                ((rx3) obj).removeSelfFromStack();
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
                v11.u(((hy3) ((pv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 28:
                hy3 hy3Var = ((gy3) obj).a;
                hy3Var.n1.setVisibility(4);
                hy3Var.m1.setVisibility(4);
                ImageView imageView = hy3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            default:
                sy3 sy3Var = (sy3) obj;
                ArrayList arrayList = sy3Var.y;
                ArrayList arrayList2 = sy3Var.x;
                if (sy3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = sy3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = sy3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i2)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList2.get(i2)).longValue()) / 1000.0f);
                            jSONArray.put(i2, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j = sy3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = ij7.s1(sy3Var.b).j1(sy3Var.J);
                        ConnectionsManager.getInstance(sy3Var.b).sendRequest(tL_messages_setTyping, null);
                        sy3Var.r = 0;
                        sy3Var.w = null;
                        sy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        sy3Var.r = 0;
                        sy3Var.w = null;
                        sy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        zf4.g(e, true);
                    }
                }
                sy3Var.E = null;
                return;
        }
    }
}

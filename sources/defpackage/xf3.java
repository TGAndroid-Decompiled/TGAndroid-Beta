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
        cya cyaVar;
        aa4 aa4Var;
        int i;
        on0 on0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hg3 hg3Var = (hg3) obj;
                if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (cyaVar = hg3Var.i) != null && cyaVar.b && (aa4Var = hg3Var.a) != null) {
                    aa4Var.h.c(10, null).b();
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
                kt3 q = kt3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new gt3(q, (byte) 0));
                return;
            case 4:
                ((mn3) obj).updateColors();
                return;
            case 5:
                ((cjc) obj).updateColors();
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
                bundle.putLong("user_id", dlc.h(i).e());
                bundle.putBoolean("my_profile", true);
                om3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                om3 om3Var2 = ((cm3) obj).I0;
                om3Var2.showDialog(new rt8((e) om3Var2, 9, true));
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
                ((e6a) obj).W(false);
                return;
            case 13:
                c6a c6aVar = (c6a) obj;
                ok4 ok4Var = c6aVar.B0;
                if (ok4Var != null) {
                    ((tj3) ok4Var).i(false, null, c6aVar.z0, c6aVar.A0);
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
                n2d n2dVar = (n2d) ro3Var;
                o2d o2dVar = n2dVar.M;
                if (o2dVar.d == n2dVar) {
                    o2dVar.h();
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
                ((ut3) obj).a(false);
                return;
            case 19:
                ((hw3) obj).a();
                return;
            case 20:
                bm.w1(((tda) obj).b.getEditText());
                return;
            case 21:
                ((lx3) obj).e();
                return;
            case 22:
                ((tx3) obj).removeSelfFromStack();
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
                v11.u(((jy3) ((pv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 28:
                jy3 jy3Var = ((iy3) obj).a;
                jy3Var.n1.setVisibility(4);
                jy3Var.m1.setVisibility(4);
                ImageView imageView = jy3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            default:
                uy3 uy3Var = (uy3) obj;
                ArrayList arrayList = uy3Var.y;
                ArrayList arrayList2 = uy3Var.x;
                if (uy3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = uy3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = uy3Var.w;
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
                        long j = uy3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = lj7.s1(uy3Var.b).j1(uy3Var.J);
                        ConnectionsManager.getInstance(uy3Var.b).sendRequest(tL_messages_setTyping, null);
                        uy3Var.r = 0;
                        uy3Var.w = null;
                        uy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        uy3Var.r = 0;
                        uy3Var.w = null;
                        uy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        bg4.g(e, true);
                    }
                }
                uy3Var.E = null;
                return;
        }
    }
}

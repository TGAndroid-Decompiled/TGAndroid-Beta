package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class y85 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public y85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
        this.n = obj7;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                jc5 jc5Var = (jc5) obj7;
                lu7 lu7Var = (lu7) obj6;
                ta5 ta5Var = (ta5) obj5;
                ua5 ua5Var = (ua5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                k5 k5Var = (k5) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                jc5Var.M2 = ofFloat;
                ofFloat.setDuration(600L);
                jc5Var.M2.addUpdateListener(new ch4(jc5Var, (byte) 8));
                jc5Var.M2.addListener(new wa5(jc5Var));
                jc5Var.M2.start();
                boolean W = ae2.W(jc5Var.O2);
                v95 v95Var = jc5Var.T2;
                if (W) {
                    v95Var.b(ue6.M0(2131743091, null), true);
                } else {
                    v95Var.b(ue6.M0(2131742950, null), true);
                }
                Calendar calendar = Calendar.getInstance();
                boolean g = ij.g(null, null, 0L, 604800L, 3, lu7Var, ta5Var, ua5Var);
                calendar.setTimeInMillis((lu7Var.getValue() * 86400000) + System.currentTimeMillis());
                calendar.set(11, ta5Var.getValue());
                calendar.set(12, ua5Var.getValue());
                if (g) {
                    calendar.set(13, 0);
                }
                jc5Var.Y3 = (int) (calendar.getTimeInMillis() / 1000);
                jc5Var.E1(false);
                TL_phone.createGroupCall creategroupcall = new TL_phone.createGroupCall();
                creategroupcall.peer = fg7.l1(chat);
                creategroupcall.random_id = Utilities.b.nextInt();
                creategroupcall.schedule_date = jc5Var.Y3;
                creategroupcall.flags |= 2;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(creategroupcall, new qn0(jc5Var, chat, inputPeer, (byte) 28), 2);
                return;
            case 1:
                ((VideoAds) obj7).lambda$show$17((h31) obj6, (TLRPC.TL_sponsoredMessage) obj5, (Context) obj4, (vsb) obj3, (VideoAds.AdLayout) obj2, (fjc) obj, view);
                return;
            default:
                o51 o51Var = (o51) obj7;
                dvc dvcVar = (dvc) obj6;
                khc khcVar = (khc) obj5;
                String[] strArr = (String[]) obj4;
                boolean[] zArr = (boolean[]) obj3;
                vo7[] vo7VarArr = (vo7[]) obj2;
                vsb vsbVar = (vsb) obj;
                if (!o51Var.R) {
                    if (dvcVar != null && dvcVar.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                        gl.C3(dvcVar);
                        return;
                    }
                    o51Var.setLoading(true);
                    khcVar.a(strArr[0], Boolean.valueOf(zArr[0]), new iq7(o51Var, vo7VarArr, vsbVar, (byte) 15));
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class w22 implements dqc {
    public final byte a;
    public final Object b;

    public w22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        bi9 bi9Var;
        qd1 qd1Var;
        pmc pmcVar;
        View view2;
        byte b = this.a;
        int i = 3;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fc7 fc7Var = (fc7) obj;
                ((e32) obj2).d0 = fc7Var;
                return Boolean.valueOf(MediaController.y().m0(ho4.t(fc7Var), fc7Var, 0L, true, null, 0L));
            case 1:
                tr8 tr8Var = (tr8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = p0c.Ac;
                if (!p0c.I.o()) {
                    i = 6;
                }
                tsb c = os3.c(i * 0.12f, i2);
                c.s = true;
                c.l = p0c.bf;
                imageReceiver.Y(gu5.p(vbd.b(tr8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new sr8(imageReceiver, (byte) 0));
                imageReceiver.o0(bm.M(14.0f));
                return new jc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231655).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((s75) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!jmc.K(bi9Var.W(view).f));
            case 3:
                Paint[] paintArr = ((im5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                y56 y56Var = (y56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    u22 u22Var = new u22(y56Var.getContext(), new n56(y56Var), false, false, false, y56Var.s1);
                    u22Var.Y0(wi6.M0(2131754421, null));
                    u22Var.d3 = new fn4(y56Var, u22Var, false, (byte) 6);
                    u22Var.setOnDismissListener(new h5((byte) 5));
                    u22Var.X0(1, false);
                    u22Var.v0();
                    MediaController.N1 = true;
                    u22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    u22Var.show();
                } else if (num.intValue() == 6 && (qd1Var = y56Var.B1) != null) {
                    qd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                ko6 ko6Var = (ko6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    bm.g3(new go6(ko6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                v28 v28Var = (v28) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                v28Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.g7;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.s3(uRLSpan.getURL(), null);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 8:
                int i3 = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i3 == -1) {
                    return Boolean.TRUE;
                }
                if (i3 == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                fc7 fc7Var2 = (fc7) obj;
                ((oca) obj2).g2 = fc7Var2;
                return Boolean.valueOf(MediaController.y().m0(ho4.t(fc7Var2), fc7Var2, 0L, true, null, 0L));
            case 10:
                lab labVar = (lab) obj2;
                return labVar.r[((Integer) obj).intValue() % labVar.r.length];
            case 11:
                fub fubVar = (fub) obj2;
                return fubVar.r[((Integer) obj).intValue() % fubVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((pmc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!jmc.K(pmcVar.W(view2).f));
            default:
                return new c5d((tu) obj2, (Integer) obj, (byte) 14);
        }
    }
}

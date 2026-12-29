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
public final class y22 implements vbf {
    public final byte a;
    public final Object b;

    public y22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        ch9 ch9Var;
        wd1 wd1Var;
        l8f l8fVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dc7 dc7Var = (dc7) obj;
                ((g32) obj2).g0 = dc7Var;
                return Boolean.valueOf(MediaController.x().m0(zt6.t(dc7Var), dc7Var, 0L, true, null, 0L));
            case 1:
                kr8 kr8Var = (kr8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = yle.Ac;
                if (yle.I.o()) {
                    i = 3;
                }
                tqb c = bt3.c(i * 0.12f, i2);
                c.s = true;
                c.l = yle.bf;
                imageReceiver.Y(au5.p(wyf.b(kr8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(nm.p)))), null, null, null, new dl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new jr8(imageReceiver, (byte) 0));
                imageReceiver.o0(nm.M(14.0f));
                return new pc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231656).mutate(), false, (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((z85) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!f8f.K(ch9Var.W(view).f));
            case 3:
                Paint[] paintArr = ((am5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                u56 u56Var = (u56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    w22 w22Var = new w22(u56Var.getContext(), new wh1(u56Var), false, false, false, u56Var.v1);
                    w22Var.Y0(fj6.M0(2131754421, null));
                    w22Var.g3 = new kf4(u56Var, w22Var, false, (byte) 10);
                    w22Var.setOnDismissListener(new h5((byte) 5));
                    w22Var.X0(1, false);
                    w22Var.v0();
                    MediaController.Q1 = true;
                    w22Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    w22Var.show();
                } else if (num.intValue() == 6 && (wd1Var = u56Var.E1) != null) {
                    wd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                uo6 uo6Var = (uo6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    nm.h3(new qo6(uo6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                f38 f38Var = (f38) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                f38Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.C3(uRLSpan.getURL(), null);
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
                dc7 dc7Var2 = (dc7) obj;
                ((uba) obj2).j2 = dc7Var2;
                return Boolean.valueOf(MediaController.x().m0(zt6.t(dc7Var2), dc7Var2, 0L, true, null, 0L));
            case 10:
                r8b r8bVar = (r8b) obj2;
                return r8bVar.r[((Integer) obj).intValue() % r8bVar.r.length];
            case 11:
                ufe ufeVar = (ufe) obj2;
                return ufeVar.r[((Integer) obj).intValue() % ufeVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((l8f) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!f8f.K(l8fVar.W(view2).f));
            default:
                return new jxf((fv) obj2, (Integer) obj, (byte) 4);
        }
    }
}

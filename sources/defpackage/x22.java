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
public final class x22 implements e8f {
    public final byte a;
    public final Object b;

    public x22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        kf9 kf9Var;
        vd1 vd1Var;
        t4f t4fVar;
        View view2;
        byte b = this.a;
        int i = 6;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xa7 xa7Var = (xa7) obj;
                ((f32) obj2).g0 = xa7Var;
                return Boolean.valueOf(MediaController.x().m0(ss6.t(xa7Var), xa7Var, 0L, true, null, 0L));
            case 1:
                sp8 sp8Var = (sp8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = aje.Ac;
                if (aje.I.o()) {
                    i = 3;
                }
                lob c = at3.c(i * 0.12f, i2);
                c.s = true;
                c.l = aje.bf;
                imageReceiver.Y(yt5.p(zuf.b(sp8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(nm.p)))), null, null, null, new cl2(c), null, 0);
                view3.addOnAttachStateChangeListener(new rp8(imageReceiver, (byte) 0));
                imageReceiver.o0(nm.M(14.0f));
                return new oc1(imageReceiver, view3.getContext().getResources().getDrawable(2131231656).mutate(), false, (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((y85) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!o4f.K(kf9Var.W(view).f));
            case 3:
                Paint[] paintArr = ((yl5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                t56 t56Var = (t56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    v22 v22Var = new v22(t56Var.getContext(), new vh1(t56Var), false, false, false, t56Var.v1);
                    v22Var.Y0(ki6.M0(2131754421, null));
                    v22Var.g3 = new jf4(t56Var, v22Var, false, (byte) 10);
                    v22Var.setOnDismissListener(new h5((byte) 5));
                    v22Var.X0(1, false);
                    v22Var.v0();
                    MediaController.Q1 = true;
                    v22Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    v22Var.show();
                } else if (num.intValue() == 6 && (vd1Var = t56Var.E1) != null) {
                    vd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                zn6 zn6Var = (zn6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    nm.h3(new vn6(zn6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                n18 n18Var = (n18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                n18Var.run();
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
                xa7 xa7Var2 = (xa7) obj;
                ((z9a) obj2).j2 = xa7Var2;
                return Boolean.valueOf(MediaController.x().m0(ss6.t(xa7Var2), xa7Var2, 0L, true, null, 0L));
            case 10:
                y6b y6bVar = (y6b) obj2;
                return y6bVar.r[((Integer) obj).intValue() % y6bVar.r.length];
            case 11:
                yce yceVar = (yce) obj2;
                return yceVar.r[((Integer) obj).intValue() % yceVar.r.length];
            case 12:
                if (((View) obj).getParent() != ((t4f) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!o4f.K(t4fVar.W(view2).f));
            default:
                return new qkf((fv) obj2, (Integer) obj, (byte) 27);
        }
    }
}

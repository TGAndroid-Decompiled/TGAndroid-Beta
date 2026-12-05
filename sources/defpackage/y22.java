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
public final class y22 implements gkc {
    public final byte a;
    public final Object b;

    public y22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        td9 td9Var;
        gd1 gd1Var;
        fhc fhcVar;
        View view2;
        byte b = this.a;
        int i = 3;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                e97 e97Var = (e97) obj;
                ((g32) obj2).d0 = e97Var;
                return Boolean.valueOf(MediaController.z().q0(tg4.u(e97Var), e97Var, 0L, true, null, 0L));
            case 1:
                tn8 tn8Var = (tn8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = lvb.Gc;
                if (!lvb.I.o()) {
                    i = 6;
                }
                pnb c = nr3.c(i * 0.12f, i2);
                c.t = true;
                c.m = lvb.hf;
                imageReceiver.a0(lr5.p(q5d.b(tn8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(pl.p)))), null, null, null, new yk2(c), null, 0);
                view3.addOnAttachStateChangeListener(new sn8(imageReceiver, (byte) 0));
                imageReceiver.q0(pl.M(14.0f));
                return new zb1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((f55) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!ahc.K(td9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((oj5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                d36 d36Var = (d36) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    w22 w22Var = new w22(d36Var.getContext(), new s26(d36Var), false, false, false, d36Var.K1);
                    w22Var.Y0(ag6.M0(2131754421, null));
                    w22Var.d3 = new nm4(d36Var, w22Var, false, (byte) 6);
                    w22Var.setOnDismissListener(new h5((byte) 5));
                    w22Var.X0(1, false);
                    w22Var.v0();
                    MediaController.Z1 = true;
                    w22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    w22Var.show();
                } else if (num.intValue() == 6 && (gd1Var = d36Var.T1) != null) {
                    gd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                ml6 ml6Var = (ml6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    pl.e3(new hl6(ml6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.a7;
                profileActivity.getClass();
                if (uRLSpan != null) {
                    profileActivity.f3(uRLSpan.getURL(), null);
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 7:
                int i3 = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i3 == -1) {
                    return Boolean.TRUE;
                }
                if (i3 == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                e97 e97Var2 = (e97) obj;
                ((k8a) obj2).g2 = e97Var2;
                return Boolean.valueOf(MediaController.z().q0(tg4.u(e97Var2), e97Var2, 0L, true, null, 0L));
            case 9:
                y5b y5bVar = (y5b) obj2;
                return y5bVar.r[((Integer) obj).intValue() % y5bVar.r.length];
            case 10:
                apb apbVar = (apb) obj2;
                return apbVar.r[((Integer) obj).intValue() % apbVar.r.length];
            case 11:
                if (((View) obj).getParent() != ((fhc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!ahc.K(fhcVar.U(view2).f));
            default:
                return new ixc((ju) obj2, (Integer) obj, (byte) 17);
        }
    }
}

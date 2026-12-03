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
public final class z22 implements ric {
    public final byte a;
    public final Object b;

    public z22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        mc9 mc9Var;
        gd1 gd1Var;
        qfc qfcVar;
        View view2;
        byte b = this.a;
        int i = 3;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                u87 u87Var = (u87) obj;
                ((h32) obj2).d0 = u87Var;
                return Boolean.valueOf(MediaController.z().q0(en4.t(u87Var), u87Var, 0L, true, null, 0L));
            case 1:
                mm8 mm8Var = (mm8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = wtb.Gc;
                if (!wtb.I.o()) {
                    i = 6;
                }
                cmb c = nr3.c(i * 0.12f, i2);
                c.t = true;
                c.m = wtb.hf;
                imageReceiver.a0(er5.p(b4d.b(mm8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(pl.p)))), null, null, null, new zk2(c), null, 0);
                view3.addOnAttachStateChangeListener(new lm8(imageReceiver, (byte) 0));
                imageReceiver.q0(pl.M(14.0f));
                return new zb1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((x45) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!lfc.K(mc9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((gj5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                u26 u26Var = (u26) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    x22 x22Var = new x22(u26Var.getContext(), new j26(u26Var), false, false, false, u26Var.K1);
                    x22Var.Y0(qf6.M0(2131754421, null));
                    x22Var.d3 = new em4(u26Var, x22Var, false, (byte) 6);
                    x22Var.setOnDismissListener(new h5((byte) 5));
                    x22Var.X0(1, false);
                    x22Var.v0();
                    MediaController.Z1 = true;
                    x22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    x22Var.show();
                } else if (num.intValue() == 6 && (gd1Var = u26Var.T1) != null) {
                    gd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                bl6 bl6Var = (bl6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    pl.e3(new xk6(bl6Var, (byte) 3));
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
                u87 u87Var2 = (u87) obj;
                ((c7a) obj2).g2 = u87Var2;
                return Boolean.valueOf(MediaController.z().q0(en4.t(u87Var2), u87Var2, 0L, true, null, 0L));
            case 9:
                m4b m4bVar = (m4b) obj2;
                return m4bVar.r[((Integer) obj).intValue() % m4bVar.r.length];
            case 10:
                nnb nnbVar = (nnb) obj2;
                return nnbVar.r[((Integer) obj).intValue() % nnbVar.r.length];
            case 11:
                if (((View) obj).getParent() != ((qfc) obj2)) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!lfc.K(qfcVar.U(view2).f));
            default:
                return new qzc((ju) obj2, (Integer) obj, (byte) 6);
        }
    }
}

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
public final class y22 implements ric {
    public final byte a;
    public final Object b;

    public y22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object a(Object obj) {
        View view;
        mc9 mc9Var;
        fd1 fd1Var;
        qfc qfcVar;
        View view2;
        byte b = this.a;
        int i = 3;
        boolean z = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                t87 t87Var = (t87) obj;
                ((g32) obj2).d0 = t87Var;
                return Boolean.valueOf(MediaController.y().p0(jg4.t(t87Var), t87Var, 0L, true, null, 0L));
            case 1:
                mm8 mm8Var = (mm8) obj2;
                View view3 = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view3);
                int i2 = xtb.Gc;
                if (!xtb.I.o()) {
                    i = 6;
                }
                cmb c = mr3.c(i * 0.12f, i2);
                c.t = true;
                c.m = xtb.hf;
                imageReceiver.a0(dr5.p(b4d.b(mm8Var.b.geo, 300, 168, 15, Math.min(2, (int) Math.ceil(ol.p)))), null, null, null, new yk2(c), null, 0);
                view3.addOnAttachStateChangeListener(new lm8(imageReceiver, (byte) 0));
                imageReceiver.q0(ol.M(14.0f));
                return new yb1(imageReceiver, view3.getContext().getResources().getDrawable(2131231653).mutate(), (byte) 4);
            case 2:
                if (((View) obj).getParent() != ((w45) obj2).c) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(!lfc.K(mc9Var.U(view).f));
            case 3:
                Paint[] paintArr = ((fj5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                t26 t26Var = (t26) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    w22 w22Var = new w22(t26Var.getContext(), new i26(t26Var), false, false, false, t26Var.K1);
                    w22Var.Y0(pf6.M0(2131754421, null));
                    w22Var.d3 = new em4(t26Var, w22Var, false, (byte) 6);
                    w22Var.setOnDismissListener(new h5((byte) 5));
                    w22Var.X0(1, false);
                    w22Var.v0();
                    MediaController.Z1 = true;
                    w22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    w22Var.show();
                } else if (num.intValue() == 6 && (fd1Var = t26Var.T1) != null) {
                    fd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                al6 al6Var = (al6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    ol.d3(new wk6(al6Var, (byte) 3));
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.Z6;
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
                t87 t87Var2 = (t87) obj;
                ((c7a) obj2).g2 = t87Var2;
                return Boolean.valueOf(MediaController.y().p0(jg4.t(t87Var2), t87Var2, 0L, true, null, 0L));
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
                return new qzc((iu) obj2, (Integer) obj, (byte) 6);
        }
    }
}

package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
public final class x92 extends z92 {
    public anb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override
    public ub2 getItemType() {
        return ub2.M;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final o8 k0(xa7 xa7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        anb anbVar = this.H0;
        if (anbVar == null) {
            anbVar = new anb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = anbVar;
        }
        rec recVar = (rec) xa7Var.k.action;
        anbVar.e = recVar.birthday;
        qfe qfeVar = new qfe(TextUtils.concat(xa7Var.v, ":"), 13.0f, null);
        qfeVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qfeVar.a();
        qfeVar.o(anbVar.getWidth() - nm.M(32.0f));
        anbVar.f = qfeVar;
        if ((recVar.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        qfe[] qfeVarArr = new qfe[i];
        anbVar.g = qfeVarArr;
        anbVar.h = new qfe[i];
        qfeVarArr[0] = new qfe(ki6.M0(2131751597, null), 11.0f, null);
        anbVar.h[0] = new qfe(String.valueOf(recVar.birthday.day), 11.0f, nm.o());
        anbVar.g[1] = new qfe(ki6.M0(2131751596, null), 11.0f, null);
        qfe[] qfeVarArr2 = anbVar.h;
        int i3 = recVar.birthday.month - 1;
        int[] iArr = {2131748728, 2131750752, 2131748322, 2131754126, 2131748301, 2131748706, 2131748708, 2131753849, 2131745121, 2131747395, 2131747400, 2131751528};
        if (i3 >= 0 && i3 < 12) {
            valueOf = ki6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        qfeVarArr2[1] = new qfe(valueOf, 11.0f, nm.o());
        if ((recVar.birthday.flags & 1) != 0) {
            anbVar.g[2] = new qfe(ki6.M0(2131751592, null), 11.0f, null);
            anbVar.h[2] = new qfe(String.valueOf(recVar.birthday.year), 11.0f, nm.o());
        }
        anbVar.i = !xa7Var.b4();
        wie wieVar = anbVar.c;
        if (wieVar != null) {
            o = wieVar.a();
        } else {
            o = aje.I.o();
        }
        Paint paint = anbVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(aje.q1(0.12f, i2));
        anbVar.j = new qfe(ki6.M0(2131743844, null), 14.0f, nm.o());
        return this.H0;
    }
}

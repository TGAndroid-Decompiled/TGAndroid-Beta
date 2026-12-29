package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
public final class y92 extends aa2 {
    public ipb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override
    public vb2 getItemType() {
        return vb2.M;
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
    public final o8 k0(dc7 dc7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        ipb ipbVar = this.H0;
        if (ipbVar == null) {
            ipbVar = new ipb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = ipbVar;
        }
        jhc jhcVar = (jhc) dc7Var.k.action;
        ipbVar.e = jhcVar.birthday;
        mie mieVar = new mie(TextUtils.concat(dc7Var.v, ":"), 13.0f, null);
        mieVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mieVar.a();
        mieVar.o(ipbVar.getWidth() - nm.M(32.0f));
        ipbVar.f = mieVar;
        if ((jhcVar.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        mie[] mieVarArr = new mie[i];
        ipbVar.g = mieVarArr;
        ipbVar.h = new mie[i];
        mieVarArr[0] = new mie(fj6.M0(2131751597, null), 11.0f, null);
        ipbVar.h[0] = new mie(String.valueOf(jhcVar.birthday.day), 11.0f, nm.o());
        ipbVar.g[1] = new mie(fj6.M0(2131751596, null), 11.0f, null);
        mie[] mieVarArr2 = ipbVar.h;
        int i3 = jhcVar.birthday.month - 1;
        int[] iArr = {2131748728, 2131750752, 2131748289, 2131754126, 2131748268, 2131748706, 2131748708, 2131753849, 2131745088, 2131747362, 2131747367, 2131751528};
        if (i3 >= 0 && i3 < 12) {
            valueOf = fj6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        mieVarArr2[1] = new mie(valueOf, 11.0f, nm.o());
        if ((jhcVar.birthday.flags & 1) != 0) {
            ipbVar.g[2] = new mie(fj6.M0(2131751592, null), 11.0f, null);
            ipbVar.h[2] = new mie(String.valueOf(jhcVar.birthday.year), 11.0f, nm.o());
        }
        ipbVar.i = !dc7Var.c4();
        ule uleVar = ipbVar.c;
        if (uleVar != null) {
            o = uleVar.a();
        } else {
            o = yle.I.o();
        }
        Paint paint = ipbVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(yle.q1(0.12f, i2));
        ipbVar.j = new mie(fj6.M0(2131743810, null), 14.0f, nm.o());
        return this.H0;
    }
}

package defpackage;

import android.graphics.Paint;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zb2 extends bc2 {
    public xyb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override
    public xd2 getItemType() {
        return xd2.M;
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
    public final q8 j0(vh7 vh7Var, boolean z) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        xyb xybVar = this.H0;
        if (xybVar == null) {
            xybVar = new xyb(getCurrentAccount(), this, getResourcesProvider());
            this.H0 = xybVar;
        }
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) vh7Var.k.action;
        xybVar.e = tL_messageActionSuggestBirthday.birthday;
        eod eodVar = new eod(TextUtils.concat(vh7Var.v, ":"), 13.0f, null);
        eodVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        eodVar.a();
        eodVar.o(xybVar.getWidth() - an.M(32.0f));
        xybVar.f = eodVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        eod[] eodVarArr = new eod[i];
        xybVar.g = eodVarArr;
        xybVar.h = new eod[i];
        eodVarArr[0] = new eod(qo6.M0(2131751597, null), 11.0f, null);
        xybVar.h[0] = new eod(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, an.o());
        xybVar.g[1] = new eod(qo6.M0(2131751596, null), 11.0f, null);
        eod[] eodVarArr2 = xybVar.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748728, 2131750752, 2131748322, 2131754126, 2131748301, 2131748706, 2131748708, 2131753849, 2131745121, 2131747395, 2131747400, 2131751528};
        if (i3 >= 0 && i3 < 12) {
            valueOf = qo6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        eodVarArr2[1] = new eod(valueOf, 11.0f, an.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            xybVar.g[2] = new eod(qo6.M0(2131751592, null), 11.0f, null);
            xybVar.h[2] = new eod(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, an.o());
        }
        xybVar.i = !vh7Var.a4();
        krd krdVar = xybVar.c;
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        Paint paint = xybVar.l;
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(ord.q1(0.12f, i2));
        xybVar.j = new eod(qo6.M0(2131743844, null), 14.0f, an.o());
        return this.H0;
    }
}

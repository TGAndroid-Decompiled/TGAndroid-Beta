package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class zrc implements gfc {
    public final byte a;
    public final otc b;

    public zrc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        otc otcVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                otcVar.E0.setClickable(!bool.booleanValue());
                otcVar.F0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    otcVar.f0 = 1;
                    otcVar.s0.setPosition(1);
                    otcVar.s0.post(new wrc(otcVar, (byte) 3));
                    return;
                }
                return;
            case 1:
                otcVar.l0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                hcc[] hccVarArr = otcVar.u0;
                hcc hccVar = hccVarArr[1];
                if (hccVar != null) {
                    otc.b1(hccVar, true);
                    hccVarArr[1].y0(0);
                    hccVarArr[1].post(new wrc(otcVar, (byte) 3));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (otcVar.D0 != floatValue) {
                    otcVar.D0 = floatValue;
                    float x = dp1.x(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = otcVar.C0.getChildCount();
                        drb drbVar = otcVar.C0;
                        if (i2 < childCount) {
                            View childAt = drbVar.getChildAt(i2);
                            childAt.setAlpha(x);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            drbVar.setImportantForAccessibility(i);
                            otcVar.C0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                otcVar.E0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!otcVar.isFinished) {
                    if (user == null) {
                        gl.d3(new wrc(otcVar, (byte) 9));
                        return;
                    } else {
                        otcVar.presentFragment(new zwc(user));
                        return;
                    }
                }
                return;
        }
    }
}

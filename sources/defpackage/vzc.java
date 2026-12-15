package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class vzc implements zmc {
    public final byte a;
    public final k1d b;

    public vzc(k1d k1dVar, byte b) {
        this.a = b;
        this.b = k1dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                k1dVar.J0.setClickable(!bool.booleanValue());
                k1dVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    k1dVar.k0 = 1;
                    k1dVar.x0.setPosition(1);
                    k1dVar.x0.post(new rzc(k1dVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                k1dVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                yjc[] yjcVarArr = k1dVar.z0;
                yjc yjcVar = yjcVarArr[1];
                if (yjcVar != null) {
                    k1d.h1(yjcVar, true);
                    yjcVarArr[1].A0(0);
                    yjcVarArr[1].post(new rzc(k1dVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (k1dVar.I0 != floatValue) {
                    k1dVar.I0 = floatValue;
                    float w = ds1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = k1dVar.H0.getChildCount();
                        syb sybVar = k1dVar.H0;
                        if (i2 < childCount) {
                            View childAt = sybVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            sybVar.setImportantForAccessibility(i);
                            k1dVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                k1dVar.I0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!k1dVar.isFinished) {
                    if (user == null) {
                        bm.f3(new rzc(k1dVar, (byte) 17));
                        return;
                    } else {
                        k1dVar.presentFragment(new v4d(user));
                        return;
                    }
                }
                return;
        }
    }
}

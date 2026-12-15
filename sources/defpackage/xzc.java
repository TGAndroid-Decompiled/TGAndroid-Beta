package defpackage;

import android.view.View;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class xzc implements cnc {
    public final byte a;
    public final m1d b;

    public xzc(m1d m1dVar, byte b) {
        this.a = b;
        this.b = m1dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        m1d m1dVar = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                m1dVar.J0.setClickable(!bool.booleanValue());
                m1dVar.K0.setClickable(!bool.booleanValue());
                if (bool.booleanValue()) {
                    m1dVar.k0 = 1;
                    m1dVar.x0.setPosition(1);
                    m1dVar.x0.post(new tzc(m1dVar, (byte) 9));
                    return;
                }
                return;
            case 1:
                m1dVar.q0 = ((String) obj).trim().toLowerCase(Locale.ROOT);
                akc[] akcVarArr = m1dVar.z0;
                akc akcVar = akcVarArr[1];
                if (akcVar != null) {
                    m1d.h1(akcVar, true);
                    akcVarArr[1].A0(0);
                    akcVarArr[1].post(new tzc(m1dVar, (byte) 9));
                    return;
                }
                return;
            case 2:
                float floatValue = ((Float) obj).floatValue();
                if (m1dVar.I0 != floatValue) {
                    m1dVar.I0 = floatValue;
                    float w = ds1.w(floatValue, 0.6f, 1.0f, 0.0f);
                    int i2 = 0;
                    while (true) {
                        int childCount = m1dVar.H0.getChildCount();
                        uyb uybVar = m1dVar.H0;
                        if (i2 < childCount) {
                            View childAt = uybVar.getChildAt(i2);
                            childAt.setAlpha(w);
                            childAt.setPivotY(0.0f);
                            childAt.setScaleY(1.0f - floatValue);
                            i2++;
                        } else {
                            if (floatValue != 0.0f) {
                                i = 4;
                            }
                            uybVar.setImportantForAccessibility(i);
                            m1dVar.H0.requestLayout();
                            return;
                        }
                    }
                } else {
                    return;
                }
            case 3:
                m1dVar.I0((String) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!m1dVar.isFinished) {
                    if (user == null) {
                        bm.f3(new tzc(m1dVar, (byte) 17));
                        return;
                    } else {
                        m1dVar.presentFragment(new x4d(user));
                        return;
                    }
                }
                return;
        }
    }
}

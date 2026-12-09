package defpackage;

import java.util.ArrayList;
public final class x7a extends xp {
    public final byte c;
    public final m9a d;

    public x7a(m9a m9aVar, byte b) {
        this.c = b;
        this.d = m9aVar;
    }

    @Override
    public final int i(int i) {
        int i2;
        byte b = this.c;
        m9a m9aVar = this.d;
        switch (b) {
            case 0:
                if (m9aVar.x0.indexOfKey(i) < 0 && m9aVar.A0.indexOfKey(i) < 0 && i != m9aVar.f && i != m9aVar.E && i != m9aVar.n && i != m9aVar.h && i != m9aVar.w && i != m9aVar.a && i != m9aVar.y) {
                    if ((i >= m9aVar.F && i < m9aVar.G) || m9aVar.R) {
                        return 8;
                    }
                    return 5;
                }
                return m9aVar.s0.J;
            default:
                v8a v8aVar = m9aVar.r0;
                int d = v8aVar.d(i);
                if (d == 6) {
                    return m9aVar.s0.J;
                }
                if (d == 5) {
                    return 8;
                }
                m9a m9aVar2 = v8aVar.s;
                if (m9aVar2.a0 == 14) {
                    ArrayList arrayList = m9aVar2.D1;
                    if (arrayList != null && i >= (i2 = v8aVar.c) && i - i2 < arrayList.size()) {
                        return 8;
                    }
                } else {
                    int i3 = v8aVar.c;
                    if (i > i3 && (i - i3) - 1 < m9aVar2.E1.size()) {
                        return 8;
                    }
                }
                return 5;
        }
    }
}

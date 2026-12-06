package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.util.List;
public final class w00 {
    public static final ig9 e;
    public static final w00 f;
    public static final ig9 g;
    public static final ct5 h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final ys5 c;
    public final ys5 d;

    static {
        ig9 u = ys5.u(12);
        e = u;
        f = new w00(ys5.u(v00.d), u, ig9.e);
        Object[] objArr = {2, 5, 6};
        i3f.a(3, objArr);
        g = ys5.o(3, objArr);
        cq cqVar = new cq(4);
        cqVar.x(5, 6);
        cqVar.x(17, 6);
        cqVar.x(7, 6);
        cqVar.x(30, 10);
        cqVar.x(18, 6);
        cqVar.x(6, 8);
        cqVar.x(8, 8);
        cqVar.x(14, 8);
        h = cqVar.e(true);
    }

    public w00(ig9 ig9Var, ys5 ys5Var, List list) {
        for (int i = 0; i < ig9Var.d; i++) {
            v00 v00Var = (v00) ig9Var.get(i);
            this.a.put(v00Var.a, v00Var);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.size(); i3++) {
            i2 = Math.max(i2, ((v00) this.a.valueAt(i3)).b);
        }
        this.b = i2;
        this.c = ys5.q(ys5Var);
        this.d = ys5.q(list);
    }

    public static ig9 a(int[] iArr, int i) {
        vs5 p = ys5.p();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            p.c(new v00(i2, i));
        }
        return p.f();
    }

    public static defpackage.w00 b(android.content.Context r8, android.content.Intent r9, defpackage.t00 r10, android.media.AudioDeviceInfo r11, java.util.List r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w00.b(android.content.Context, android.content.Intent, t00, android.media.AudioDeviceInfo, java.util.List):w00");
    }

    public final android.util.Pair c(defpackage.t00 r14, defpackage.or4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w00.c(t00, or4):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w00) {
                w00 w00Var = (w00) obj;
                if (dkc.m(this.a, w00Var.a) && this.b == w00Var.b && Objects.equals(this.c, w00Var.c) && Objects.equals(this.d, w00Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int n = dkc.n(this.a);
        int hashCode = Objects.hashCode(this.c);
        return Objects.hashCode(this.d) + ((hashCode + ((n + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}

package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wu0 implements yjf {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public wu0(int i, long j, ibd ibdVar, yjf yjfVar) {
        this.d = yjfVar;
        this.e = ibdVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final void a(Object obj) {
        String str;
        s8d s8dVar;
        int i;
        byte b = this.a;
        int i2 = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                l6f l6fVar = (l6f) obj3;
                jl3 jl3Var = (jl3) obj2;
                Boolean bool = (Boolean) obj;
                if (l6fVar != null) {
                    l6fVar.finishFragment();
                    jl3Var.removeSelfFromStack();
                } else {
                    jl3Var.finishFragment();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    if (j >= 0) {
                        s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
                        str = iif.l(b2);
                        s8dVar = b2;
                    } else {
                        iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 == null) {
                            str = "";
                            s8dVar = O0;
                        } else {
                            str = O0.title;
                            s8dVar = O0;
                        }
                    }
                    j41 b0 = j41.b0(T);
                    if (bool.booleanValue()) {
                        i = 2131752931;
                    } else {
                        i = 2131752930;
                    }
                    SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(s8dVar), X2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                yjf yjfVar = (yjf) obj3;
                ibd ibdVar = (ibd) obj2;
                e4g e4gVar = (e4g) obj;
                if (e4gVar != null) {
                    yjfVar.a(e4gVar);
                    return;
                }
                tq5 c = tq5.c(ibdVar.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.C1 = false;
                Point point = pm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.b0(c, (min / pm.p) + "_" + (max / pm.p) + "_f", null, ".jpg", ibdVar, 1);
                imageReceiver.k1 = new eh(yjfVar, this.b, this.c, (byte) 3);
                sq5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                idc idcVar = (idc) obj2;
                if (((Boolean) obj).booleanValue()) {
                    c41 G = uy7.h().G(2131623990, 3, rf6.a0(null, null, 2131749472, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                uy7.g(j);
                uy7.d.remove(uy7.a(i2, j));
                uy7.c();
                uy7.s(2131749432, idcVar.gift);
                return;
        }
    }

    public wu0(l6f l6fVar, jl3 jl3Var, long j, int i) {
        this.d = l6fVar;
        this.e = jl3Var;
        this.c = j;
        this.b = i;
    }

    public wu0(String str, long j, int i, idc idcVar) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = idcVar;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Build;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class y0c extends fg9 {
    public final Context c;
    public final a1c d;

    public y0c(a1c a1cVar, Context context) {
        this.d = a1cVar;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d.W0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        BlendMode blendMode;
        ka8 ka8Var = (ka8) hh9Var.a;
        a1c a1cVar = this.d;
        ka8Var.setPattern((TLRPC.TL_wallPaper) a1cVar.W0.get(i));
        ka8Var.getImageReceiver().p1 = new PorterDuffColorFilter(a1cVar.l1, a1cVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (a1cVar.b == 1) {
                int B0 = gyb.B0(gyb.Ae);
                long j = a1cVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = B0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (a1cVar.D1 instanceof d7d) {
                i2 = a1cVar.e1;
            }
            if (i2 != 0 && a1cVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = a1cVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            ka8Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        x0c x0cVar = new x0c(this);
        ?? mf0Var = new mf0(this.c);
        mf0Var.H = new RectF();
        int i3 = ilc.t0;
        mf0Var.K = i3;
        mf0Var.setRoundRadius(bm.M(6.0f));
        mf0Var.V = i2;
        mf0Var.U = x0cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(mf0Var, null);
        mf0Var.I = radialProgress2;
        radialProgress2.o(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        mf0Var.R = new Paint(3);
        mf0Var.T = lt3.q(i3).k();
        mf0Var.setOutlineProvider(new sj((byte) 7));
        mf0Var.setClipToOutline(true);
        return new hh9(mf0Var);
    }
}

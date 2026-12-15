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
public final class w0c extends dg9 {
    public final Context c;
    public final y0c d;

    public w0c(y0c y0cVar, Context context) {
        this.d = y0cVar;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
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
    public final void t(fh9 fh9Var, int i) {
        BlendMode blendMode;
        ia8 ia8Var = (ia8) fh9Var.a;
        y0c y0cVar = this.d;
        ia8Var.setPattern((TLRPC.TL_wallPaper) y0cVar.W0.get(i));
        ia8Var.getImageReceiver().p1 = new PorterDuffColorFilter(y0cVar.l1, y0cVar.u1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (y0cVar.b == 1) {
                int B0 = eyb.B0(eyb.Ae);
                long j = y0cVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = B0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (y0cVar.D1 instanceof b7d) {
                i2 = y0cVar.e1;
            }
            if (i2 != 0 && y0cVar.n1 >= 0.0f) {
                ImageReceiver imageReceiver = y0cVar.z0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.P(blendMode);
                return;
            }
            ia8Var.getImageReceiver().P(null);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.J1;
        v0c v0cVar = new v0c(this);
        ?? mf0Var = new mf0(this.c);
        mf0Var.H = new RectF();
        int i3 = glc.t0;
        mf0Var.K = i3;
        mf0Var.setRoundRadius(bm.M(6.0f));
        mf0Var.V = i2;
        mf0Var.U = v0cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(mf0Var, null);
        mf0Var.I = radialProgress2;
        radialProgress2.o(bm.M(30.0f), bm.M(30.0f), bm.M(70.0f), bm.M(70.0f));
        mf0Var.R = new Paint(3);
        mf0Var.T = lt3.q(i3).k();
        mf0Var.setOutlineProvider(new sj((byte) 7));
        mf0Var.setClipToOutline(true);
        return new fh9(mf0Var);
    }
}

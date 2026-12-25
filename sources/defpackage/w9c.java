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
public final class w9c extends tn9 {
    public final Context c;
    public final y9c d;

    public w9c(y9c y9cVar, Context context) {
        this.d = y9cVar;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d.Z0;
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
    public final void t(vo9 vo9Var, int i) {
        BlendMode blendMode;
        nh8 nh8Var = (nh8) vo9Var.a;
        y9c y9cVar = this.d;
        nh8Var.setPattern((TLRPC.TL_wallPaper) y9cVar.Z0.get(i));
        nh8Var.getImageReceiver().r1 = new PorterDuffColorFilter(y9cVar.o1, y9cVar.x1);
        if (Build.VERSION.SDK_INT >= 29) {
            int i2 = 0;
            if (y9cVar.b == 1) {
                int C0 = d7c.C0(d7c.Ae);
                long j = y9cVar.w.l;
                int i3 = (int) j;
                if (i3 == 0) {
                    if (j == 0) {
                        i2 = C0;
                    }
                } else {
                    i2 = i3;
                }
            } else if (y9cVar.G1 instanceof qid) {
                i2 = y9cVar.h1;
            }
            if (i2 != 0 && y9cVar.q1 >= 0.0f) {
                ImageReceiver imageReceiver = y9cVar.C0.getImageReceiver();
                blendMode = BlendMode.SOFT_LIGHT;
                imageReceiver.O(blendMode);
                return;
            }
            nh8Var.getImageReceiver().O(null);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2 = this.d.M1;
        v9c v9cVar = new v9c(this);
        ?? yg0Var = new yg0(this.c);
        yg0Var.K = new RectF();
        int i3 = yuc.w0;
        yg0Var.N = i3;
        yg0Var.setRoundRadius(cn.M(6.0f));
        yg0Var.b0 = i2;
        yg0Var.a0 = v9cVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(yg0Var, null);
        yg0Var.L = radialProgress2;
        radialProgress2.o(cn.M(30.0f), cn.M(30.0f), cn.M(70.0f), cn.M(70.0f));
        yg0Var.U = new Paint(3);
        yg0Var.W = gx3.q(i3).k();
        yg0Var.setOutlineProvider(new tk((byte) 5));
        yg0Var.setClipToOutline(true);
        return new vo9(yg0Var);
    }
}

package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class vv1 implements ResultCallback, md {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vv1(zv1 zv1Var, h14 h14Var, boolean z, nl7 nl7Var, int i) {
        this.c = zv1Var;
        this.d = h14Var;
        this.b = z;
        this.e = nl7Var;
        this.a = i;
    }

    @Override
    public final void n(pd pdVar, int i) {
        String charSequence;
        ra4 ra4Var = (ra4) this.c;
        na4 na4Var = (na4) this.d;
        t87 t87Var = (t87) this.e;
        if (na4Var.getText().toString().length() > this.a) {
            ol.A3(na4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {na4Var.getText()};
        tL_textWithEntities.entities = hw6.d0(ra4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ra4Var.a(t87Var, tL_textWithEntities, this.b);
        pdVar.dismiss();
    }

    @Override
    public final void onComplete(Object obj) {
        zv1 zv1Var = (zv1) this.c;
        h14 h14Var = (h14) this.d;
        nl7 nl7Var = (nl7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((m1d) pair.second).a;
            h14 h14Var2 = zv1Var.f;
            if (h14Var2 != null && longValue == h14Var2.h(zv1Var.q ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = zv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = h14Var.j(this.b ? 1 : 0).settings.intensity;
                nl7Var.F = ((m1d) pair.second).b;
                nl7Var.h();
                long j = zv1Var.G.qb;
                if (nl7Var.F != null) {
                    nl7Var.G = new Random(j).nextInt(nl7Var.F.size());
                    nl7Var.h();
                }
                nl7Var.u(i, bitmap);
                nl7Var.v(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                zv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new uv1(nl7Var, (byte) 2));
                zv1Var.i.setDuration(250L);
                zv1Var.i.start();
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public vv1(ra4 ra4Var, na4 na4Var, int i, t87 t87Var, boolean z) {
        this.c = ra4Var;
        this.d = na4Var;
        this.a = i;
        this.e = t87Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}

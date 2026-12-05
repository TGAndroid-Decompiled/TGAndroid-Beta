package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
public final class vv1 implements ResultCallback, nd {
    public final int a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vv1(zv1 zv1Var, i14 i14Var, boolean z, yl7 yl7Var, int i) {
        this.c = zv1Var;
        this.d = i14Var;
        this.b = z;
        this.e = yl7Var;
        this.a = i;
    }

    @Override
    public final void n(qd qdVar, int i) {
        String charSequence;
        qa4 qa4Var = (qa4) this.c;
        ma4 ma4Var = (ma4) this.d;
        e97 e97Var = (e97) this.e;
        if (ma4Var.getText().toString().length() > this.a) {
            pl.B3(ma4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ma4Var.getText()};
        tL_textWithEntities.entities = sw6.d0(qa4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        qa4Var.a(e97Var, tL_textWithEntities, this.b);
        qdVar.dismiss();
    }

    @Override
    public final void onComplete(Object obj) {
        zv1 zv1Var = (zv1) this.c;
        i14 i14Var = (i14) this.d;
        yl7 yl7Var = (yl7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((c3d) pair.second).a;
            i14 i14Var2 = zv1Var.f;
            if (i14Var2 != null && longValue == i14Var2.h(zv1Var.q ? 1 : 0) && bitmap != null) {
                ValueAnimator valueAnimator = zv1Var.i;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int i = i14Var.j(this.b ? 1 : 0).settings.intensity;
                yl7Var.J = ((c3d) pair.second).b;
                yl7Var.h();
                long j = zv1Var.G.qb;
                if (yl7Var.J != null) {
                    yl7Var.K = new Random(j).nextInt(yl7Var.J.size());
                    yl7Var.h();
                }
                yl7Var.u(i, bitmap);
                yl7Var.v(this.a);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                zv1Var.i = ofFloat;
                ofFloat.addUpdateListener(new uv1(yl7Var, (byte) 2));
                zv1Var.i.setDuration(250L);
                zv1Var.i.start();
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public vv1(qa4 qa4Var, ma4 ma4Var, int i, e97 e97Var, boolean z) {
        this.c = qa4Var;
        this.d = ma4Var;
        this.a = i;
        this.e = e97Var;
        this.b = z;
    }

    @Override
    public final void onError(Throwable th) {
    }
}

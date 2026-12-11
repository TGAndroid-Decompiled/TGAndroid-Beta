package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
public abstract class wjb {
    public float b;
    public ima d;
    public ImageReceiver e;
    public fd8 f;
    public boolean a = false;
    public final RectF c = new RectF();

    public static ujb b(jma jmaVar) {
        if (jmaVar == null) {
            return null;
        }
        lf0 imageView = jmaVar.getImageView();
        ujb ujbVar = new ujb(imageView, (byte) 2);
        int[] iArr = new int[2];
        imageView.getLocationOnScreen(iArr);
        int i = iArr[0];
        float height = imageView.getHeight() + iArr[1];
        RectF rectF = ujbVar.c;
        rectF.set(i, iArr[1], imageView.getWidth() + i, height);
        ujbVar.d = new ima(imageView.getContext(), null, false, 2131231622, jmaVar.E);
        ujbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
        return ujbVar;
    }

    public static vjb c(xi3 xi3Var) {
        if (xi3Var != null) {
            ImageReceiver imageReceiver = xi3Var.r;
            if (xi3Var.getRootView() != null) {
                float f = imageReceiver.N0;
                vjb vjbVar = new vjb(xi3Var, f / 2.0f);
                int[] iArr = new int[2];
                float[] fArr = new float[2];
                xi3Var.getRootView().getLocationOnScreen(iArr);
                am.s1(xi3Var, (ViewGroup) xi3Var.getRootView(), fArr);
                float f2 = iArr[0] + fArr[0] + imageReceiver.L0;
                float f3 = iArr[1] + fArr[1] + imageReceiver.M0;
                RectF rectF = vjbVar.c;
                rectF.set(f2, f3, f2 + f, f + f3);
                vjbVar.e = imageReceiver;
                vjbVar.b = Math.max(rectF.width(), rectF.height()) / 2.0f;
                return vjbVar;
            }
            return null;
        }
        return null;
    }

    public static ujb d(ukb ukbVar) {
        zd8 currentPeerView;
        fd8 fd8Var;
        float x;
        if (ukbVar != null) {
            ujb ujbVar = new ujb(ukbVar, (byte) 1);
            kkb kkbVar = ukbVar.o0;
            if (kkbVar != null && (currentPeerView = kkbVar.getCurrentPeerView()) != null && (fd8Var = currentPeerView.C0) != null) {
                ikb ikbVar = ukbVar.s;
                float f = 0.0f;
                if (ikbVar == null) {
                    x = 0.0f;
                } else {
                    x = ikbVar.getX();
                }
                ikb ikbVar2 = ukbVar.s;
                if (ikbVar2 != null) {
                    f = ikbVar2.getY();
                }
                ujbVar.c.set(fd8Var.getX() + currentPeerView.getX() + ukbVar.Y + x + ukbVar.w.getLeft(), fd8Var.getY() + currentPeerView.getY() + ukbVar.X + f + ukbVar.w.getTop(), (((x + ukbVar.Y) + ukbVar.w.getRight()) - (ukbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - fd8Var.getRight()), (((f + ukbVar.X) + ukbVar.w.getBottom()) - (ukbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - fd8Var.getBottom()));
                ujbVar.a = true;
                ujbVar.b = am.M(8.0f);
                zd8 w = ukbVar.w();
                if (w != null) {
                    ujbVar.f = w.C0;
                }
                return ujbVar;
            }
            return null;
        }
        return null;
    }

    public abstract void e();

    public abstract void f(boolean z);

    public void a(Canvas canvas, float f) {
    }
}

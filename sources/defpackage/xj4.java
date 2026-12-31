package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class xj4 extends FrameLayout implements tue {
    public final wue a;
    public final wf0 b;
    public final TextView c;
    public in2 d;
    public yj4 e;

    public xj4(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        addView(wf0Var, g2i.c(30.0f, 30));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        addView(textView, g2i.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        updateColors();
    }

    public void setData(yj4 yj4Var) {
        this.e = yj4Var;
        wf0 wf0Var = this.b;
        wf0Var.getImageReceiver().f();
        byte b = yj4Var.d;
        String str = yj4Var.c;
        TextView textView = this.c;
        wue wueVar = this.a;
        float f = 16.0f;
        if (b == 7) {
            in2 K = ave.K(pm.M(32.0f), 2131230999);
            this.d = K;
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            K.e = M;
            K.f = M2;
            ave.A1(this.d, ave.u0(ave.xi, wueVar), false);
            ave.A1(this.d, ave.u0(ave.Bi, wueVar), true);
            wf0Var.setImageDrawable(this.d);
            textView.setText(str);
            return;
        }
        in2 K2 = ave.K(pm.M(32.0f), yj4Var.a);
        this.d = K2;
        int i = ave.xi;
        ave.A1(K2, ave.u0(i, wueVar), false);
        in2 in2Var = this.d;
        int i2 = ave.Bi;
        ave.A1(in2Var, ave.u0(i2, wueVar), true);
        if (yj4Var.d == 4) {
            TLObject tLObject = yj4Var.f;
            if (tLObject instanceof s8d) {
                s8d s8dVar = (s8d) tLObject;
                if (zhf.h(zhf.w0).f().id == s8dVar.id) {
                    in2 K3 = ave.K(pm.M(32.0f), 2131231006);
                    int M3 = pm.M(16.0f);
                    int M4 = pm.M(16.0f);
                    K3.e = M3;
                    K3.f = M4;
                    ave.A1(K3, ave.u0(i, wueVar), false);
                    ave.A1(K3, ave.u0(i2, wueVar), true);
                    wf0Var.setImageDrawable(K3);
                } else {
                    wf0Var.getImageReceiver().o0(pm.M(16.0f));
                    wf0Var.getImageReceiver().S(s8dVar, this.d, null);
                }
            } else if (tLObject instanceof iqb) {
                iqb iqbVar = (iqb) tLObject;
                ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                if (gd2.Y(iqbVar)) {
                    f = 10.0f;
                }
                imageReceiver.o0(pm.M(f));
                wf0Var.getImageReceiver().S(iqbVar, this.d, null);
            }
        } else {
            wf0Var.setImageDrawable(this.d);
        }
        textView.setText(str);
    }

    @Override
    public final void updateColors() {
        yj4 yj4Var;
        boolean z = getBackground() instanceof ShapeDrawable;
        wue wueVar = this.a;
        if (z) {
            ave.B1(ave.u0(ave.Li, wueVar), getBackground());
            invalidate();
        } else {
            setBackground(ave.Z(pm.M(28.0f), ave.u0(ave.Li, wueVar)));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(ave.u0(ave.A6, wueVar));
        }
        in2 in2Var = this.d;
        if (in2Var != null && (yj4Var = this.e) != null) {
            if (yj4Var.d == 7) {
                ave.A1(in2Var, ave.u0(ave.xi, wueVar), false);
                ave.A1(this.d, ave.u0(ave.Bi, wueVar), true);
                return;
            }
            ave.A1(in2Var, ave.u0(ave.xi, wueVar), false);
            ave.A1(this.d, ave.u0(ave.Bi, wueVar), true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y53 extends no9 {
    public final z53 c;

    public y53(z53 z53Var) {
        this.c = z53Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        z53 z53Var = this.c;
        if (z53Var.T1) {
            return z53Var.S1.size() + 3;
        }
        if (z53Var.U1) {
            return 2;
        }
        return 1;
    }

    @Override
    public final int d(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        TLObject O0;
        String str;
        boolean z;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            z53 z53Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) z53Var.S1.get(i - 3);
            long F1 = vh7.F1(peer);
            int i3 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
            int i4 = z53Var.a;
            if (i3 > 0) {
                O0 = kq7.w1(i4).b2(Long.valueOf(F1));
                str = qo6.M0(2131742794, null);
            } else {
                O0 = kq7.w1(i4).O0(Long.valueOf(-F1));
                str = null;
            }
            dp5 dp5Var = (dp5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            dp5Var.e(O0, null, str, z);
            if (peer != z53Var.X1) {
                z2 = false;
            }
            dp5Var.c(z2, false);
        } else if (i2 == 2) {
            or5 or5Var = (or5) view;
            or5Var.setTextSize(15.0f);
            or5Var.setPadding(0, 0, 0, an.M(2.0f));
            or5Var.setText(qo6.M0(2131742888, null).replace(":", ""));
        } else if (i2 == 1) {
            ((xod) view).setText(an.J2(an.S2(qo6.M0(2131742875, null), ord.F6, 0, new xc2(this, (byte) 23), null), true, an.M(1.0f), an.M(1.0f)));
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        z53 z53Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = z53Var.V1;
                    ?? t1Var = new t1((byte) 5, context, false);
                    t1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624340, 112, 112, null);
                    imageView.d();
                    t1Var.addView(imageView, tzg.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(an.o());
                    if (z) {
                        a0 = qo6.a0(null, null, 2131744356, new Object[0]);
                    } else {
                        a0 = qo6.a0(null, null, 2131744353, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    qsd.X(textView, ord.A6, null);
                    t1Var.addView(textView, tzg.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    qsd.X(textView2, ord.d5, null);
                    if (z) {
                        a02 = qo6.a0(null, null, 2131742903, new Object[0]);
                    } else {
                        a02 = qo6.a0(null, null, 2131742778, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView2, tzg.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = t1Var;
                } else {
                    frameLayout = new dp5(context, 1, 0, false);
                }
            } else {
                frameLayout = new or5(context, 22);
            }
        } else {
            xod xodVar = new xod(context);
            qsd.h(ord.U6, z53Var.K0, xodVar);
            xodVar.setTopPadding(17);
            xodVar.setBottomPadding(17);
            frameLayout = xodVar;
        }
        frameLayout.setLayoutParams(new bp9(-1, -2));
        return new pp9(frameLayout);
    }
}

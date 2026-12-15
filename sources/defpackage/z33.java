package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z33 extends dg9 {
    public final a43 c;

    public z33(a43 a43Var) {
        this.c = a43Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        a43 a43Var = this.c;
        if (a43Var.Q1) {
            return a43Var.P1.size() + 3;
        }
        if (a43Var.R1) {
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
    public final void t(fh9 fh9Var, int i) {
        TLObject M0;
        String str;
        boolean z;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        boolean z2 = true;
        if (i2 == 3) {
            a43 a43Var = this.c;
            TLRPC.Peer peer = (TLRPC.Peer) a43Var.P1.get(i - 3);
            long C1 = bb7.C1(peer);
            int i3 = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
            int i4 = a43Var.a;
            if (i3 > 0) {
                M0 = mj7.s1(i4).X1(Long.valueOf(C1));
                str = ii6.M0(2131742903, null);
            } else {
                M0 = mj7.s1(i4).M0(Long.valueOf(-C1));
                str = null;
            }
            kj5 kj5Var = (kj5) view;
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            kj5Var.e(M0, null, str, z);
            if (peer != a43Var.U1) {
                z2 = false;
            }
            kj5Var.c(z2, false);
        } else if (i2 == 2) {
            wl5 wl5Var = (wl5) view;
            wl5Var.setTextSize(15.0f);
            wl5Var.setPadding(0, 0, 0, bm.M(2.0f));
            wl5Var.setText(ii6.M0(2131742997, null).replace(":", ""));
        } else if (i2 == 1) {
            ((ovb) view).setText(bm.H2(bm.Q2(ii6.M0(2131742984, null), eyb.F6, 0, new pe2(this, (byte) 21), null), true, bm.M(1.0f), bm.M(1.0f)));
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        String a0;
        String a02;
        Context context = viewGroup.getContext();
        a43 a43Var = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    boolean z = a43Var.S1;
                    ?? u1Var = new u1((byte) 5, context, false);
                    u1Var.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var.addView(imageView, j3f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    if (z) {
                        a0 = ii6.a0(null, null, 2131744463, new Object[0]);
                    } else {
                        a0 = ii6.a0(null, null, 2131744460, new Object[0]);
                    }
                    textView.setText(a0);
                    textView.setTextSize(1, 20.0f);
                    gzb.X(textView, eyb.A6, null);
                    u1Var.addView(textView, j3f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    gzb.X(textView2, eyb.d5, null);
                    if (z) {
                        a02 = ii6.a0(null, null, 2131743012, new Object[0]);
                    } else {
                        a02 = ii6.a0(null, null, 2131742887, new Object[0]);
                    }
                    textView2.setText(a02);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var.addView(textView2, j3f.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = u1Var;
                } else {
                    frameLayout = new kj5(context, 1, 0, false);
                }
            } else {
                frameLayout = new wl5(context, 22);
            }
        } else {
            ovb ovbVar = new ovb(context);
            gzb.h(eyb.U6, a43Var.H0, ovbVar);
            ovbVar.setTopPadding(17);
            ovbVar.setBottomPadding(17);
            frameLayout = ovbVar;
        }
        frameLayout.setLayoutParams(new rg9(-1, -2));
        return new fh9(frameLayout);
    }
}

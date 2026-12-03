package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class w5a extends kc9 {
    public final x6a c;

    public w5a(x6a x6aVar) {
        this.c = x6aVar;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i == 2 || i == 1 || i == 3 || i == 8) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.v0;
    }

    @Override
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override
    public final int d(int i) {
        x6a x6aVar = this.c;
        if (i == x6aVar.a) {
            return 7;
        }
        if (i < x6aVar.b || i >= x6aVar.c) {
            if (i < x6aVar.d || i >= x6aVar.e) {
                if (i >= x6aVar.F && i < x6aVar.G) {
                    return 1;
                }
                if (i < x6aVar.r || i >= x6aVar.s) {
                    if (x6aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (x6aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == x6aVar.w) {
                        return 6;
                    }
                    if (x6aVar.x0.indexOfKey(i) < 0 && i != x6aVar.f && i != x6aVar.E && i != x6aVar.n && i != x6aVar.h && i != x6aVar.y) {
                        if (i == x6aVar.x) {
                            return 8;
                        }
                        return 3;
                    }
                    return 0;
                }
                return 3;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.od9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5a.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        l69 l69Var;
        int o;
        x6a x6aVar = this.c;
        int i2 = x6aVar.a0;
        rtb rtbVar = x6aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = x6aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            l69Var = new c6a(x6aVar, context, z);
        } else if (i == 2) {
            l69Var = new ImageView(x6aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = x6aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (x6aVar.h1) {
                    o = wtb.v(x6aVar.g1, wtb.p1(0.4f, wtb.w0(null, wtb.d6, false)));
                } else {
                    o = lo2.o(wtb.w0(null, wtb.Lf, false), 99);
                }
                if (x6aVar.h1) {
                    textView.setBackground(wtb.b0(ol.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = wtb.b0(ol.M(11.0f), o);
                    qub g = uub.g(wtb.Lf, 99);
                    textView.setBackground(b0);
                    uub.j(textView, b0, g, null, null);
                }
                textView.setTypeface(ol.o());
                textView.setPadding(ol.M(4.0f), ol.M(1.66f), ol.M(4.0f), ol.M(2.0f));
                frameLayout.addView(textView, sye.e(-2, -2, 17));
                l69Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(x6aVar.getContext());
                zi ziVar = new zi(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = ziVar;
                ziVar.b(0.3f, 250L, j63.h);
                ziVar.setTextSize(ol.M(14.0f));
                ziVar.setTypeface(ol.o());
                uub.U(ziVar, wtb.Ji, rtbVar);
                ziVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = wtb.Fi;
                eg0 e = ntb.e(wtb.v0(i3, rtbVar), 8.0f);
                qub M = uub.M(i3);
                qub e2 = uub.e(i3);
                frameLayout3.setBackground(e);
                uub.j(frameLayout3, e, M, e2, rtbVar);
                frameLayout3.addView(ziVar, sye.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, sye.c(-1.0f, -1));
                tp8 tp8Var = new tp8(rtbVar, frameLayout2.getContext(), false);
                frameLayout2.c = tp8Var;
                tp8Var.setIcon(2131624312);
                frameLayout2.addView(tp8Var, sye.c(-1.0f, -1));
                l69Var = frameLayout2;
            } else if (i == 6) {
                l69 l69Var2 = new l69(x6aVar.getContext(), (byte) 1);
                l69Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    l69Var2.setText(of6.M0(2131745363, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    l69Var2.setText(of6.M0(2131746094, null));
                } else {
                    l69Var2.setText(of6.M0(2131751133, null));
                }
                l69Var2.setGravity(17);
                uub.X(l69Var2, wtb.y6, rtbVar);
                l69Var = l69Var2;
            } else if (i == 7) {
                View sm4Var = new sm4(x6aVar.getContext(), 52, (byte) 0);
                sm4Var.setTag("searchbox");
                l69Var = sm4Var;
            } else {
                l69Var = new g6a(x6aVar, x6aVar.getContext());
            }
        } else {
            g6a g6aVar = new g6a(x6aVar, x6aVar.getContext());
            if (i == 8) {
                g6aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(g6aVar);
                g6aVar.h = imageReceiver;
                g6aVar.r = imageReceiver;
                imageReceiver.g0(x6aVar.O);
                x6aVar.P = g6aVar;
                g6aVar.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            }
            l69Var = g6aVar;
        }
        if (x6aVar.g()) {
            l69Var.setScaleX(0.0f);
            l69Var.setScaleY(0.0f);
        }
        return new od9(l69Var);
    }
}

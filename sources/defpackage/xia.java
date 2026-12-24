package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class xia extends to9 {
    public final xja c;

    public xia(xja xjaVar) {
        this.c = xjaVar;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 2 || i == 1 || i == 3 || i == 8) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.y0;
    }

    @Override
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override
    public final int d(int i) {
        xja xjaVar = this.c;
        if (i == xjaVar.a) {
            return 7;
        }
        if (i < xjaVar.b || i >= xjaVar.c) {
            if (i < xjaVar.d || i >= xjaVar.e) {
                if (i >= xjaVar.I && i < xjaVar.J) {
                    return 1;
                }
                if (i < xjaVar.r || i >= xjaVar.s) {
                    if (xjaVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (xjaVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == xjaVar.w) {
                        return 6;
                    }
                    if (xjaVar.A0.indexOfKey(i) < 0 && i != xjaVar.f && i != xjaVar.H && i != xjaVar.n && i != xjaVar.h && i != xjaVar.y) {
                        if (i == xjaVar.x) {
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
    public final void t(defpackage.vp9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xia.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        wi9 wi9Var;
        int p;
        ValueAnimator valueAnimator;
        xja xjaVar = this.c;
        int i2 = xjaVar.d0;
        h8c h8cVar = xjaVar.d1;
        boolean z = false;
        if (i == 0) {
            Context context = xjaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            wi9Var = new dja(xjaVar, context, z);
        } else if (i == 2) {
            wi9Var = new ImageView(xjaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = xjaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (xjaVar.k1) {
                    p = l8c.s(xjaVar.j1, l8c.q1(0.4f, l8c.v0(null, l8c.X5, false)));
                } else {
                    p = or2.p(l8c.v0(null, l8c.Ff, false), 99);
                }
                if (xjaVar.k1) {
                    textView.setBackground(l8c.Z(cn.M(11.0f), p));
                } else {
                    ShapeDrawable Z = l8c.Z(cn.M(11.0f), p);
                    j9c g = n9c.g(l8c.Ff, 99);
                    textView.setBackground(Z);
                    n9c.j(textView, Z, g, null, null);
                }
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(4.0f), cn.M(1.66f), cn.M(4.0f), cn.M(2.0f));
                frameLayout.addView(textView, mgf.e(-2, -2, 17));
                wi9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(xjaVar.getContext());
                nk nkVar = new nk(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = nkVar;
                nkVar.b(0.3f, 250L, m93.h);
                nkVar.setTextSize(cn.M(14.0f));
                nkVar.setTypeface(cn.o());
                n9c.U(nkVar, l8c.Bi, h8cVar);
                nkVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = l8c.xi;
                l4a e = d8c.e(l8c.u0(i3, h8cVar), 8.0f);
                j9c M = n9c.M(i3);
                j9c e2 = n9c.e(i3);
                frameLayout3.setBackground(e);
                n9c.j(frameLayout3, e, M, e2, h8cVar);
                frameLayout3.addView(nkVar, mgf.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, mgf.c(-1.0f, -1));
                q19 q19Var = new q19(h8cVar, frameLayout2.getContext(), false);
                frameLayout2.c = q19Var;
                q19Var.setIcon(2131624327);
                frameLayout2.addView(q19Var, mgf.c(-1.0f, -1));
                wi9Var = frameLayout2;
            } else if (i == 6) {
                wi9 wi9Var2 = new wi9(xjaVar.getContext(), (byte) 1);
                wi9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    wi9Var2.setText(xo6.M0(2131745201, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    wi9Var2.setText(xo6.M0(2131745941, null));
                } else {
                    wi9Var2.setText(xo6.M0(2131751099, null));
                }
                wi9Var2.setGravity(17);
                n9c.X(wi9Var2, l8c.s6, h8cVar);
                wi9Var = wi9Var2;
            } else if (i == 7) {
                View ws4Var = new ws4(xjaVar.getContext(), 52, (byte) 0);
                ws4Var.setTag("searchbox");
                wi9Var = ws4Var;
            } else {
                wi9Var = new hja(xjaVar, xjaVar.getContext());
            }
        } else {
            hja hjaVar = new hja(xjaVar, xjaVar.getContext());
            if (i == 8) {
                hjaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(hjaVar);
                hjaVar.f = imageReceiver;
                hjaVar.n = imageReceiver;
                imageReceiver.f0(xjaVar.R);
                xjaVar.S = hjaVar;
                hjaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            }
            wi9Var = hjaVar;
        }
        if (xjaVar.a0 || ((valueAnimator = xjaVar.Z1) != null && valueAnimator.isRunning())) {
            wi9Var.setScaleX(0.0f);
            wi9Var.setScaleY(0.0f);
        }
        return new vp9(wi9Var);
    }
}

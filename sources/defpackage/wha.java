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
public final class wha extends tn9 {
    public final xia c;

    public wha(xia xiaVar) {
        this.c = xiaVar;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        xia xiaVar = this.c;
        if (i == xiaVar.a) {
            return 7;
        }
        if (i < xiaVar.b || i >= xiaVar.c) {
            if (i < xiaVar.d || i >= xiaVar.e) {
                if (i >= xiaVar.I && i < xiaVar.J) {
                    return 1;
                }
                if (i < xiaVar.r || i >= xiaVar.s) {
                    if (xiaVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (xiaVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == xiaVar.w) {
                        return 6;
                    }
                    if (xiaVar.A0.indexOfKey(i) < 0 && i != xiaVar.f && i != xiaVar.H && i != xiaVar.n && i != xiaVar.h && i != xiaVar.y) {
                        if (i == xiaVar.x) {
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
    public final void t(defpackage.vo9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wha.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        wh9 wh9Var;
        int p;
        ValueAnimator valueAnimator;
        xia xiaVar = this.c;
        int i2 = xiaVar.d0;
        z6c z6cVar = xiaVar.d1;
        boolean z = false;
        if (i == 0) {
            Context context = xiaVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            wh9Var = new cia(xiaVar, context, z);
        } else if (i == 2) {
            wh9Var = new ImageView(xiaVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = xiaVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (xiaVar.k1) {
                    p = d7c.s(xiaVar.j1, d7c.q1(0.4f, d7c.v0(null, d7c.X5, false)));
                } else {
                    p = mr2.p(d7c.v0(null, d7c.Ff, false), 99);
                }
                if (xiaVar.k1) {
                    textView.setBackground(d7c.Z(cn.M(11.0f), p));
                } else {
                    ShapeDrawable Z = d7c.Z(cn.M(11.0f), p);
                    b8c g = f8c.g(d7c.Ff, 99);
                    textView.setBackground(Z);
                    f8c.j(textView, Z, g, null, null);
                }
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(4.0f), cn.M(1.66f), cn.M(4.0f), cn.M(2.0f));
                frameLayout.addView(textView, eff.e(-2, -2, 17));
                wh9Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(xiaVar.getContext());
                nk nkVar = new nk(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = nkVar;
                nkVar.b(0.3f, 250L, k93.h);
                nkVar.setTextSize(cn.M(14.0f));
                nkVar.setTypeface(cn.o());
                f8c.U(nkVar, d7c.Bi, z6cVar);
                nkVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = d7c.xi;
                k3a e = v6c.e(d7c.u0(i3, z6cVar), 8.0f);
                b8c M = f8c.M(i3);
                b8c e2 = f8c.e(i3);
                frameLayout3.setBackground(e);
                f8c.j(frameLayout3, e, M, e2, z6cVar);
                frameLayout3.addView(nkVar, eff.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, eff.c(-1.0f, -1));
                r09 r09Var = new r09(z6cVar, frameLayout2.getContext(), false);
                frameLayout2.c = r09Var;
                r09Var.setIcon(2131624327);
                frameLayout2.addView(r09Var, eff.c(-1.0f, -1));
                wh9Var = frameLayout2;
            } else if (i == 6) {
                wh9 wh9Var2 = new wh9(xiaVar.getContext(), (byte) 1);
                wh9Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    wh9Var2.setText(uo6.M0(2131745204, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    wh9Var2.setText(uo6.M0(2131745944, null));
                } else {
                    wh9Var2.setText(uo6.M0(2131751099, null));
                }
                wh9Var2.setGravity(17);
                f8c.X(wh9Var2, d7c.s6, z6cVar);
                wh9Var = wh9Var2;
            } else if (i == 7) {
                View us4Var = new us4(xiaVar.getContext(), 52, (byte) 0);
                us4Var.setTag("searchbox");
                wh9Var = us4Var;
            } else {
                wh9Var = new gia(xiaVar, xiaVar.getContext());
            }
        } else {
            gia giaVar = new gia(xiaVar, xiaVar.getContext());
            if (i == 8) {
                giaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(giaVar);
                giaVar.f = imageReceiver;
                giaVar.n = imageReceiver;
                imageReceiver.f0(xiaVar.R);
                xiaVar.S = giaVar;
                giaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            }
            wh9Var = giaVar;
        }
        if (xiaVar.a0 || ((valueAnimator = xiaVar.Z1) != null && valueAnimator.isRunning())) {
            wh9Var.setScaleX(0.0f);
            wh9Var.setScaleY(0.0f);
        }
        return new vo9(wh9Var);
    }
}

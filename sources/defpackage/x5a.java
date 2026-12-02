package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class x5a extends lc9 {
    public final y6a c;

    public x5a(y6a y6aVar) {
        this.c = y6aVar;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        y6a y6aVar = this.c;
        if (i == y6aVar.a) {
            return 7;
        }
        if (i < y6aVar.b || i >= y6aVar.c) {
            if (i < y6aVar.d || i >= y6aVar.e) {
                if (i >= y6aVar.F && i < y6aVar.G) {
                    return 1;
                }
                if (i < y6aVar.r || i >= y6aVar.s) {
                    if (y6aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (y6aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == y6aVar.w) {
                        return 6;
                    }
                    if (y6aVar.x0.indexOfKey(i) < 0 && i != y6aVar.f && i != y6aVar.E && i != y6aVar.n && i != y6aVar.h && i != y6aVar.y) {
                        if (i == y6aVar.x) {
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
    public final void t(defpackage.pd9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x5a.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        m69 m69Var;
        int o;
        y6a y6aVar = this.c;
        int i2 = y6aVar.a0;
        stb stbVar = y6aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = y6aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            m69Var = new d6a(y6aVar, context, z);
        } else if (i == 2) {
            m69Var = new ImageView(y6aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = y6aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (y6aVar.h1) {
                    o = xtb.v(y6aVar.g1, xtb.p1(0.4f, xtb.w0(null, xtb.d6, false)));
                } else {
                    o = lo2.o(xtb.w0(null, xtb.Lf, false), 99);
                }
                if (y6aVar.h1) {
                    textView.setBackground(xtb.b0(ol.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = xtb.b0(ol.M(11.0f), o);
                    rub g = vub.g(xtb.Lf, 99);
                    textView.setBackground(b0);
                    vub.j(textView, b0, g, null, null);
                }
                textView.setTypeface(ol.o());
                textView.setPadding(ol.M(4.0f), ol.M(1.66f), ol.M(4.0f), ol.M(2.0f));
                frameLayout.addView(textView, tye.e(-2, -2, 17));
                m69Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(y6aVar.getContext());
                zi ziVar = new zi(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = ziVar;
                ziVar.b(0.3f, 250L, j63.h);
                ziVar.setTextSize(ol.M(14.0f));
                ziVar.setTypeface(ol.o());
                vub.U(ziVar, xtb.Ji, stbVar);
                ziVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = xtb.Fi;
                eg0 e = otb.e(xtb.v0(i3, stbVar), 8.0f);
                rub M = vub.M(i3);
                rub e2 = vub.e(i3);
                frameLayout3.setBackground(e);
                vub.j(frameLayout3, e, M, e2, stbVar);
                frameLayout3.addView(ziVar, tye.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, tye.c(-1.0f, -1));
                up8 up8Var = new up8(stbVar, frameLayout2.getContext(), false);
                frameLayout2.c = up8Var;
                up8Var.setIcon(2131624312);
                frameLayout2.addView(up8Var, tye.c(-1.0f, -1));
                m69Var = frameLayout2;
            } else if (i == 6) {
                m69 m69Var2 = new m69(y6aVar.getContext(), (byte) 1);
                m69Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    m69Var2.setText(pf6.M0(2131745363, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    m69Var2.setText(pf6.M0(2131746094, null));
                } else {
                    m69Var2.setText(pf6.M0(2131751133, null));
                }
                m69Var2.setGravity(17);
                vub.X(m69Var2, xtb.y6, stbVar);
                m69Var = m69Var2;
            } else if (i == 7) {
                View tm4Var = new tm4(y6aVar.getContext(), 52, (byte) 0);
                tm4Var.setTag("searchbox");
                m69Var = tm4Var;
            } else {
                m69Var = new h6a(y6aVar, y6aVar.getContext());
            }
        } else {
            h6a h6aVar = new h6a(y6aVar, y6aVar.getContext());
            if (i == 8) {
                h6aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(h6aVar);
                h6aVar.h = imageReceiver;
                h6aVar.r = imageReceiver;
                imageReceiver.g0(y6aVar.O);
                y6aVar.P = h6aVar;
                h6aVar.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            }
            m69Var = h6aVar;
        }
        if (y6aVar.g()) {
            m69Var.setScaleX(0.0f);
            m69Var.setScaleY(0.0f);
        }
        return new pd9(m69Var);
    }
}

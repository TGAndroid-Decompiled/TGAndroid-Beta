package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
public final class x2a extends k99 {
    public final y3a c;

    public x2a(y3a y3aVar) {
        this.c = y3aVar;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        y3a y3aVar = this.c;
        if (i == y3aVar.a) {
            return 7;
        }
        if (i < y3aVar.b || i >= y3aVar.c) {
            if (i < y3aVar.d || i >= y3aVar.e) {
                if (i >= y3aVar.F && i < y3aVar.G) {
                    return 1;
                }
                if (i < y3aVar.r || i >= y3aVar.s) {
                    if (y3aVar.z0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (y3aVar.A0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == y3aVar.w) {
                        return 6;
                    }
                    if (y3aVar.x0.indexOfKey(i) < 0 && i != y3aVar.f && i != y3aVar.E && i != y3aVar.n && i != y3aVar.h && i != y3aVar.y) {
                        if (i == y3aVar.x) {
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
    public final void t(defpackage.na9 r36, int r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x2a.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        k39 k39Var;
        int o;
        y3a y3aVar = this.c;
        int i2 = y3aVar.a0;
        kqb kqbVar = y3aVar.a1;
        boolean z = false;
        if (i == 0) {
            Context context = y3aVar.getContext();
            if (i2 == 6) {
                z = true;
            }
            k39Var = new d3a(y3aVar, context, z);
        } else if (i == 2) {
            k39Var = new ImageView(y3aVar.getContext());
        } else if (i != 3 && i != 1 && i != 8) {
            if (i == 4) {
                Context context2 = y3aVar.getContext();
                ?? frameLayout = new FrameLayout(context2);
                TextView textView = new TextView(context2);
                frameLayout.a = textView;
                textView.setTextSize(1, 12.0f);
                textView.setTextColor(-1);
                if (y3aVar.h1) {
                    o = pqb.v(y3aVar.g1, pqb.p1(0.4f, pqb.w0(null, pqb.d6, false)));
                } else {
                    o = en2.o(pqb.w0(null, pqb.Lf, false), 99);
                }
                if (y3aVar.h1) {
                    textView.setBackground(pqb.b0(gl.M(11.0f), o));
                } else {
                    ShapeDrawable b0 = pqb.b0(gl.M(11.0f), o);
                    jrb g = nrb.g(pqb.Lf, 99);
                    textView.setBackground(b0);
                    nrb.j(textView, b0, g, null, null);
                }
                textView.setTypeface(gl.o());
                textView.setPadding(gl.M(4.0f), gl.M(1.66f), gl.M(4.0f), gl.M(2.0f));
                frameLayout.addView(textView, que.e(-2, -2, 17));
                k39Var = frameLayout;
            } else if (i == 5) {
                ?? frameLayout2 = new FrameLayout(y3aVar.getContext());
                ri riVar = new ri(frameLayout2.getContext(), false, false, false, (byte) 3);
                frameLayout2.b = riVar;
                riVar.b(0.3f, 250L, t43.h);
                riVar.setTextSize(gl.M(14.0f));
                riVar.setTypeface(gl.o());
                nrb.U(riVar, pqb.Ji, kqbVar);
                riVar.setGravity(17);
                FrameLayout frameLayout3 = new FrameLayout(frameLayout2.getContext());
                frameLayout2.a = frameLayout3;
                int i3 = pqb.Fi;
                hf0 e = gqb.e(pqb.v0(i3, kqbVar), 8.0f);
                jrb M = nrb.M(i3);
                jrb e2 = nrb.e(i3);
                frameLayout3.setBackground(e);
                nrb.j(frameLayout3, e, M, e2, kqbVar);
                frameLayout3.addView(riVar, que.e(-1, -2, 17));
                frameLayout2.addView(frameLayout3, que.c(-1.0f, -1));
                rm8 rm8Var = new rm8(kqbVar, frameLayout2.getContext(), false);
                frameLayout2.c = rm8Var;
                rm8Var.setIcon(2131624312);
                frameLayout2.addView(rm8Var, que.c(-1.0f, -1));
                k39Var = frameLayout2;
            } else if (i == 6) {
                k39 k39Var2 = new k39(y3aVar.getContext(), (byte) 1);
                k39Var2.setTextSize(1, 13.0f);
                if (i2 == 3) {
                    k39Var2.setText(sc6.M0(2131745368, null));
                } else if (i2 != 0 && i2 != 12 && i2 != 9 && i2 != 10) {
                    k39Var2.setText(sc6.M0(2131746099, null));
                } else {
                    k39Var2.setText(sc6.M0(2131751133, null));
                }
                k39Var2.setGravity(17);
                nrb.X(k39Var2, pqb.y6, kqbVar);
                k39Var = k39Var2;
            } else if (i == 7) {
                View wk4Var = new wk4(y3aVar.getContext(), 52, (byte) 0);
                wk4Var.setTag("searchbox");
                k39Var = wk4Var;
            } else {
                k39Var = new h3a(y3aVar, y3aVar.getContext());
            }
        } else {
            h3a h3aVar = new h3a(y3aVar, y3aVar.getContext());
            if (i == 8) {
                h3aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(h3aVar);
                h3aVar.h = imageReceiver;
                h3aVar.r = imageReceiver;
                imageReceiver.g0(y3aVar.O);
                y3aVar.P = h3aVar;
                h3aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            }
            k39Var = h3aVar;
        }
        if (y3aVar.g()) {
            k39Var.setScaleX(0.0f);
            k39Var.setScaleY(0.0f);
        }
        return new na9(k39Var);
    }
}

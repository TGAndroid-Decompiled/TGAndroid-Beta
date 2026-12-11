package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class yp6 extends xe9 {
    public final Context c;
    public final zp6 d;

    public yp6(zp6 zp6Var, Context context) {
        this.d = zp6Var;
        this.c = context;
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        zp6 zp6Var = this.d;
        if (zp6Var.R != b && zp6Var.y != b) {
            if (b < zp6Var.E || b >= zp6Var.F) {
                if ((b < zp6Var.I || b >= zp6Var.J) && b != zp6Var.O) {
                    if (b >= zp6Var.V && b < zp6Var.W) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.Y;
    }

    @Override
    public final int d(int i) {
        zp6 zp6Var = this.d;
        if (i == zp6Var.r) {
            return 0;
        }
        if (i != zp6Var.s && i != zp6Var.M && i != zp6Var.T && i != zp6Var.Q) {
            if (i == zp6Var.w) {
                return 2;
            }
            if (i == zp6Var.y) {
                return 3;
            }
            if (i != zp6Var.x && i != zp6Var.K && i != zp6Var.N && i != zp6Var.S && i != zp6Var.U) {
                if (i < zp6Var.E || i >= zp6Var.F) {
                    if (i >= zp6Var.I && i < zp6Var.J) {
                        return 5;
                    }
                    if (i == zp6Var.G) {
                        return 6;
                    }
                    if (i == zp6Var.L) {
                        return 7;
                    }
                    if (i == zp6Var.O) {
                        return 8;
                    }
                    if (i == zp6Var.P) {
                        return 9;
                    }
                    if (i != zp6Var.R) {
                        if (i < zp6Var.V || i >= zp6Var.W) {
                            if (i == zp6Var.H) {
                                return 11;
                            }
                            return 1;
                        }
                        return 10;
                    }
                    return 10;
                }
                return 5;
            }
            return 4;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.zf9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp6.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        bb6 bb6Var;
        ewb ewbVar;
        ewb ewbVar2;
        int i2;
        zp6 zp6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                bb6Var = new yk5(context, 23);
                break;
            case 2:
                bb6 bb6Var2 = new bb6(this.c, zp6Var, null, true, zp6Var.h);
                bb6Var2.setPermanent(true);
                bb6Var2.setDelegate(new xp6(this, bb6Var2));
                bb6Var = bb6Var2;
                break;
            case 3:
                ewbVar = ((e) zp6Var).resourceProvider;
                bb6Var = new l43(64, ewbVar, context);
                break;
            case 4:
                bb6Var = new mka(context, (gp9) null);
                break;
            case 5:
                bb6Var = new wp6(zp6Var, context);
                break;
            case 6:
                ao4 ao4Var = new ao4(context, null);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(9);
                ao4Var.x = false;
                bb6Var = ao4Var;
                break;
            case 7:
                bb6Var = new mka(context, (gp9) null);
                break;
            case 8:
                avb avbVar = new avb(context);
                avbVar.b(jh6.M0(2131751534, null), false);
                hxb.X(avbVar.getTextView(), jwb.p7, null);
                bb6Var = avbVar;
                break;
            case 9:
                bb6Var = new rtb(context);
                break;
            case 10:
                bb6Var = new ip6(this.c, 8, 6, false, null);
                break;
            case 11:
                ewbVar2 = ((e) zp6Var).resourceProvider;
                bb6Var = new rtb(context, ewbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new sp6(context), b1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                hxb.X(textView, jwb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (zp6Var.h) {
                    i2 = 2131746530;
                } else {
                    i2 = 2131746531;
                }
                textView.setText(jh6.M0(i2, null));
                b6Var.addView(textView, b1f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                bb6Var = b6Var;
                break;
        }
        return xz6.h(bb6Var, bb6Var, -1, -2);
    }
}

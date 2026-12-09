package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class zp6 extends gf9 {
    public final Context c;
    public final aq6 d;

    public zp6(aq6 aq6Var, Context context) {
        this.d = aq6Var;
        this.c = context;
    }

    @Override
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        aq6 aq6Var = this.d;
        if (aq6Var.R != b && aq6Var.y != b) {
            if (b < aq6Var.E || b >= aq6Var.F) {
                if ((b < aq6Var.I || b >= aq6Var.J) && b != aq6Var.O) {
                    if (b >= aq6Var.V && b < aq6Var.W) {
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
        aq6 aq6Var = this.d;
        if (i == aq6Var.r) {
            return 0;
        }
        if (i != aq6Var.s && i != aq6Var.M && i != aq6Var.T && i != aq6Var.Q) {
            if (i == aq6Var.w) {
                return 2;
            }
            if (i == aq6Var.y) {
                return 3;
            }
            if (i != aq6Var.x && i != aq6Var.K && i != aq6Var.N && i != aq6Var.S && i != aq6Var.U) {
                if (i < aq6Var.E || i >= aq6Var.F) {
                    if (i >= aq6Var.I && i < aq6Var.J) {
                        return 5;
                    }
                    if (i == aq6Var.G) {
                        return 6;
                    }
                    if (i == aq6Var.L) {
                        return 7;
                    }
                    if (i == aq6Var.O) {
                        return 8;
                    }
                    if (i == aq6Var.P) {
                        return 9;
                    }
                    if (i != aq6Var.R) {
                        if (i < aq6Var.V || i >= aq6Var.W) {
                            if (i == aq6Var.H) {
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
    public final void t(defpackage.ig9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp6.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        cb6 cb6Var;
        iwb iwbVar;
        iwb iwbVar2;
        int i2;
        aq6 aq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                cb6Var = new zk5(context, 23);
                break;
            case 2:
                cb6 cb6Var2 = new cb6(this.c, aq6Var, null, true, aq6Var.h);
                cb6Var2.setPermanent(true);
                cb6Var2.setDelegate(new yp6(this, cb6Var2));
                cb6Var = cb6Var2;
                break;
            case 3:
                iwbVar = ((e) aq6Var).resourceProvider;
                cb6Var = new n43(64, iwbVar, context);
                break;
            case 4:
                cb6Var = new ska(context, (op9) null);
                break;
            case 5:
                cb6Var = new xp6(aq6Var, context);
                break;
            case 6:
                bo4 bo4Var = new bo4(context, null);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(9);
                bo4Var.x = false;
                cb6Var = bo4Var;
                break;
            case 7:
                cb6Var = new ska(context, (op9) null);
                break;
            case 8:
                evb evbVar = new evb(context);
                evbVar.b(kh6.M0(2131751533, null), false);
                lxb.X(evbVar.getTextView(), nwb.p7, null);
                cb6Var = evbVar;
                break;
            case 9:
                cb6Var = new wtb(context);
                break;
            case 10:
                cb6Var = new jp6(this.c, 8, 6, false, null);
                break;
            case 11:
                iwbVar2 = ((e) aq6Var).resourceProvider;
                cb6Var = new wtb(context, iwbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new tp6(context), k1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                lxb.X(textView, nwb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (aq6Var.h) {
                    i2 = 2131746538;
                } else {
                    i2 = 2131746539;
                }
                textView.setText(kh6.M0(i2, null));
                b6Var.addView(textView, k1f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                cb6Var = b6Var;
                break;
        }
        return j07.h(cb6Var, cb6Var, -1, -2);
    }
}
